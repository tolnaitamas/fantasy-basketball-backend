package io.github.tolnaitamas.fantasybasketball.service.impl;

import com.microsoft.playwright.*;
import io.github.tolnaitamas.fantasybasketball.dao.NbaPlayerDAO;
import io.github.tolnaitamas.fantasybasketball.dao.PlayerDailyStatDAO;
import io.github.tolnaitamas.fantasybasketball.dao.RosterDAO;
import io.github.tolnaitamas.fantasybasketball.dao.TeamDAO;
import io.github.tolnaitamas.fantasybasketball.entity.NbaPlayer;
import io.github.tolnaitamas.fantasybasketball.entity.PlayerDailyStat;
import io.github.tolnaitamas.fantasybasketball.entity.Roster;
import io.github.tolnaitamas.fantasybasketball.entity.Team;
import io.github.tolnaitamas.fantasybasketball.service.ScraperService;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Scheduled service responsible for scraping daily NBA player statistics from external sources.
 * This class uses Playwright to navigate dynamic web pages (bypassing anti-bot protections)
 * and Jsoup to parse the underlying HTML tables. It updates player statistics in the database
 * and recalculates fantasy points for the affected teams based on configurable multipliers.
 */
@Service
public class ScraperServiceImpl implements ScraperService {

    private final NbaPlayerDAO nbaPlayerDAO;
    private final PlayerDailyStatDAO playerDailyStatDAO;
    private final TeamDAO teamDAO;
    private final RosterDAO rosterDAO;

    private final double ptsMult;
    private final double fg3mMult;
    private final double fgaMult;
    private final double fgmMult;
    private final double ftaMult;
    private final double ftmMult;
    private final double rebMult;
    private final double astMult;
    private final double stlMult;
    private final double blkMult;
    private final double tovMult;

    /**
     * Constructor for instantiating the {@link ScraperServiceImpl}.
     * Injecting data access objects and dynamically loading fantasy point multipliers from application properties.
     *
     * @param nbaPlayerDAO       the data access object for NBA players
     * @param playerDailyStatDAO the data access object for daily statistics
     * @param teamDAO            the data access object for fantasy teams
     * @param rosterDAO          the data access object for rosters
     * @param ptsMult            multiplier for Points (defaults to 1.0)
     * @param fg3mMult           multiplier for 3-Pointers Made (defaults to 1.0)
     * @param fgaMult            multiplier for Field Goals Attempted (defaults to -1.0)
     * @param fgmMult            multiplier for Field Goals Made (defaults to 2.0)
     * @param ftaMult            multiplier for Free Throws Attempted (defaults to -1.0)
     * @param ftmMult            multiplier for Free Throws Made (defaults to 1.0)
     * @param rebMult            multiplier for Total Rebounds (defaults to 1.0)
     * @param astMult            multiplier for Assists (defaults to 2.0)
     * @param stlMult            multiplier for Steals (defaults to 4.0)
     * @param blkMult            multiplier for Blocks (defaults to 4.0)
     * @param tovMult            multiplier for Turnovers (defaults to -1.0)
     */
    @Autowired
    public ScraperServiceImpl(NbaPlayerDAO nbaPlayerDAO, PlayerDailyStatDAO playerDailyStatDAO, TeamDAO teamDAO, RosterDAO rosterDAO,
                          @Value("${fantasy.points.pts:1.0}") double ptsMult,
                          @Value("${fantasy.points.fg3m:1.0}") double fg3mMult,
                          @Value("${fantasy.points.fga:-1.0}") double fgaMult,
                          @Value("${fantasy.points.fgm:2.0}") double fgmMult,
                          @Value("${fantasy.points.fta:-1.0}") double ftaMult,
                          @Value("${fantasy.points.ftm:1.0}") double ftmMult,
                          @Value("${fantasy.points.reb:1.0}") double rebMult,
                          @Value("${fantasy.points.ast:2.0}") double astMult,
                          @Value("${fantasy.points.stl:4.0}") double stlMult,
                          @Value("${fantasy.points.blk:4.0}") double blkMult,
                          @Value("${fantasy.points.tov:-1.0}") double tovMult) {
        this.nbaPlayerDAO = nbaPlayerDAO;
        this.playerDailyStatDAO = playerDailyStatDAO;
        this.teamDAO = teamDAO;
        this.rosterDAO = rosterDAO;

        this.ptsMult = ptsMult;
        this.fg3mMult = fg3mMult;
        this.fgaMult = fgaMult;
        this.fgmMult = fgmMult;
        this.ftaMult = ftaMult;
        this.ftmMult = ftmMult;
        this.rebMult = rebMult;
        this.astMult = astMult;
        this.stlMult = stlMult;
        this.blkMult = blkMult;
        this.tovMult = tovMult;
    }

    /**
     * Executes the daily web scraping routine.
     * Iterates through all registered NBA players, navigates to their Basketball-Reference game log,
     * extracts their most recent game statistics, and updates the database. If a player had a new game,
     * their calculated fantasy points are added to the weekly score of any fantasy team that has them
     * in their active lineup.
     */
    @Scheduled(cron = "${fantasy.scraper.cron}", zone = "Europe/Budapest")
    @Override
    @Transactional
    public void scrapeLatestStats() {
        System.out.println("Időzített frissítés elindult: " + LocalDateTime.now());
        System.setProperty("https.protocols", "TLSv1.2,TLSv1.3");

        List<NbaPlayer> players = nbaPlayerDAO.findAllNbaPlayers();
        int counter = 0;

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(false)
                    .setArgs(java.util.List.of(
                            "--disable-blink-features=AutomationControlled",
                            "--disable-infobars"
                    )));

            BrowserContext context = browser.newContext(new Browser.NewContextOptions()
                    .setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36")
                    .setViewportSize(1920, 1080));

            Page page = context.newPage();

            String year = String.valueOf(LocalDate.now().plusMonths(3).minusDays(1).getYear());

            for (NbaPlayer player : players) {
                counter++;
                try {
                    int sleepTime = 3500 + (int) (Math.random() * 2000);
                    Thread.sleep(sleepTime);

                    System.out.println("[" + counter + "/" + players.size() + "] Vizsgálat: " + player.getName());

                    String url = "https://www.basketball-reference.com/players/" + player.getPlayerUrl() + "/gamelog/" + year + "/";

                    Response response = page.navigate(url, new Page.NavigateOptions().setTimeout(30000));

                    if (response == null || response.status() == 403) {
                        System.err.println("  -> HIBA: A weboldal blokkolt! Status: " + (response != null ? response.status() : "null"));
                        continue;
                    }

                    try {
                        System.out.println("    -> Várakozás a Cloudflare ellenőrzésre és a táblázatra...");
                        page.waitForSelector("table[id^=player_game_log]", new Page.WaitForSelectorOptions().setTimeout(25000));
                    } catch (Exception e) {
                        System.err.println("  -> HIBA: A Cloudflare nem engedett át, vagy nincs táblázat 25 mp után sem.");
                        continue;
                    }

                    try {
                        page.waitForSelector("table[id^=player_game_log]", new Page.WaitForSelectorOptions().setTimeout(5000));
                    } catch (Exception e) {
                        System.err.println("  -> HIBA: Nem jelent meg a táblázat 5 mp után sem.");
                        continue;
                    }

                    Document doc = Jsoup.parse(page.content());

                    Elements rows = doc.select("table[id^=player_game_log_reg] tbody tr:not(.thead)");

                    if (rows.isEmpty()) {
                        System.err.println("  -> HIBA: A táblázat üres vagy nem található!");
                        continue;
                    }

                    Element lastRow = rows.last();

                    String dateString = lastRow.select("td[data-stat=date]").text();
                    if (dateString.isEmpty()) {
                        if (rows.size() > 1) {
                            lastRow = rows.get(rows.size() - 2);
                            dateString = lastRow.select("td[data-stat=date]").text();
                        }
                    }

                    if (dateString.isEmpty()) {
                        System.err.println("  -> HIBA: Nem sikerült kiolvasni a dátumot a sorból!");
                        continue;
                    }

                    LocalDate gameDate = LocalDate.parse(dateString, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                    PlayerDailyStat existingStat = playerDailyStatDAO.findStatByPlayerId(player.getId());

                    boolean isNewGame = false;
                    if (gameDate.isAfter(existingStat.getGameDate())) {
                        existingStat.setGameDate(gameDate);
                        isNewGame = true;
                        System.out.println("  -> Új dátum: " + gameDate);
                    } else {
                        System.out.println("  -> Nincs frissebb meccs (DB: " + existingStat.getGameDate() + ", WEB: " + gameDate + ")");
                    }

                    if (isNewGame) {
                        Element ptsCell = lastRow.select("td[data-stat=pts]").first();
                        double fpts = 0.0;

                        if (ptsCell == null || ptsCell.text().contains("Inactive") || ptsCell.text().contains("Did Not Dress") || ptsCell.text().contains("Did Not Play") || ptsCell.text().isEmpty()) {
                            System.out.println("  -> Inactive sor feldolgozása...");
                            existingStat.setPts(0);
                            existingStat.setFg3m(0);
                            existingStat.setFga(0);
                            existingStat.setFgm(0);
                            existingStat.setFta(0);
                            existingStat.setFtm(0);
                            existingStat.setReb(0);
                            existingStat.setAst(0);
                            existingStat.setStl(0);
                            existingStat.setBlk(0);
                            existingStat.setTov(0);
                            existingStat.setFantasyPoints(BigDecimal.ZERO);
                        } else {
                            existingStat.setPts(parseStat(lastRow, "pts"));
                            existingStat.setFg3m(parseStat(lastRow, "fg3"));
                            existingStat.setFga(parseStat(lastRow, "fga"));
                            existingStat.setFgm(parseStat(lastRow, "fg"));
                            existingStat.setFta(parseStat(lastRow, "fta"));
                            existingStat.setFtm(parseStat(lastRow, "ft"));
                            existingStat.setReb(parseStat(lastRow, "trb"));
                            existingStat.setAst(parseStat(lastRow, "ast"));
                            existingStat.setStl(parseStat(lastRow, "stl"));
                            existingStat.setBlk(parseStat(lastRow, "blk"));
                            existingStat.setTov(parseStat(lastRow, "tov"));

                            fpts = (existingStat.getPts() * ptsMult)
                                    + (existingStat.getFg3m() * fg3mMult)
                                    + (existingStat.getFga() * fgaMult)
                                    + (existingStat.getFgm() * fgmMult)
                                    + (existingStat.getFta() * ftaMult)
                                    + (existingStat.getFtm() * ftmMult)
                                    + (existingStat.getReb() * rebMult)
                                    + (existingStat.getAst() * astMult)
                                    + (existingStat.getStl() * stlMult)
                                    + (existingStat.getBlk() * blkMult)
                                    + (existingStat.getTov() * tovMult);

                            existingStat.setFantasyPoints(BigDecimal.valueOf(fpts));
                        }

                        List<Roster> rosters = rosterDAO.findRostersByPlayerId(player.getId());
                        for (Roster roster : rosters) {
                            if (!roster.getRosterPosition().equalsIgnoreCase("BENCH")) {
                                Team team = roster.getTeam();
                                BigDecimal currentPoints = team.getWeeklyFantasyPoints() != null ? team.getWeeklyFantasyPoints() : BigDecimal.ZERO;
                                team.setWeeklyFantasyPoints(currentPoints.add(BigDecimal.valueOf(fpts)));
                                teamDAO.updateTeam(team);
                                System.out.println("    -> Team [" + team.getTeamName() + "] pontjai frissítve.");
                            }
                        }

                        playerDailyStatDAO.updatePlayerDailyStat(existingStat);
                        System.out.println("  -> ADATBÁZIS FRISSÍTVE: " + player.getName());
                    }

                } catch (Exception e) {
                    System.err.println("  -> KRITIKUS HIBA a játékosnál (" + player.getName() + "): " + e.getMessage());
                }
            }
            browser.close();
        } catch (Exception e) {
            System.err.println("Böngésző hiba: " + e.getMessage());
        }
        System.out.println("Időzített frissítés vége.");
    }

    /**
     * Helper method to safely extract integer statistics from an HTML table cell.
     *
     * @param row         the Jsoup {@link Element} representing the table row
     * @param dataStatStr the specific "data-stat" attribute to look for
     * @return the parsed integer value, or 0 if the cell is empty or contains non-numeric text
     */
    @Override
    public int parseStat(Element row, String dataStatStr) {
        Element cell = row.select("td[data-stat=" + dataStatStr + "]").first();
        if (cell == null || cell.text().isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(cell.text());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
package io.github.tolnaitamas.fantasybasketball.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entity class representing the performance statistics of an NBA player for a specific game day.
 * This class maps to the "player_daily_stats" table and stores both traditional
 * basketball metrics (points, rebounds, etc.) and the calculated fantasy point total.
 */
@Entity
@Table(name="player_daily_stats")
public class PlayerDailyStat {

    /** The unique identifier for the daily statistic record. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="stat_id")
    private int id;

    /** The identifier of the associated NBA player, mapped as read-only for field access. */
    @Column(name="player_id", insertable = false, updatable = false)
    private Integer playerId;

    /** The {@link NbaPlayer} entity to whom these statistics belong. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="player_id")
    @JsonIgnore
    private NbaPlayer player;

    /** The date on which the NBA game took place. */
    @Column(name="game_date", nullable = false)
    private LocalDate gameDate;

    /** Total points scored. */
    @Column(name="pts") private int pts;
    /** Three-point field goals made. */
    @Column(name="fg3m") private int fg3m;
    /** Total field goals attempted. */
    @Column(name="fga") private int fga;
    /** Total field goals made. */
    @Column(name="fgm") private int fgm;
    /** Total free throws attempted. */
    @Column(name="fta") private int fta;
    /** Total free throws made. */
    @Column(name="ftm") private int ftm;
    /** Total rebounds (offensive and defensive). */
    @Column(name="reb") private int reb;
    /** Total assists recorded. */
    @Column(name="ast") private int ast;
    /** Total steals recorded. */
    @Column(name="stl") private int stl;
    /** Total blocked shots recorded. */
    @Column(name="blk") private int blk;
    /** Total turnovers committed. */
    @Column(name="tov") private int tov;

    /** The total fantasy value calculated based on the league's scoring rules. */
    @Column(name="fantasy_points")
    private BigDecimal fantasyPoints;

    /**
     * Default no-argument constructor required by JPA.
     */
    public PlayerDailyStat() {}

    /**
     * Retrieves the identifier of the associated NBA player.
     * @return the player ID
     */
    public Integer getPlayerId() { return playerId; }

    /**
     * Retrieves the unique identifier of this statistic record.
     * @return the stat ID
     */
    public int getId() { return id; }

    /**
     * Sets the unique identifier of this statistic record.
     * @param id the stat ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retrieves the {@link NbaPlayer} entity associated with these stats.
     * @return the NBA player
     */
    public NbaPlayer getPlayer() { return player; }

    /**
     * Associates these statistics with a specific {@link NbaPlayer}.
     * @param player the NBA player to set
     */
    public void setPlayer(NbaPlayer player) { this.player = player; }

    /**
     * Retrieves the date of the game.
     * @return the game date
     */
    public LocalDate getGameDate() { return gameDate; }

    /**
     * Sets the date of the game.
     * @param gameDate the date to set
     */
    public void setGameDate(LocalDate gameDate) { this.gameDate = gameDate; }

    /**
     * Retrieves the total points scored.
     * @return points
     */
    public int getPts() { return pts; }

    /**
     * Sets the total points scored.
     * @param pts points to set
     */
    public void setPts(int pts) { this.pts = pts; }

    /**
     * Retrieves three-point field goals made.
     * @return 3PM
     */
    public int getFg3m() { return fg3m; }

    /**
     * Sets three-point field goals made.
     * @param fg3m 3PM to set
     */
    public void setFg3m(int fg3m) { this.fg3m = fg3m; }

    /**
     * Retrieves field goals attempted.
     * @return FGA
     */
    public int getFga() { return fga; }

    /**
     * Sets field goals attempted.
     * @param fga FGA to set
     */
    public void setFga(int fga) { this.fga = fga; }

    /**
     * Retrieves field goals made.
     * @return FGM
     */
    public int getFgm() { return fgm; }

    /**
     * Sets field goals made.
     * @param fgm FGM to set
     */
    public void setFgm(int fgm) { this.fgm = fgm; }

    /**
     * Retrieves free throws attempted.
     * @return FTA
     */
    public int getFta() { return fta; }

    /**
     * Sets free throws attempted.
     * @param fta FTA to set
     */
    public void setFta(int fta) { this.fta = fta; }

    /**
     * Retrieves free throws made.
     * @return FTM
     */
    public int getFtm() { return ftm; }

    /**
     * Sets free throws made.
     * @param ftm FTM to set
     */
    public void setFtm(int ftm) { this.ftm = ftm; }

    /**
     * Retrieves total rebounds.
     * @return rebounds
     */
    public int getReb() { return reb; }

    /**
     * Sets total rebounds.
     * @param reb rebounds to set
     */
    public void setReb(int reb) { this.reb = reb; }

    /**
     * Retrieves total assists.
     * @return assists
     */
    public int getAst() { return ast; }

    /**
     * Sets total assists.
     * @param ast assists to set
     */
    public void setAst(int ast) { this.ast = ast; }

    /**
     * Retrieves total steals.
     * @return steals
     */
    public int getStl() { return stl; }

    /**
     * Sets total steals.
     * @param stl steals to set
     */
    public void setStl(int stl) { this.stl = stl; }

    /**
     * Retrieves total blocks.
     * @return blocks
     */
    public int getBlk() { return blk; }

    /**
     * Sets total blocks.
     * @param blk blocks to set
     */
    public void setBlk(int blk) { this.blk = blk; }

    /**
     * Retrieves total turnovers.
     * @return turnovers
     */
    public int getTov() { return tov; }

    /**
     * Sets total turnovers.
     * @param tov turnovers to set
     */
    public void setTov(int tov) { this.tov = tov; }

    /**
     * Retrieves the total calculated fantasy points.
     * @return fantasy points
     */
    public BigDecimal getFantasyPoints() { return fantasyPoints; }

    /**
     * Sets the total calculated fantasy points.
     * @param fantasyPoints the points to set
     */
    public void setFantasyPoints(BigDecimal fantasyPoints) { this.fantasyPoints = fantasyPoints; }

    /**
     * Returns a string representation of the PlayerDailyStat entity.
     * @return a formatted string containing basic stat overview
     */
    @Override
    public String toString() {
        return "PlayerDailyStat{" +
                "id=" + id +
                ", gameDate=" + gameDate +
                ", pts=" + pts +
                ", fantasyPoints=" + fantasyPoints +
                '}';
    }
}
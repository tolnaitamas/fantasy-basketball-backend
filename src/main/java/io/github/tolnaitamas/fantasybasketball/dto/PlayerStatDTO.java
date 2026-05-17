package io.github.tolnaitamas.fantasybasketball.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Data Transfer Object representing the box score statistics for an NBA player.
 * This class carries individual statistical categories and the calculated
 * fantasy point total for either a specific game date or a summarized period.
 */
public class PlayerStatDTO {
    private LocalDate gameDate;
    private int pts;
    private int fg3m;
    private int fga;
    private int fgm;
    private int fta;
    private int ftm;
    private int reb;
    private int ast;
    private int stl;
    private int blk;
    private int tov;
    private BigDecimal fantasyPoints;

    /**
     * Constructs a new PlayerStatDTO with a comprehensive set of basketball statistics.
     *
     * @param gameDate      the date of the game these statistics belong to
     * @param pts           points scored
     * @param fg3m          three-point field goals made
     * @param fga           field goals attempted
     * @param fgm           field goals made
     * @param fta           free throws attempted
     * @param ftm           free throws made
     * @param reb           total rebounds
     * @param ast           assists
     * @param stl           steals
     * @param blk           blocks
     * @param tov           turnovers
     * @param fantasyPoints the calculated total fantasy value based on league scoring rules
     */
    public PlayerStatDTO(LocalDate gameDate, int pts, int fg3m, int fga, int fgm,
                         int fta, int ftm, int reb, int ast, int stl, int blk,
                         int tov, BigDecimal fantasyPoints) {
        this.gameDate = gameDate;
        this.pts = pts;
        this.fg3m = fg3m;
        this.fga = fga;
        this.fgm = fgm;
        this.fta = fta;
        this.ftm = ftm;
        this.reb = reb;
        this.ast = ast;
        this.stl = stl;
        this.blk = blk;
        this.tov = tov;
        this.fantasyPoints = fantasyPoints;
    }

    /**
     * Retrieves the date of the game.
     * @return the game date
     */
    public LocalDate getGameDate() {
        return gameDate;
    }

    /**
     * Sets the date of the game.
     * @param gameDate the date to set
     */
    public void setGameDate(LocalDate gameDate) {
        this.gameDate = gameDate;
    }

    /**
     * Retrieves the number of points scored.
     * @return points scored
     */
    public int getPts() {
        return pts;
    }

    /**
     * Sets the number of points scored.
     * @param pts points to set
     */
    public void setPts(int pts) {
        this.pts = pts;
    }

    /**
     * Retrieves the number of three-point field goals made.
     * @return 3PM
     */
    public int getFg3m() {
        return fg3m;
    }

    /**
     * Sets the number of three-point field goals made.
     * @param fg3m 3PM to set
     */
    public void setFg3m(int fg3m) {
        this.fg3m = fg3m;
    }

    /**
     * Retrieves the total field goals attempted.
     * @return FGA
     */
    public int getFga() {
        return fga;
    }

    /**
     * Sets the total field goals attempted.
     * @param fga FGA to set
     */
    public void setFga(int fga) {
        this.fga = fga;
    }

    /**
     * Retrieves the total field goals made.
     * @return FGM
     */
    public int getFgm() {
        return fgm;
    }

    /**
     * Sets the total field goals made.
     * @param fgm FGM to set
     */
    public void setFgm(int fgm) {
        this.fgm = fgm;
    }

    /**
     * Retrieves the total free throws attempted.
     * @return FTA
     */
    public int getFta() {
        return fta;
    }

    /**
     * Sets the total free throws attempted.
     * @param fta FTA to set
     */
    public void setFta(int fta) {
        this.fta = fta;
    }

    /**
     * Retrieves the total free throws made.
     * @return FTM
     */
    public int getFtm() {
        return ftm;
    }

    /**
     * Sets the total free throws made.
     * @param ftm FTM to set
     */
    public void setFtm(int ftm) {
        this.ftm = ftm;
    }

    /**
     * Retrieves the total number of rebounds.
     * @return rebounds
     */
    public int getReb() {
        return reb;
    }

    /**
     * Sets the total number of rebounds.
     * @param reb rebounds to set
     */
    public void setReb(int reb) {
        this.reb = reb;
    }

    /**
     * Retrieves the total number of assists.
     * @return assists
     */
    public int getAst() {
        return ast;
    }

    /**
     * Sets the total number of assists.
     * @param ast assists to set
     */
    public void setAst(int ast) {
        this.ast = ast;
    }

    /**
     * Retrieves the total number of steals.
     * @return steals
     */
    public int getStl() {
        return stl;
    }

    /**
     * Sets the total number of steals.
     * @param stl steals to set
     */
    public void setStl(int stl) {
        this.stl = stl;
    }

    /**
     * Retrieves the total number of blocks.
     * @return blocks
     */
    public int getBlk() {
        return blk;
    }

    /**
     * Sets the total number of blocks.
     * @param blk blocks to set
     */
    public void setBlk(int blk) {
        this.blk = blk;
    }

    /**
     * Retrieves the total number of turnovers.
     * @return turnovers
     */
    public int getTov() {
        return tov;
    }

    /**
     * Sets the total number of turnovers.
     * @param tov turnovers to set
     */
    public void setTov(int tov) {
        this.tov = tov;
    }

    /**
     * Retrieves the total calculated fantasy points.
     * @return fantasy points
     */
    public BigDecimal getFantasyPoints() {
        return fantasyPoints;
    }

    /**
     * Sets the total calculated fantasy points.
     * @param fantasyPoints the points to set
     */
    public void setFantasyPoints(BigDecimal fantasyPoints) {
        this.fantasyPoints = fantasyPoints;
    }
}
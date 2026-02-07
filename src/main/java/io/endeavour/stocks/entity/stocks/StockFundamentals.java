package io.endeavour.stocks.entity.stocks;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Objects;

/**
 * This calss maps to the stock Fundamentals Table in the Database
 */
@Entity
@Table(name = "stock_fundamentals", schema = "endeavour")
public class StockFundamentals implements Comparable<StockFundamentals> {
    @Column(name = "ticker_symbol")
    @Id //Added because ticker_symbol is the primary key for this table
    private String tickerSymbol;

//    @Column(name = "sector_id")
//    private int sectorID;

    @ManyToOne
    @JoinColumn(name = "sector_id")
    @JsonIgnore
    SectorLookup sectorLookup;


    @ManyToOne
    @JoinColumn(name = "subsector_id", insertable = false, updatable = false)
    @JsonIgnore
    SubsectorLookup subSectorLookup;

    @OneToOne
    @PrimaryKeyJoinColumn
    @JsonIgnore
            //n+1 problem with Hibernate
    Stock stock;

    @Column(name = "subsector_id")
    private int subSectorID;

    @Column(name = "market_cap")
    private BigDecimal marketCap;

    @Column(name = "current_ratio")
    private BigDecimal currentRatio;

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public SectorLookup getSectorLookup() {
        return sectorLookup;
    }

    public void setSectorLookup(SectorLookup sectorLookup) {
        this.sectorLookup = sectorLookup;
    }

    /**
     * Custome getter method to simulate a Join sectorName instance variable is not present,
     * but this getter method makes Jackson library generate it on the JSON side.
     * @return
     */
    public String getSectorName(){
        return this.sectorLookup != null ? this.sectorLookup.getSectorName() : null;
    }

    public String getSubSectorName(){
        return this.subSectorLookup != null ? this.subSectorLookup.getSubSectorName() : null;
    }

    public String getTickerName(){
        return this.stock != null ? this.stock.getTickerName() : null;
    }

    //    public int getSectorID() {
//        return sectorID;
//    }
//
//    public void setSectorID(int sectorID) {
//        this.sectorID = sectorID;
//    }

//    public String getRandomJunk(){
//        return this.sectorLookup.getSectorName() + (this.sectorLookup.getSectorID());
//    }


    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public int getSubSectorID() {
        return subSectorID;
    }

    public void setSubSectorID(int subSectorID) {
        this.subSectorID = subSectorID;
    }

    public SubsectorLookup getSubSectorLookup() {
        return subSectorLookup;
    }

    public void setSubSectorLookup(SubsectorLookup subSectorLookup) {
        this.subSectorLookup = subSectorLookup;
    }

    public BigDecimal getMarketCap() {
        return marketCap;
    }

    public void setMarketCap(BigDecimal marketCap) {
        this.marketCap = marketCap;
    }

    public BigDecimal getCurrentRatio() {
        return currentRatio;
    }

    public void setCurrentRatio(BigDecimal currentRatio) {
        this.currentRatio = currentRatio;
    }

    @Override
    public String toString() {
        return "StockFundamentals{" +
                "tickerSymbol='" + tickerSymbol + '\'' +
                ", sectorLookup=" + sectorLookup +
                ", subSectorID=" + subSectorID +
                ", marketCap=" + marketCap +
                ", currentRatio=" + currentRatio +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StockFundamentals that = (StockFundamentals) o;
        return Objects.equals(tickerSymbol, that.tickerSymbol);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(tickerSymbol);
    }


    @Override
    public int compareTo(StockFundamentals o) {
        return Comparator.comparing(StockFundamentals::getTickerSymbol, Comparator.nullsLast(String::compareTo))
                .compare(this, o);
    }
}

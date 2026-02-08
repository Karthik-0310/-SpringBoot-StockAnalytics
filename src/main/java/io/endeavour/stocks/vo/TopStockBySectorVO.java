package io.endeavour.stocks.vo;

import java.math.BigDecimal;
import java.util.Objects;

public class TopStockBySectorVO {
    private Integer sectorID;
    private String sectorName;
    private String tickerSymbol;
    private String tickerName;
    private BigDecimal marketCap;

    public TopStockBySectorVO(Integer sectorID, String sectorName, String tickerSymbol, String tickerName, BigDecimal marketCap) {
        this.sectorID = sectorID;
        this.sectorName = sectorName;
        this.tickerSymbol = tickerSymbol;
        this.tickerName = tickerName;
        this.marketCap = marketCap;
    }

    public Integer getSectorID() {
        return sectorID;
    }

    public String getSectorName() {
        return sectorName;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public String getTickerName() {
        return tickerName;
    }

    public BigDecimal getMarketCap() {
        return marketCap;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TopStockBySectorVO that = (TopStockBySectorVO) o;
        return Objects.equals(sectorID, that.sectorID);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(sectorID);
    }

    @Override
    public String toString() {
        return "TopStockBySectorVO{" +
                "sectorID=" + sectorID +
                ", sectorName='" + sectorName + '\'' +
                ", tickerSymbol='" + tickerSymbol + '\'' +
                ", tickerName='" + tickerName + '\'' +
                ", marketCap=" + marketCap +
                '}';
    }
}

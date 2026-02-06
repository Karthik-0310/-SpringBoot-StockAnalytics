package io.endeavour.stocks.vo;

import java.util.Objects;

public class StocksLookupVO {
    private  String tickerSymbol;
    private  String tickerName;

    public StocksLookupVO() {
    }

    public StocksLookupVO(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public String getTickerName() {
        return tickerName;
    }

    public void setTickerName(String tickerName) {
        this.tickerName = tickerName;
    }

    @Override
    public String toString() {
        return "StocksLookupVO{" +
                "tickerSymbol='" + tickerSymbol + '\'' +
                ", tickerName='" + tickerName + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StocksLookupVO that = (StocksLookupVO) o;
        return Objects.equals(tickerSymbol, that.tickerSymbol) && Objects.equals(tickerName, that.tickerName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tickerSymbol, tickerName);
    }
}

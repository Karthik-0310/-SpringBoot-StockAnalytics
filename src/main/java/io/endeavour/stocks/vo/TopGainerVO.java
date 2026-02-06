package io.endeavour.stocks.vo;

import java.math.BigDecimal;
import java.util.Objects;

public class TopGainerVO {
    private String tickerSymbol;
    private BigDecimal openPrice;
    private BigDecimal closePrice;
    private BigDecimal gainAmount;

    public TopGainerVO() {
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public BigDecimal getOpenPrice() {
        return openPrice;
    }

    public void setOpenPrice(BigDecimal openPrice) {
        this.openPrice = openPrice;
    }

    public BigDecimal getClosePrice() {
        return closePrice;
    }

    public void setClosePrice(BigDecimal closePrice) {
        this.closePrice = closePrice;
    }

    public BigDecimal getGainAmount() {
        return gainAmount;
    }

    public void setGainAmount(BigDecimal gainAmount) {
        this.gainAmount = gainAmount;
    }

    @Override
    public String toString() {
        return "TopGainerVO{" +
                "tickerSymbol='" + tickerSymbol + '\'' +
                ", openPrice=" + openPrice +
                ", closePrice=" + closePrice +
                ", gainAmount=" + gainAmount +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TopGainerVO that = (TopGainerVO) o;
        return Objects.equals(tickerSymbol, that.tickerSymbol)
                && Objects.equals(openPrice, that.openPrice)
                && Objects.equals(closePrice, that.closePrice)
                && Objects.equals(gainAmount, that.gainAmount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tickerSymbol, openPrice, closePrice, gainAmount);
    }
}

package io.endeavour.stocks.vo;

import java.math.BigDecimal;
import java.util.Objects;

public class StateVolumeInsightVO {
    private String tickerSymbol;
    private BigDecimal volume;

    public StateVolumeInsightVO() {
    }

    public StateVolumeInsightVO(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public BigDecimal getVolume() {
        return volume;
    }

    public void setVolume(BigDecimal volume) {
        this.volume = volume;
    }

    @Override
    public String toString() {
        return "StateVolumeInsightVO{" +
                "tickerSymbol='" + tickerSymbol + '\'' +
                ", volume=" + volume +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StateVolumeInsightVO that = (StateVolumeInsightVO) o;
        return Objects.equals(tickerSymbol, that.tickerSymbol);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(tickerSymbol);
    }
}

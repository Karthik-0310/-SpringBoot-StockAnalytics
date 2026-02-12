package io.endeavour.stocks.remote.vo;

import java.util.List;
import java.util.Objects;

public class CumulativeReturnRequestVO {

    private List<String> tickers;

    public List<String> getTickers() {
        return tickers;
    }

    public void setTickers(List<String> tickers) {
        this.tickers = tickers;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CumulativeReturnRequestVO that = (CumulativeReturnRequestVO) o;
        return Objects.equals(tickers, that.tickers);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(tickers);
    }

    @Override
    public String toString() {
        return "CumulativeReturnRequestVO{" +
                "tickersList=" + tickers +
                '}';
    }
}

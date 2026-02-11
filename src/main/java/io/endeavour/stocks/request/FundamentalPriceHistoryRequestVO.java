package io.endeavour.stocks.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Objects;

public class FundamentalPriceHistoryRequestVO {

    @NotNull(message = "Ticekr Symbol is mandatory and cannot be null")
    @NotBlank(message = "Ticker Symbol is mandatory and cannot be blank")
    private String tickerSymbol;

    @NotNull(message = "From date is mandatory and cannot be null")
    @Past(message = "From date cannot be current date or in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fromDate;

    @NotNull(message = "To date is mandatory and cannot be null")
    @Past(message = "To date cannot be current date or in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate toDate;

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FundamentalPriceHistoryRequestVO that = (FundamentalPriceHistoryRequestVO) o;
        return Objects.equals(tickerSymbol, that.tickerSymbol) && Objects.equals(fromDate, that.fromDate) && Objects.equals(toDate, that.toDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tickerSymbol, fromDate, toDate);
    }

    @Override
    public String toString() {
        return "FundamentalPriceHistoryRequestVO{" +
                "tickerSymbol='" + tickerSymbol + '\'' +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                '}';
    }
}

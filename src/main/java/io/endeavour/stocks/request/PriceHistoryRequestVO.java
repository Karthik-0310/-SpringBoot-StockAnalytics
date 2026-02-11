package io.endeavour.stocks.request;

import io.endeavour.stocks.vo.StockPriceHistoryVO;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class PriceHistoryRequestVO {

    @NotNull(message = "tickersList is mandatory and cannot be not null")
    @NotEmpty(message = "Tickers List cannot be empty")
    private List<String> tickersList;

    @NotNull(message = "From date is mandatory and cannot be null")
    @Past(message = "From date cannot be current date or in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fromDate;

    @NotNull(message = "To date is mandatory and cannot be null")
    @Past(message = "To date cannot be current date or in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate toDate;


    public List<String> getTickersList() {
        return tickersList;
    }

    public void setTickersList(List<String> tickersList) {
        this.tickersList = tickersList;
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
    public String toString() {
        return "PriceHistoryRequestVO{" +
                "tickersList=" + tickersList +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PriceHistoryRequestVO that = (PriceHistoryRequestVO) o;
        return Objects.equals(tickersList, that.tickersList) && Objects.equals(fromDate, that.fromDate) && Objects.equals(toDate, that.toDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tickersList, fromDate, toDate);
    }
}

package io.endeavour.stocks.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class SubSectorTopPerformingStocksRequestVO {

        @NotNull(message = "From date is mandatory and cannot be null")
        @Past(message = "From date cannot be current date or in the future")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        private LocalDate fromDate;

        @NotNull(message = "To date is mandatory and cannot be null")
        @Past(message = "To date cannot be current date or in the future")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        private LocalDate toDate;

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
        return "SubSectorTopPerformingStocksRequestVO{" +
                "fromDate=" + fromDate +
                ", toDate=" + toDate +
                '}';
    }
}

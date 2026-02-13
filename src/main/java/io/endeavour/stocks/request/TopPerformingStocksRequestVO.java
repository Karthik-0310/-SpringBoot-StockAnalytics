package io.endeavour.stocks.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@Schema(name = "TopPerformingStocksRequestVO", description = "Object that gets the limit and time period inputs for which Performance for each stock calculated")
public class TopPerformingStocksRequestVO {

    @Positive(message = "Limit should always be a positive integer")
    @NotNull(message = "Limit value is mandatory and cannot be null")
    @Max(value = 20, message = "Limit cannot be more than 20")
    @Schema(name = "limit",
            description = "The limit of number of Top Performing Stocks to be returned. Must be positive and max value allowed is 20")
    private int limit;

    @NotNull(message = "From date is mandatory and cannot be null")
    @Past(message = "From date cannot be current date or in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Schema(name = "fromDate",
            description = """
                Date representing the start of the period for which cumulative returns need to be calculated.
                Cannot be greater than toDate.
                Cannot be in the future.
                """,
            example = "2021-06-01")
    private LocalDate fromDate;

    @NotNull(message = "To date is mandatory and cannot be null")
    @Past(message = "To date cannot be current date or in the future")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Schema(
            name = "toDate",
            description = """
                Date representing the end of the period for which cumulative returns need to be calculated.
                Cannot be earlier than fromDate.
                Cannot be in the future.
                """,
            example = "2025-07-20"
    )
    private LocalDate toDate;

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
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
        return "TopPerformingStocksRequestVO{" +
                "limit=" + limit +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                '}';
    }
}

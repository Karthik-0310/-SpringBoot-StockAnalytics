package io.endeavour.stocks.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class SpecificPriceHistoryRequestVO {

    @NotNull(message = "Ticekr Symbol is mandatory and cannot be null")
    @NotBlank(message = "Ticker Symbol is mandatory and cannot be blank")
    private String tickerSymbol;


    @NotNull(message = "Trading date is mandatory and cannot be null")
    @Past(message = "Trading date cannot be current date or in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate tradingDate;

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public LocalDate getTradingDate() {
        return tradingDate;
    }

    public void setTradingDate(LocalDate tradingDate) {
        this.tradingDate = tradingDate;
    }
}

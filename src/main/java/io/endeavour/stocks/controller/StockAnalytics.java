package io.endeavour.stocks.controller;

import io.endeavour.stocks.entity.crud.Person;
import io.endeavour.stocks.service.MarketAnalyticsService;
import io.endeavour.stocks.vo.CityPriceSummaryVO;
import io.endeavour.stocks.vo.StateVolumeInsightVO;
import io.endeavour.stocks.vo.TopGainerVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.List;

@RestController
@RequestMapping(value = "/analytics")
public class StockAnalytics {

    @Autowired
    private MarketAnalyticsService marketAnalyticsService;

    @GetMapping("/volume-by-state-and-date")
    public StateVolumeInsightVO getStockVolumeByDateRange(
            @RequestParam String state,
            @RequestParam String tradingDate) {

        StateVolumeInsightVO highestVolume = marketAnalyticsService
                .getHighestVolumeByState(state, LocalDate.parse(tradingDate.trim()));

        return highestVolume;
    }

    @GetMapping("/avg-open-close-by-city-and-date")
    public List<CityPriceSummaryVO> getAvgOpenCloseByCityAndDate(
            @RequestParam String city,
            @RequestParam String tradingDate) {

        List<CityPriceSummaryVO> summary = marketAnalyticsService
                .getAverageOpenCloseByCity(city, LocalDate.parse(tradingDate.trim()));
        return summary;
    }

    @GetMapping("/top-gainer-by-state-and-date")
    public List<TopGainerVO> getTopGainerByStateAndDate(
            @RequestParam String state,
            @RequestParam String tradingDate) {

        List<TopGainerVO> topGainer = marketAnalyticsService
                .getTopGainerByState(state, LocalDate.parse(tradingDate.trim()));
        return topGainer;
    }








}

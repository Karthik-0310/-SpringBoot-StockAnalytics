package io.endeavour.stocks.service;

import io.endeavour.stocks.dao.*;
import io.endeavour.stocks.entity.stocks.SectorLookup;
import io.endeavour.stocks.entity.stocks.StockFundamentals;
import io.endeavour.stocks.entity.stocks.SubsectorLookup;
import io.endeavour.stocks.repository.stocks.SectorLookupRepository;
import io.endeavour.stocks.repository.stocks.StockFundamentalsRepository;
import io.endeavour.stocks.repository.stocks.SubSectorLookupRepository;
import io.endeavour.stocks.vo.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class MarketAnalyticsService {

    private static final Logger LOGGER = LoggerFactory.getLogger(MarketAnalyticsService.class);
    private final PriceHistoryDAO priceHistoryDAO;
    private final StockFundamentalsDAO stockFundamentalsDAO;
    private final CompanyLocationsDAO companyLocationsDAO;
    private final StockLookupDAO stockLookupDAO;
    private final HighestVolumeDAO highestVolumeDAO;
    private final CityPriceSummaryDAO cityPriceSummaryDAO;
    private final TopGainerDAO topGainerDAO;
    private final SectorLookupRepository sectorLookupRepository;
    private final SubSectorLookupRepository subSectorLookupRepository;

    StockFundamentalsRepository stockFundamentalsRepository;

    @Autowired // Constructor Autowiring
    public MarketAnalyticsService(PriceHistoryDAO priceHistoryDAO,
                                  StockFundamentalsDAO stockFundamentalsDAO, CompanyLocationsDAO companyLocationsDAO, StockLookupDAO stockLookupDAO, HighestVolumeDAO highestVolumeDAO, CityPriceSummaryDAO cityPriceSummaryDAO, TopGainerDAO topGainerDAO, StockFundamentalsRepository stockFundamentalsRepository, SectorLookupRepository sectorLookupRepository, SubSectorLookupRepository subSectorLookupRepository) {
        this.priceHistoryDAO = priceHistoryDAO;
        this.stockFundamentalsDAO = stockFundamentalsDAO;
        this.companyLocationsDAO = companyLocationsDAO;
        this.stockLookupDAO = stockLookupDAO;
        this.highestVolumeDAO = highestVolumeDAO;
        this.cityPriceSummaryDAO = cityPriceSummaryDAO;
        this.topGainerDAO = topGainerDAO;
        this.stockFundamentalsRepository = stockFundamentalsRepository;
        this.sectorLookupRepository = sectorLookupRepository;
        this.subSectorLookupRepository = subSectorLookupRepository;
    }

    // Change from LocalDate tradingDate to fromDate and toDate
    public List<StockPriceHistoryVO> getSingleStockPriceHistory(String tickerSymbol, LocalDate fromDate, LocalDate toDate, Optional<String> sortColumn, Optional<String> sortOrder) {
        String sortColumnString = sortColumn.orElse("TRADINGDATE");
        String sortOrderString = sortOrder.orElse("ASC");

        Comparator sortComparator = switch (sortColumnString.toUpperCase()) {
            case ("TRADINGDATE") -> Comparator.comparing(StockPriceHistoryVO::getTradingDate);
            case ("OPENPRICE") -> Comparator.comparing(StockPriceHistoryVO::getOpenPrice);
            case ("CLOSEPRICE") -> Comparator.comparing(StockPriceHistoryVO::getClosePrice);
            case ("HIGHPRICE") -> Comparator.comparing(StockPriceHistoryVO::getHighPrice);
            case ("LOWPRICE") -> Comparator.comparing(StockPriceHistoryVO::getLowPrice);
            case ("TICKERSYMBOL") -> Comparator.comparing(StockPriceHistoryVO::getTickerSymbol);
            default -> throw new IllegalStateException("Unexpected value: " + sortColumnString.toUpperCase());
        };

        //If sort is desc, reverse the comparator
        if(sortOrderString.equalsIgnoreCase("DESC")){
            sortComparator = sortComparator.reversed();
        }

        List<StockPriceHistoryVO> priceHistoryList = priceHistoryDAO.getSingleStockPriceHistory(tickerSymbol, fromDate, toDate);

        priceHistoryList.sort(sortComparator);

        return priceHistoryList;
    }

    public List<StockPriceHistoryVO> getMultiplePriceHistory(List<String> tickersList, LocalDate fromDate, LocalDate  toDate){
        return priceHistoryDAO.getMultiplePriceHistory(tickersList, fromDate, toDate);
    }

    public List<StockFundamentalsWithNamesVO> getAllStockFundamentalsWithNames(){

        List<StockFundamentalsWithNamesVO> allStockFundamentalsWithNamesList = stockFundamentalsDAO.getAllStockFundamentalsWithNames();
        return allStockFundamentalsWithNamesList.stream()
        .sorted(Comparator.comparing(StockFundamentalsWithNamesVO::getTickerSymbol))
        .toList();

    }

    public List<CompanyLocationsVO> getAllCompanyLocations(){
        List<CompanyLocationsVO> allCompanyLocationsList = companyLocationsDAO.getCompanyLocations();
        return allCompanyLocationsList;
    }

    public List<StocksLookupVO> getAllStocks(){
        List<StocksLookupVO> allStocksList = stockLookupDAO.getAllStocks();
        return allStocksList;
    }

    public StateVolumeInsightVO getHighestVolumeByState(String state, LocalDate tradingDate){
        StateVolumeInsightVO highestVolumeByState = highestVolumeDAO.getHighestVolumeDAO(state, tradingDate);
        return highestVolumeByState;
    }

    public List<CityPriceSummaryVO> getAverageOpenCloseByCity(String city, LocalDate tradingDate) {
        List<CityPriceSummaryVO> summary = cityPriceSummaryDAO.getAverageOpenCloseByCity(city, tradingDate);
        return summary;
    }

    public List<TopGainerVO> getTopGainerByState(String state, LocalDate tradingDate) {
        List<TopGainerVO> topGainer = topGainerDAO.getTopGainerByState(state, tradingDate);
        return topGainer;
    }


    public List<StockFundamentals> getAllStockFundamentalsJPA() {
        return stockFundamentalsRepository.findAll().stream()
                .sorted(Comparator.comparing(StockFundamentals::getTickerSymbol))
                .toList();
    }

    //Method to get all sectors list
    public List<SectorLookup> getAllSectorsList(){
        return sectorLookupRepository.findAll();
    }

    //Method to get all subSectors List
    public List<SubsectorLookup> getAllSubSectors(){
        return subSectorLookupRepository.findAll();
    }





}

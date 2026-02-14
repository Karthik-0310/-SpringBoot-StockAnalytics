package io.endeavour.stocks.service;

import io.endeavour.stocks.StockException;
import io.endeavour.stocks.dao.*;
import io.endeavour.stocks.entity.stocks.*;
import io.endeavour.stocks.remote.StockCalculationsClient;
import io.endeavour.stocks.remote.vo.CumulativeReturnRequestVO;
import io.endeavour.stocks.remote.vo.CumulativeReturnResponseVO;
import io.endeavour.stocks.repository.stocks.SectorRepository;
import io.endeavour.stocks.repository.stocks.StockFundamentalsRepository;
import io.endeavour.stocks.repository.stocks.StocksPriceHistoryRepository;
import io.endeavour.stocks.repository.stocks.SubSectorRepository;
import io.endeavour.stocks.vo.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MarketAnalyticsService {

    private static final Logger LOGGER = LoggerFactory.getLogger(MarketAnalyticsService.class);
    private final PriceHistoryDAO priceHistoryDAO;
    private final StockFundamentalsDAO stockFundamentalsDAO;
    private final StockFundamentalsRepository stockFundamentalsRepository;
    private final CompanyLocationsDAO companyLocationsDAO;
    private final StockLookupDAO stockLookupDAO;
    private final HighestVolumeDAO highestVolumeDAO;
    private final CityPriceSummaryDAO cityPriceSummaryDAO;
    private final TopGainerDAO topGainerDAO;
    private final SectorRepository sectorRepository;
    private final SubSectorRepository subSectorRepository;
    private final StocksPriceHistoryRepository stocksPriceHistoryRepository;
    private final StockCalculationsClient stockCalculationsClient;


    @Autowired // Constructor Autowiring
    public MarketAnalyticsService(PriceHistoryDAO priceHistoryDAO, StockFundamentalsDAO stockFundamentalsDAO, CompanyLocationsDAO companyLocationsDAO, StockLookupDAO stockLookupDAO, HighestVolumeDAO highestVolumeDAO, CityPriceSummaryDAO cityPriceSummaryDAO, TopGainerDAO topGainerDAO, SectorRepository sectorRepository, SubSectorRepository subSectorRepository, StocksPriceHistoryRepository stocksPriceHistoryRepository, StockFundamentalsRepository stockFundamentalsRepository, StockCalculationsClient stockCalculationsClient) {
        this.priceHistoryDAO = priceHistoryDAO;
        this.stockFundamentalsDAO = stockFundamentalsDAO;
        this.companyLocationsDAO = companyLocationsDAO;
        this.stockLookupDAO = stockLookupDAO;
        this.highestVolumeDAO = highestVolumeDAO;
        this.cityPriceSummaryDAO = cityPriceSummaryDAO;
        this.topGainerDAO = topGainerDAO;
        this.sectorRepository = sectorRepository;
        this.subSectorRepository = subSectorRepository;
        this.stocksPriceHistoryRepository = stocksPriceHistoryRepository;
        this.stockFundamentalsRepository = stockFundamentalsRepository;
        this.stockCalculationsClient = stockCalculationsClient;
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
    public List<Sector> getAllSectorsList(){
        return sectorRepository.findAll();
    }

    //Method to get all subSectors List
    public List<SubSector> getAllSubSectors(){
        return subSectorRepository.findAll();
    }


    public List<StockFundamentals> getStockFundamentalsForSector(int sectorID) {
        return stockFundamentalsRepository.findBySector_SectorID(sectorID);
    }

    public Optional<StocksPriceHistory> getSpecificStockPriceHistory(String tickerSymbol, LocalDate tradingDate) {

        StocksPriceHistoryPK priceHistoryPK = new StocksPriceHistoryPK();
        priceHistoryPK.setTickerSymbol(tickerSymbol);
        priceHistoryPK.setTradingDate(tradingDate);

        return stocksPriceHistoryRepository.findById(priceHistoryPK);
    }

    public List<TopStockBySectorVO> getTopStockForEachSector() {
        List<TopStockBySectorVO> topStockForEachSector = stockFundamentalsRepository.getTopStockForEachSector();
        List<TopStockBySectorVO> sortedTopStockSectorList = topStockForEachSector.stream()
                .sorted(Comparator.comparing(TopStockBySectorVO::getSectorName))
                .toList();
        return sortedTopStockSectorList;
    }

    // Top 3 stocks by market cap for each sector of the economy *** (IMPORTANT) ***
    public List<SectorTopStocksVO> getTopThreeStocksPerSector(){
        List<TopStockBySectorVO> flat = stockFundamentalsRepository.getTopThreeStocksPerSector();

        Map<Integer, List<TopStockBySectorVO>> grouped =
                flat.stream().collect(Collectors.groupingBy(TopStockBySectorVO::getSectorID));

        List<SectorTopStocksVO> result = new ArrayList<>();

        for (List<TopStockBySectorVO> rows : grouped.values()) {
            SectorTopStocksVO sector = new SectorTopStocksVO();
            sector.setSectorID(rows.get(0).getSectorID());
            sector.setSectorName(rows.get(0).getSectorName());

            List<TopStockItemVO> items = new ArrayList<>();
            for (TopStockBySectorVO r : rows) {
                TopStockItemVO item = new TopStockItemVO();
                item.setTickerSymbol(r.getTickerSymbol());
                item.setTickerName(r.getTickerName());
                item.setMarketCap(r.getMarketCap());
                items.add(item);
            }

            sector.setTopStocks(items);
            result.add(sector);
        }

        return result;
    }


    public FundamentalVO getFundamentalPriceHistory(String tickerSymbol, LocalDate fromDate, LocalDate toDate) {
        List<FundamentalsPriceHistoryVO>  fundamentalPriceHistoryList = stocksPriceHistoryRepository.getFundamentalPriceHistory(fromDate, toDate, tickerSymbol);
        FundamentalVO fundamentalVO = new FundamentalVO();

        //List that contains the trading history for the given stock
        List<TradingHistoryVO> tradingHistoryVOList = new ArrayList<>();

        //For each  iteration of original list, set Fundamental records into the main Fundamentals object and construct
        //a TradingHistoryVO object a
        fundamentalPriceHistoryList.forEach(eachPriceHistoryRecord -> {
            fundamentalVO.setTickerSymbol(eachPriceHistoryRecord.getTickerSymbol());
            fundamentalVO.setTickerName(eachPriceHistoryRecord.getTickerName());
            fundamentalVO.setMarketCap(eachPriceHistoryRecord.getMarketCap());
            fundamentalVO.setCurrentRatio(eachPriceHistoryRecord.getCurrentRatio());

            //Each iteration of this list is a trading history list
            TradingHistoryVO tradingHistoryVO = new TradingHistoryVO();
            tradingHistoryVO.setTradingDate(eachPriceHistoryRecord.getTradingDate());
            tradingHistoryVO.setOpenPrice(eachPriceHistoryRecord.getOpenPrice());
            tradingHistoryVO.setClosePrice(eachPriceHistoryRecord.getClosePrice());
            tradingHistoryVO.setHighPrice(eachPriceHistoryRecord.getHighPrice());
            tradingHistoryVO.setLowPrice(eachPriceHistoryRecord.getLowPrice());
            tradingHistoryVOList.add(tradingHistoryVO);

        });
           fundamentalVO.setTradingHistory(tradingHistoryVOList);
           return fundamentalVO;
    }

    //Method to get Top N stocks
    public List<StockFundamentals> getTopNStocksUsingNativeSQL(int num) {
        return stockFundamentalsRepository.getTopNStocksSQL(num);
    }

    //Method to get Top N stocks using JPQL
    public List<StockFundamentals> getTopNStocksUsingJPQL(int num) {
        return stockFundamentalsDAO.getTopNStocksJPQL(num);
    }

    public List<StockFundamentals> getTopNStocksUsingCriteriaAPI(int num) {
        return stockFundamentalsDAO.getTopNStocksCriteriaAPI(num);
    }


    public List<StockFundamentals> getNotNullCurrentRatioStocks(){
        return stockFundamentalsRepository.getNotNullCurrentRatioStocks();
    }


    /**
     * Method to getTopNPerformingStocks
     * @param fromDate
     * @param toDate
     * @param num
     * @return
     */
    public List<StockFundamentals> getTopNPerformingStocks(LocalDate fromDate, LocalDate toDate, int num){
        List<StockFundamentals> allStocksList = stockFundamentalsRepository.findAll();

        List<String> allTickerSymbolsList = allStocksList.stream()
                .map(StockFundamentals::getTickerSymbol)
                .toList();

        LOGGER.info("Sent {} of stocks to the Cumulative Return endpoint of the Calculations API", allTickerSymbolsList.size());

        CumulativeReturnRequestVO requestVO = new CumulativeReturnRequestVO();
        requestVO.setTickers(allTickerSymbolsList);

        List<CumulativeReturnResponseVO> cumulativeReturnList = stockCalculationsClient.getCumulativeReturn(fromDate, toDate, requestVO);

        if(cumulativeReturnList==null || cumulativeReturnList.isEmpty() || cumulativeReturnList.size()==0){
            throw new StockException("Calculation API is down");
        }

        //Convert above one-one list to a Map
        Map<String, BigDecimal> cumulativeReturnByTickerMap = cumulativeReturnList.stream()
                .filter(cumulativeReturnResponseVO -> cumulativeReturnResponseVO.getCumulativeReturn() != null) //Code fix to handle scenario when a null Cumulative Return
                .collect(Collectors.toMap(
                        CumulativeReturnResponseVO::getTickerSymbol,
                        CumulativeReturnResponseVO::getCumulativeReturn
                ));

        LOGGER.info("Received cumulative Return response for {} stocks from the Calculations API", cumulativeReturnList.size());


        //For each entry in the AllStocksList, set cumulativeReturn into the Entity object by getting cumulative return value from the earlier map
        allStocksList.forEach(eachStock -> {
            eachStock.setCumulativeReturn(cumulativeReturnByTickerMap.get(eachStock.getTickerSymbol()));
        });

        List<StockFundamentals> finaloutputList = allStocksList.stream()
                .filter(stockFundamentals -> stockFundamentals.getCumulativeReturn() != null)
                .sorted(Comparator.comparing(StockFundamentals::getCumulativeReturn).reversed())
                .limit(num)
                .toList();

        return finaloutputList;
    }

    /**
     * Top 5 stocks by cumulative return for each subsector
     * @param fromDate
     * @param toDate
     * @return
     */
    public List<SubSectorTopStocksVO> getTopNStocksBySubSector(LocalDate fromDate, LocalDate toDate) {
        List<StockFundamentals> allStocksList = stockFundamentalsRepository.findAll();

        List<String> allTickerSymbolsList = allStocksList.stream()
                .map(StockFundamentals::getTickerSymbol)
                .toList();

        LOGGER.info("Sent {} of stocks to the Cumulative Return endpoint of the Calculations API", allTickerSymbolsList.size());

        CumulativeReturnRequestVO requestVO = new CumulativeReturnRequestVO();
        requestVO.setTickers(allTickerSymbolsList);

        List<CumulativeReturnResponseVO> cumulativeReturnList =
                stockCalculationsClient.getCumulativeReturn(fromDate, toDate, requestVO);

        Map<String, BigDecimal> cumulativeReturnByTickerMap = cumulativeReturnList.stream()
                .collect(Collectors.toMap(
                        CumulativeReturnResponseVO::getTickerSymbol,
                        CumulativeReturnResponseVO::getCumulativeReturn
                ));

        LOGGER.info("Received cumulative Return response for {} stocks from the Calculations API", cumulativeReturnList.size());

        allStocksList.forEach(eachStock ->
                eachStock.setCumulativeReturn(cumulativeReturnByTickerMap.get(eachStock.getTickerSymbol()))
        );

        Map<Integer, List<StockFundamentals>> groupedBySubSector = allStocksList.stream()
                .filter(stock -> stock.getSubSector() != null)
                .filter(stock -> stock.getCumulativeReturn() != null)
                .collect(Collectors.groupingBy(StockFundamentals::getSubSectorID));

        List<SubSectorTopStocksVO> result = new ArrayList<>();
        for (List<StockFundamentals> rows : groupedBySubSector.values()) {
            if (rows.isEmpty()) {
                continue;
            }

            StockFundamentals first = rows.get(0);
            SubSectorTopStocksVO subSector = new SubSectorTopStocksVO();
            subSector.setSubSectorID(first.getSubSectorID());
            subSector.setSubSectorName(first.getSubSectorName());
            subSector.setSectorName(first.getSectorName());

            List<TopStockBySubSectorItemVO> items = rows.stream()
                    .sorted(Comparator.comparing(StockFundamentals::getCumulativeReturn).reversed())
                    .limit(5)
                    .map(stock -> {
                        TopStockBySubSectorItemVO item = new TopStockBySubSectorItemVO();
                        item.setTickerSymbol(stock.getTickerSymbol());
                        item.setTickerName(stock.getTickerName());
                        item.setCumulativeReturn(stock.getCumulativeReturn());
                        return item;
                    })
                    .toList();

            subSector.setTopStocks(items);
            result.add(subSector);
        }

        result.sort(Comparator.comparing(SubSectorTopStocksVO::getSubSectorName, Comparator.nullsLast(String::compareTo)));
        return result;
    }





}

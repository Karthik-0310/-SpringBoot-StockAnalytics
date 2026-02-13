package io.endeavour.stocks.controller;

import io.endeavour.stocks.entity.stocks.*;
import io.endeavour.stocks.repository.stocks.StockFundamentalsRepository;
import io.endeavour.stocks.request.FundamentalPriceHistoryRequestVO;
import io.endeavour.stocks.request.PriceHistoryRequestVO;
import io.endeavour.stocks.request.SpecificPriceHistoryRequestVO;
import io.endeavour.stocks.request.SubSectorTopPerformingStocksRequestVO;
import io.endeavour.stocks.request.TopPerformingStocksRequestVO;
import io.endeavour.stocks.service.MarketAnalyticsService;
import io.endeavour.stocks.validation.PriceHistoryValidator;
import io.endeavour.stocks.validation.SpecificPriceHistoryValidator;
import io.endeavour.stocks.validation.TopPerformingStocksValidator;
import io.endeavour.stocks.vo.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/stocks")
@Tag(name = "Eureka Stocks API", description = "API that gives interesting insights into the US Stock Market")
public class StocksController {

    //Define a LOGGER instance by passing your current class name.
    private static final Logger LOGGER = LoggerFactory.getLogger(StocksController.class);

    @Autowired
    private MarketAnalyticsService marketAnalyticsService;

    @Autowired
    private StockFundamentalsRepository stockFundamentalsRepository;

    @Autowired
    PriceHistoryValidator priceHistoryValidator;

    @Autowired
    SpecificPriceHistoryValidator specificPriceHistoryValidator;

    @Autowired
    TopPerformingStocksRequestVO topPerformingStocksRequestVO;
    @Autowired
    private TopPerformingStocksValidator topPerformingStocksValidator;

    /**
     * This is opening up layer 2 for @Valid Request Vo's "priceHistoryRequestVO" and "fundamentalPriceHistoryRequestVO" and the corresponding endpoints
     * @param binder
     */
    @InitBinder(value = {"priceHistoryRequestVO", "fundamentalPriceHistoryRequestVO"})
    protected void bindValidator(WebDataBinder binder){
        binder.addValidators(priceHistoryValidator);
    }

    /**
     * his is opening up layer 2 for @Valid Request Vo's "specificPriceHistoryRequestVO" and the corresponding endpoints
     * @param binder
     */
    @InitBinder(value = {"specificPriceHistoryRequestVO"})
    protected void anotherBinder(WebDataBinder binder){
        binder.addValidators(specificPriceHistoryValidator);
    }


    /**\
     * Opeaning up layer 2 for topPerformingStocks
     * @param binder
     */
    @InitBinder(value = "topPerformingStocksrequestVO")
    protected void yetAnotherBinder(WebDataBinder binder){
        binder.addValidators(topPerformingStocksValidator);
    }


    @GetMapping(value = "/getSingleStockPriceHistory/{tickerSymbol}")
    public List<StockPriceHistoryVO> getSingleStockPriceHistory(
            @PathVariable(value = "tickerSymbol") String tickerSymbol,
            @RequestParam(value = "fromDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(value = "toDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate,
            @RequestParam(value = "sortColumn", required = false) Optional<String> sortColumn,
            @RequestParam(value = "sortOrder", required = false) Optional<String> sortOrder) {

        //Input Parameter Validation
        if(fromDate.isAfter(toDate)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "From Date is after To Date");
        }


        List<StockPriceHistoryVO> singlePriceHistoryList = marketAnalyticsService.getSingleStockPriceHistory(
                tickerSymbol, fromDate, toDate, sortColumn, sortOrder);

        //Checking the response from lower layers before sending over.
        if(singlePriceHistoryList == null || singlePriceHistoryList.isEmpty()) {
            LOGGER.error("No Stock Price History found for Ticker Symbol {}", tickerSymbol);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Stock Price History Found"+tickerSymbol+
                    "fromDate: " +fromDate+ " toDate: " +toDate);
        }

        LOGGER.info("Retrieved {} stock Price History records for Ticker Symbol {} in the date range from {} to {}",
                singlePriceHistoryList.size(), tickerSymbol, fromDate, toDate);
        return singlePriceHistoryList;
    }

    /**
     * This Method gets a list of Ticker Symbols, a date range as fromDate and toDate and returns stock price history for all the tcikers
     * in the given date range
     * @return
     */
    @PostMapping(value = "/getMultipleStockPriceHistory")
    public List<StockPriceHistoryVO> getMultiplePriceHistory(@Valid @RequestBody PriceHistoryRequestVO priceHistoryRequestVO){
        LOGGER.info("Input List of tickers: {}, fromDate : {}, toDate : {}",
                priceHistoryRequestVO.getTickersList(), priceHistoryRequestVO.getFromDate(), priceHistoryRequestVO.getToDate());
        System.out.println("Input List of tickers: " + priceHistoryRequestVO.getTickersList()+
                ", fromDate: " +priceHistoryRequestVO.getFromDate() +
                ", toDate: " +priceHistoryRequestVO.getToDate());

        if(priceHistoryRequestVO.getFromDate().isAfter(priceHistoryRequestVO.getToDate())){
            throw  new ResponseStatusException(HttpStatus.BAD_REQUEST, "fromDate cannot be greater than toDate");
        }
        return marketAnalyticsService.getMultiplePriceHistory(priceHistoryRequestVO.getTickersList(),
                priceHistoryRequestVO.getFromDate(),
                priceHistoryRequestVO.getToDate());
    }


    /**
     * Web method that gets all StockFundamentals data with names
     * @return
     */
    @GetMapping(value = "/getAllStockFundamentalsWithNames")
    public List<StockFundamentalsWithNamesVO> getAllStockFundamentalsWithNames(){
        List<StockFundamentalsWithNamesVO> allStockFundamentalsWithNamesList = marketAnalyticsService.getAllStockFundamentalsWithNames();

        if(allStockFundamentalsWithNamesList.isEmpty()){
            LOGGER.error("No Stock Fundamentals data returned from the database");
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Stocks found in the DB");
        }
//        LOGGER.info("retrieved ");
        return allStockFundamentalsWithNamesList;
    }

    @GetMapping(value = "/getCompanyLocations")
    public List<CompanyLocationsVO> getCompanyLocations(){
        List<CompanyLocationsVO> allCopanyLocationsList = marketAnalyticsService.getAllCompanyLocations();
        allCopanyLocationsList.sort(Comparator.comparing(CompanyLocationsVO::getTickerSymbol));
        return allCopanyLocationsList;
    }

    @GetMapping(value = "/getAllStockNames")
    public List<StocksLookupVO> getAllStockNames(){
        List<StocksLookupVO> allStockNamesList = marketAnalyticsService.getAllStocks();
        return allStockNamesList;
    }

    @GetMapping(value = "/getAllStockFundamentalsJPA")
    public List<StockFundamentals> getAllStockFundamentalsJPA(){
        return marketAnalyticsService.getAllStockFundamentalsJPA();
    }


    @GetMapping(value = "/getAllSectors")
    public List<Sector> getAllSectors(){
        return marketAnalyticsService.getAllSectorsList();
    }


    @GetMapping(value = "/getAllSubsectors")
    public List<SubSector> getAllSubSectors(){
        return marketAnalyticsService.getAllSubSectors();
    }


//    Using JPA, get all Stock Fundamental records for a given sectorID
    @GetMapping(value = "/getStockFundamentalsForSector/{sectorID}")
    public List<StockFundamentals> getStockFundamentalsForSector(@PathVariable(value = "sectorID") int sectorID){
        return marketAnalyticsService.getStockFundamentalsForSector(sectorID);
    }

    @PostMapping(value = "/getSpecificStockPriceHistory")
    public ResponseEntity<StocksPriceHistory> getSpecificStockPriceHistory(@Valid @RequestBody SpecificPriceHistoryRequestVO specificPriceHistoryRequestVO){
       return ResponseEntity.of(
               marketAnalyticsService.getSpecificStockPriceHistory(specificPriceHistoryRequestVO.getTickerSymbol(), specificPriceHistoryRequestVO.getTradingDate()));
    }

    //For every sector, get the top Stock by market Cap
    @GetMapping(value = "/getTopStockForEachSector")
    public List<TopStockBySectorVO> getTopStockForEachSector(){
        return marketAnalyticsService.getTopStockForEachSector();
    }

    // Write an API that gives the Top 3 stocks by market cap for each sector of the economy
    @GetMapping(value = "/getTopThreeStocksPerSector")
    public List<SectorTopStocksVO> getTopThreeStocksPerSector(){
        return marketAnalyticsService.getTopThreeStocksPerSector();
    }

    @PostMapping(value = "/getFundamentalPriceHistory")
    public FundamentalVO getFundamentalPriceHistory(@Valid
            @RequestBody FundamentalPriceHistoryRequestVO fundamentalPriceHistoryRequestVO
    ) {
        return marketAnalyticsService.getFundamentalPriceHistory(
                fundamentalPriceHistoryRequestVO.getTickerSymbol(),
                fundamentalPriceHistoryRequestVO.getFromDate(),
                fundamentalPriceHistoryRequestVO.getToDate()
        );
    }

    //API to get Top N stocks
    @GetMapping(value = "/getTopNStocksUsingNativeSQL/{limit}")
    public List<StockFundamentals> getTopNStocksUsingNativeSQL(@PathVariable(value = "limit") int num){
       return marketAnalyticsService.getTopNStocksUsingNativeSQL(num);

    }

    //API to get Top N stocks using JPQL
    @GetMapping(value = "/getTopNStocksUsingJPQL/{limit}")
    public List<StockFundamentals> getTopNStocksUsingJPQL(@PathVariable(value = "limit") int num){
        return marketAnalyticsService.getTopNStocksUsingJPQL(num);

    }

    //API to get Top N stocks using Criteria API
    @GetMapping(value = "/getTopNStocksUsingCriteriaAPI/{limit}")
    public List<StockFundamentals> getTopNStocksUsingCriteriaAPI(@PathVariable(value = "limit") int num){
        return marketAnalyticsService.getTopNStocksUsingCriteriaAPI(num);

    }
    @GetMapping(value = "/getNotNullCurrentRatioStocks")
    public List<StockFundamentals> getNotNullCurrentRatioStocks(){
       return marketAnalyticsService.getNotNullCurrentRatioStocks();
    }



    // Method to get List of Top N performing stocks
    @PostMapping(value = "/getTopNPerformingStocks")
    @Operation(method = "getTopNPerformingStocks", description = "Returns the Top N best performing stocks in the entire market by cumulative return for the given time period")
    public  List<StockFundamentals> getTopNPerformingStocks(@RequestBody @Valid TopPerformingStocksRequestVO topPerformingStocksRequestVO){
        return marketAnalyticsService.getTopNPerformingStocks(
                topPerformingStocksRequestVO.getFromDate(),
                topPerformingStocksRequestVO.getToDate(),
                topPerformingStocksRequestVO.getLimit()
        );
    }

    // Top N stocks by cumulative return for each subsector
    @PostMapping(value = "/getTopFiveStocksBySubSector")
    public List<SubSectorTopStocksVO> getTopFiveStocksBySubSector(@RequestBody @Valid SubSectorTopPerformingStocksRequestVO requestVO) {
        return marketAnalyticsService.getTopNStocksBySubSector(
                requestVO.getFromDate(),
                requestVO.getToDate()
        );
    }


    /**
     * This Execption handler method that captures 2 kinds of exceptions thrown anywhere in the code
     * In this example, IllegalStateException and NullPointerException are captured and a
     * Http Status code 400 for Bad Request is sent back
     * @param
     * @return
     */
    @ExceptionHandler({IllegalStateException.class, NullPointerException.class})
    public ResponseEntity<?> exceptionHandlerMethod(Throwable e){
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }
}

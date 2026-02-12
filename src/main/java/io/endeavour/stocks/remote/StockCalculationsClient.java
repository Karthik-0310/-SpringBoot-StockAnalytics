package io.endeavour.stocks.remote;

import io.endeavour.stocks.config.StockCalcAPIConfig;
import io.endeavour.stocks.remote.vo.CumulativeReturnRequestVO;
import io.endeavour.stocks.remote.vo.CumulativeReturnResponseVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.util.List;

/**
 * this interface represents the Calculations API
 * Each abstract method in this interface represents a end point of the API
 */
@FeignClient(name = "stockCalculationsClient", url = "${client.stock-calculations.url}", configuration = {StockCalcAPIConfig.class})
public interface StockCalculationsClient {

    /**
     * This abstract method represents a Cumulative return endPoint that takes as an Input
     * The timeFram and the list of Stock Ticker Symbols for which the cumulativeReturn
     * performance need to be calculated
     * @param fromDate
     * @param toDate
     * @param requestVO
     * @return
     */
    @PostMapping(value = "/calculate/cumulative-return/{fromDate}/{toDate}")
    public List<CumulativeReturnResponseVO> getCumulativeReturn(@PathVariable(value = "fromDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
                                                                @PathVariable(value = "toDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate,
                                                                @RequestBody CumulativeReturnRequestVO requestVO);


}

package io.endeavour.stocks.repository.stocks;

import io.endeavour.stocks.entity.stocks.StocksPriceHistory;
import io.endeavour.stocks.entity.stocks.StocksPriceHistoryPK;
import io.endeavour.stocks.vo.FundamentalsPriceHistoryVO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface StocksPriceHistoryRepository extends JpaRepository<StocksPriceHistory, StocksPriceHistoryPK> {

    //JPA Scaler query to get Top 3 Stocks per sector
    @Query(name = "StockPriceHistory.FundamentalPriceHistoryMapping", nativeQuery = true)
    List<FundamentalsPriceHistoryVO> getFundamentalPriceHistory(@Param(value = "fromDate") LocalDate fromDate,
                                                                @Param(value = "toDate") LocalDate toDate,
                                                                @Param(value = "tickerSymbol") String tickerSymbol);

    @Query(value = """
    select 
        max(sph.tradingDate)
    from
        StocksPriceHistory sph
""")
    public LocalDate getMaxTradingDate_tradingDate();

}

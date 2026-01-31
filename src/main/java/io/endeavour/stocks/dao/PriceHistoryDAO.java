package io.endeavour.stocks.dao;

import io.endeavour.stocks.StockException;
import io.endeavour.stocks.controller.StocksController;
import io.endeavour.stocks.rowmapper.PriceHsitoryRowMapper;
import io.endeavour.stocks.service.MarketAnalyticsService;
import io.endeavour.stocks.vo.StockPriceHistoryVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class PriceHistoryDAO {

    private static final Logger LOGGER = LoggerFactory.getLogger(StocksController.class);

    @Autowired
    JdbcTemplate jdbcTemplate; //This is a class from Spring JDBC framework that we use to get connection and fire queries into the database.

    @Autowired
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

   public List<StockPriceHistoryVO> getSingleStockPriceHistory(String tickerSymbol, LocalDate fromDate, LocalDate toDate) {
       String query = """
                    select
                        sph.ticker_symbol,
                        sph.trading_date,
                        sph.open_price,
                        sph.close_price,
                        sph.high_price,
                        sph.low_price
                    from
                        endeavour.stocks_price_history sph
                    where
                        sph.ticker_symbol = ?
                        and sph.trading_date between ? and ?
               """;

       try {
           //Passing input parameters into an Object Array and feed that array into the query method of jdbcTemplate
           Object[] inputParams = new Object[]{tickerSymbol, fromDate, toDate};
           List<StockPriceHistoryVO> priceHistoryList = jdbcTemplate.query(query, inputParams, new PriceHsitoryRowMapper());
           return priceHistoryList;
       }catch (Exception e){
           e.printStackTrace();
           throw new StockException("Error retrieving price history for ticker: " + tickerSymbol + " for trading date, fromDate: " + fromDate + ", toDate: " + toDate, e);
       }
   }


   public List<StockPriceHistoryVO> getMultiplePriceHistory(List<String> tickersList, LocalDate fromDate, LocalDate toDate){
       List<StockPriceHistoryVO> priceHistoryList = new ArrayList<>();
       String query = """
                    select
                        sph.ticker_symbol,
                        sph.trading_date,
                        sph.open_price,
                        sph.close_price,
                        sph.high_price,
                        sph.low_price
                    from
                        endeavour.stocks_price_history sph
                    where
                        sph.ticker_symbol IN (:stocksList)
                        and sph.trading_date between :fromDate and :toDate
               """;
       MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
       mapSqlParameterSource.addValue("stocksList", tickersList);
       mapSqlParameterSource.addValue("fromDate", fromDate);
       mapSqlParameterSource.addValue("toDate", toDate);

       try {
           //RowMapper is a lambda function
           priceHistoryList = namedParameterJdbcTemplate.query(query, mapSqlParameterSource,
                   (rs, rowNum) -> {
                       StockPriceHistoryVO stockPriceHistoryVO = new StockPriceHistoryVO(
                               rs.getString("ticker_symbol"),
                               rs.getDate("trading_date").toLocalDate()
                       );
                       stockPriceHistoryVO.setOpenPrice(rs.getBigDecimal("open_price"));
                       stockPriceHistoryVO.setClosePrice(rs.getBigDecimal("close_price"));
                       stockPriceHistoryVO.setHighPrice(rs.getBigDecimal("high_price"));
                       stockPriceHistoryVO.setLowPrice(rs.getBigDecimal("low_price"));
                       return stockPriceHistoryVO;
                   });
           return priceHistoryList;
       }catch (Exception e){
           LOGGER.error("Encountered an error while executing query for tickers {},fromDate,toDate{},the exception root cause{}",
                   tickersList,fromDate,toDate,e.getStackTrace());
           throw new StockException("error retrieving ", e);
       }
   }
}

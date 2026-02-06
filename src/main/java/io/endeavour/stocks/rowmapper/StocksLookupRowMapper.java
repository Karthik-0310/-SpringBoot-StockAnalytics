package io.endeavour.stocks.rowmapper;

import io.endeavour.stocks.vo.StockPriceHistoryVO;
import io.endeavour.stocks.vo.StocksLookupVO;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class StocksLookupRowMapper implements RowMapper<StocksLookupVO> {

    @Nullable
    @Override
    public StocksLookupVO mapRow(ResultSet rs, int rowNum) throws SQLException {
        StocksLookupVO stocksLookupVO = new StocksLookupVO();
        stocksLookupVO.setTickerSymbol(rs.getString("ticker_symbol"));
        stocksLookupVO.setTickerName(rs.getString("ticker_name"));

        return stocksLookupVO;
    }
}

package io.endeavour.stocks.rowmapper;

import io.endeavour.stocks.vo.TopGainerVO;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class TopGainerRowMapper implements RowMapper<TopGainerVO> {

    @Nullable
    @Override
    public TopGainerVO mapRow(ResultSet rs, int rowNum) throws SQLException {
        TopGainerVO topGainer = new TopGainerVO();
        topGainer.setTickerSymbol(rs.getString("ticker_symbol"));
        topGainer.setOpenPrice(rs.getBigDecimal("open_price"));
        topGainer.setClosePrice(rs.getBigDecimal("close_price"));
        topGainer.setGainAmount(rs.getBigDecimal("gain_amount"));
        return topGainer;
    }
}

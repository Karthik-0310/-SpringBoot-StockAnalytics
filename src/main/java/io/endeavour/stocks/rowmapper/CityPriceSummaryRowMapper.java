package io.endeavour.stocks.rowmapper;

import io.endeavour.stocks.vo.CityPriceSummaryVO;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class CityPriceSummaryRowMapper implements RowMapper<CityPriceSummaryVO> {

    @Nullable
    @Override
    public CityPriceSummaryVO mapRow(ResultSet rs, int rowNum) throws SQLException {
        CityPriceSummaryVO summary = new CityPriceSummaryVO();
        summary.setCity(rs.getString("city"));
        summary.setAvgOpenPrice(rs.getBigDecimal("avg_open_price"));
        summary.setAvgClosePrice(rs.getBigDecimal("avg_close_price"));
        return summary;
    }
}

package io.endeavour.stocks.dao;

import io.endeavour.stocks.rowmapper.CityPriceSummaryRowMapper;
import io.endeavour.stocks.vo.CityPriceSummaryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class CityPriceSummaryDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private CityPriceSummaryRowMapper cityPriceSummaryRowMapper;

    public List<CityPriceSummaryVO> getAverageOpenCloseByCity(String city, LocalDate tradingDate) {
        String query = """
                select
                    cl.city as city,
                    avg(sph.open_price) as avg_open_price,
                    avg(sph.close_price) as avg_close_price
                from
                    endeavour.stocks_price_history sph
                join
                    endeavour.company_locations cl
                    on cl.ticker_symbol = sph.ticker_symbol
                where
                    cl.city = ?
                and sph.trading_date = ?
                group by
                    cl.city
                """;

        Object[] params = { city, tradingDate };

        List<CityPriceSummaryVO> results = new ArrayList<>();
        try {
            results = jdbcTemplate.query(query, params, cityPriceSummaryRowMapper);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results;
    }
}

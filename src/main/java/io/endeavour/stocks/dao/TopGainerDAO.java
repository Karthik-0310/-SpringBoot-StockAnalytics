package io.endeavour.stocks.dao;

import io.endeavour.stocks.rowmapper.TopGainerRowMapper;
import io.endeavour.stocks.vo.TopGainerVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class TopGainerDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private TopGainerRowMapper topGainerRowMapper;

    public List<TopGainerVO> getTopGainerByState(String state, LocalDate tradingDate) {
        String query = """
                select
                    cl.ticker_symbol,
                    sph.open_price,
                    sph.close_price,
                    (sph.close_price - sph.open_price) as gain_amount
                from
                    endeavour.stocks_price_history sph
                join
                    endeavour.company_locations cl
                    on cl.ticker_symbol = sph.ticker_symbol
                where
                    cl.state = ?
                and sph.trading_date = ?
                order by
                    gain_amount desc
                limit 1
                """;

        Object[] params = { state, tradingDate };

        List<TopGainerVO> results = new ArrayList<>();
        try {
            results = jdbcTemplate.query(query, params, topGainerRowMapper);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results;
    }
}

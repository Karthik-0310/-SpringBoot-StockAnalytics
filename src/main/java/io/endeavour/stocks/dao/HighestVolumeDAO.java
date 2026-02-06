package io.endeavour.stocks.dao;

import io.endeavour.stocks.rowmapper.HighestVolumeRowMapper;
import io.endeavour.stocks.vo.StateVolumeInsightVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class HighestVolumeDAO {

    @Autowired
    JdbcTemplate jdbcTemplate;
    @Autowired
    HighestVolumeRowMapper highestVolumeRowMapper;

    public StateVolumeInsightVO getHighestVolumeDAO(String state, LocalDate tradingDate) {
        String query = """
                select
                    cl.ticker_symbol,
                    sph.volume as volume
                from
                    endeavour.stocks_price_history sph
                join
                    endeavour.company_locations cl
                    on cl.ticker_symbol = sph.ticker_symbol
                where
                    cl.state = ?
                and sph.trading_date = ?
                order by
                    sph.volume desc
                limit 1
                """;

        Object[] params = { state, tradingDate };

        List<StateVolumeInsightVO> results = jdbcTemplate.query(query, params, highestVolumeRowMapper);
        return results.isEmpty() ? null : results.get(0);
    }

}

package io.endeavour.stocks.dao;

import io.endeavour.stocks.rowmapper.StocksLookupRowMapper;
import io.endeavour.stocks.vo.StocksLookupVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StockLookupDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private StocksLookupRowMapper stocksLookupRowMapper;

    public List<StocksLookupVO> getAllStocks(){
        String query = """
                select
                    *
                from
                    endeavour.stocks_lookup
                """;

        List<StocksLookupVO> stocksLookupList = jdbcTemplate.query(query, stocksLookupRowMapper);

        try {
            stocksLookupList  = jdbcTemplate.query(query, stocksLookupRowMapper);

        }catch (Exception e){
            e.printStackTrace();
        }
        return stocksLookupList;
    }

}




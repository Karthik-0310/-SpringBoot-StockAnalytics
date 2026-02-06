package io.endeavour.stocks.dao;

import io.endeavour.stocks.StockException;
import io.endeavour.stocks.rowmapper.CompanyLocationsRowMapper;
import io.endeavour.stocks.vo.CompanyLocationsVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CompanyLocationsDAO {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public List<CompanyLocationsVO> getCompanyLocations(){
        List<CompanyLocationsVO> companyLocationsVOList = new ArrayList<>();

        String query = """
                select
                    *
                from
                    endeavour.company_locations
                """;
        try{
            List<CompanyLocationsVO> companyLocationsList = jdbcTemplate.query(query, new CompanyLocationsRowMapper());
            return companyLocationsList;
        }catch (Exception e){
            e.printStackTrace();
            throw new StockException("Error retrieving company locations table", e);
        }


    }

}

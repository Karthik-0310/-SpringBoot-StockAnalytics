package io.endeavour.stocks.rowmapper;

import io.endeavour.stocks.vo.CompanyLocationsVO;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CompanyLocationsRowMapper implements RowMapper<CompanyLocationsVO> {

    @Nullable
    @Override
    public CompanyLocationsVO mapRow(ResultSet rs, int rowNum) throws SQLException {

        CompanyLocationsVO companyLocationsVO = new CompanyLocationsVO(rs.getString("ticker_symbol"));
        companyLocationsVO.setAddress(rs.getString("address"));
        companyLocationsVO.setCity(rs.getString("city"));
        companyLocationsVO.setState(rs.getString("state"));
        companyLocationsVO.setZip(rs.getString("zip"));
        companyLocationsVO.setCountry(rs.getString("country"));

        return companyLocationsVO;
    }
}

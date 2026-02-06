package io.endeavour.stocks.rowmapper;

import io.endeavour.stocks.vo.StateVolumeInsightVO;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class HighestVolumeRowMapper implements RowMapper<StateVolumeInsightVO> {

    @Nullable
    @Override
    public StateVolumeInsightVO mapRow(ResultSet rs, int rowNum) throws SQLException {
        StateVolumeInsightVO stateVolumeInsightVO = new StateVolumeInsightVO();
        stateVolumeInsightVO.setTickerSymbol(rs.getString("ticker_symbol"));
        stateVolumeInsightVO.setVolume(rs.getBigDecimal("volume"));

        return stateVolumeInsightVO;
    }
}

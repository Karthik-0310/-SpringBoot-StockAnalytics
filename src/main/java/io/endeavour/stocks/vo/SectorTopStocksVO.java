package io.endeavour.stocks.vo;

import io.endeavour.stocks.entity.stocks.Sector;

import java.util.List;
import java.util.Objects;

public class SectorTopStocksVO {
    private String sectorName;
    private Integer sectorID;
    private List<TopStockItemVO> topStocks;

    public String getSectorName() {
        return sectorName;
    }

    public void setSectorName(String sectorName) {
        this.sectorName = sectorName;
    }

    public Integer getSectorID() {
        return sectorID;
    }

    public void setSectorID(Integer sectorId) {
        this.sectorID = sectorId;
    }

    public List<TopStockItemVO> getTopStocks() {
        return topStocks;
    }

    public void setTopStocks(List<TopStockItemVO> topStocks) {
        this.topStocks = topStocks;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SectorTopStocksVO that = (SectorTopStocksVO) o;
        return Objects.equals(sectorID, that.sectorID);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(sectorID);
    }

    @Override
    public String toString() {
        return "SectorTopStocksVO{" +
                "sectorName='" + sectorName + '\'' +
                ", sectorId=" + sectorID +
                ", topStocks=" + topStocks +
                '}';
    }

}

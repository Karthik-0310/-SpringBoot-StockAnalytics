package io.endeavour.stocks.vo;

import java.util.List;
import java.util.Objects;

public class SubSectorTopStocksVO {
    private Integer subSectorID;
    private String subSectorName;
    private String sectorName;
    private List<TopStockBySubSectorItemVO> topStocks;

    public Integer getSubSectorID() {
        return subSectorID;
    }

    public void setSubSectorID(Integer subSectorID) {
        this.subSectorID = subSectorID;
    }

    public String getSubSectorName() {
        return subSectorName;
    }

    public void setSubSectorName(String subSectorName) {
        this.subSectorName = subSectorName;
    }

    public String getSectorName() {
        return sectorName;
    }

    public void setSectorName(String sectorName) {
        this.sectorName = sectorName;
    }

    public List<TopStockBySubSectorItemVO> getTopStocks() {
        return topStocks;
    }

    public void setTopStocks(List<TopStockBySubSectorItemVO> topStocks) {
        this.topStocks = topStocks;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SubSectorTopStocksVO that = (SubSectorTopStocksVO) o;
        return Objects.equals(subSectorID, that.subSectorID);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(subSectorID);
    }

    @Override
    public String toString() {
        return "SubSectorTopStocksVO{" +
                "subSectorID=" + subSectorID +
                ", subSectorName='" + subSectorName + '\'' +
                ", sectorName='" + sectorName + '\'' +
                ", topStocks=" + topStocks +
                '}';
    }
}

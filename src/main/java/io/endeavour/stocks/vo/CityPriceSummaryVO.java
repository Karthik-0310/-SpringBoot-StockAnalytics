package io.endeavour.stocks.vo;

import java.math.BigDecimal;
import java.util.Objects;

public class CityPriceSummaryVO {
    private String city;
    private BigDecimal avgOpenPrice;
    private BigDecimal avgClosePrice;

    public CityPriceSummaryVO() {
    }

    public CityPriceSummaryVO(String city, BigDecimal avgOpenPrice, BigDecimal avgClosePrice) {
        this.city = city;
        this.avgOpenPrice = avgOpenPrice;
        this.avgClosePrice = avgClosePrice;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public BigDecimal getAvgOpenPrice() {
        return avgOpenPrice;
    }

    public void setAvgOpenPrice(BigDecimal avgOpenPrice) {
        this.avgOpenPrice = avgOpenPrice;
    }

    public BigDecimal getAvgClosePrice() {
        return avgClosePrice;
    }

    public void setAvgClosePrice(BigDecimal avgClosePrice) {
        this.avgClosePrice = avgClosePrice;
    }

    @Override
    public String toString() {
        return "CityPriceSummaryVO{" +
                "city='" + city + '\'' +
                ", avgOpenPrice=" + avgOpenPrice +
                ", avgClosePrice=" + avgClosePrice +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CityPriceSummaryVO that = (CityPriceSummaryVO) o;
        return Objects.equals(city, that.city)
                && Objects.equals(avgOpenPrice, that.avgOpenPrice)
                && Objects.equals(avgClosePrice, that.avgClosePrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, avgOpenPrice, avgClosePrice);
    }
}

package io.endeavour.stocks.entity.stocks;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.endeavour.stocks.vo.TopStockBySectorVO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Objects;

/**
 * This class maps to the stock Fundamentals Table in the Database
 */
@Entity
@Table(name = "stock_fundamentals", schema = "endeavour")
@Schema(name = "StockFundamentals", description = "Represents a unique stock and its financial parameters")
// This Annotation gives a name identifier to the query, contains the actual SQL query and a reference to a RowMapper equivalent
@NamedNativeQuery(name = "StockFundamentals.TopStockBySector", query = """
    with sector_toprank as (
        select
            sf.ticker_symbol,
            sl2.ticker_name,
            sf.market_cap,
            sf.sector_id,
            sl.sector_name,
            rank() over (partition by sf.sector_id order by sf.market_cap desc) as sector_top_rank
        from
            endeavour.stock_fundamentals sf
            join endeavour.sector_lookup sl on sf.sector_id = sl.sector_id
            join endeavour.stocks_lookup sl2 on sf.ticker_symbol = sl2.ticker_symbol
    )
    select
        st.sector_id,
        st.sector_name,
        st.ticker_symbol,
        st.ticker_name,
        st.market_cap
    from
        sector_toprank st
    where
        st.sector_top_rank = 1
""", resultSetMapping = "StockFundamentals.TopStockBySector")
// This annotation defines how to map row from the previous query to a particular VO object using its construction.
//Horrible syntactic equivalent of a RowMapper
@SqlResultSetMapping(name = "StockFundamentals.TopStockBySector",
                     classes = @ConstructorResult(targetClass = TopStockBySectorVO.class,
                                                  columns = {
                                                            @ColumnResult(name = "sector_id", type =  Integer.class),
                                                            @ColumnResult(name = "sector_name", type = String.class),
                                                            @ColumnResult(name = "ticker_symbol", type = String.class),
                                                            @ColumnResult(name = "ticker_name", type = String.class),
                                                            @ColumnResult(name = "market_cap", type = BigDecimal.class)
                                                    }))

@NamedNativeQuery(name = "StockFundamentals.TopThreeStocksBySector", query = """
   with sector_toprank as (
           select
               sf.ticker_symbol,
               sl2.ticker_name,
               sf.market_cap,
               sf.sector_id,
               sl.sector_name,
               rank() over (partition by sf.sector_id order by sf.market_cap desc) as sector_top_rank
           from
               endeavour.stock_fundamentals sf
               join endeavour.sector_lookup sl on sf.sector_id = sl.sector_id
               join endeavour.stocks_lookup sl2 on sf.ticker_symbol = sl2.ticker_symbol
       )
       select
           st.sector_id,
           st.sector_name,
           st.ticker_symbol,
           st.ticker_name,
           st.market_cap
       from
           sector_toprank st
       where
           st.sector_top_rank < 4
       order by
           st.sector_id,
           st.sector_top_rank
""", resultSetMapping = "StockFundamentals.TopThreeStocksBySector")
// This annotation defines how to map row from the previous query to a particular VO object using its construction.
//Horrible syntactic equivalent of a RowMapper
@SqlResultSetMapping(name = "StockFundamentals.TopThreeStocksBySector",
        classes = @ConstructorResult(targetClass = TopStockBySectorVO.class,
                columns = {
                        @ColumnResult(name = "sector_id", type =  Integer.class),
                        @ColumnResult(name = "sector_name", type = String.class),
                        @ColumnResult(name = "ticker_symbol", type = String.class),
                        @ColumnResult(name = "ticker_name", type = String.class),
                        @ColumnResult(name = "market_cap", type = BigDecimal.class)
                }))
public class StockFundamentals implements Comparable<StockFundamentals> {
    @Column(name = "ticker_symbol")
    @Id //Added because ticker_symbol is the primary key for this table
    @Schema(name = "Unique symbol taht represents a company and its Stock in the Equity StockMarket", example = "AMD")
    private String tickerSymbol;

//    @Column(name = "sector_id")
//    private int sectorID;

    @ManyToOne
    @JoinColumn(name = "sector_id")
    @JsonIgnore
    Sector sector;


    @ManyToOne
    @JoinColumn(name = "subsector_id", insertable = false, updatable = false)
    @JsonIgnore
    SubSector subSector;

    @OneToOne
    @PrimaryKeyJoinColumn
    @JsonIgnore
            //n+1 problem with Hibernate
    Stock stock;

    @Column(name = "subsector_id")
    private int subSectorID;

    @Column(name = "market_cap")
    @Schema(name = "Market Cap", description = """
            Represents the dollar amount of the Market Capitalization of the Company. The higher the value,
             more valuable the company to investors
            """,
    example = "350845316945")
    private BigDecimal marketCap;

    @Column(name = "current_ratio")
    @Schema(
            name = "Current Ratio",
            description = """
                Measures a company's ability to pay short-term liabilities using short-term assets.
                Calculated as Current Assets divided by Current Liabilities; values above 1 indicate good liquidity.
                """,
            example = "1.85"
    )
    private BigDecimal currentRatio;

    @Transient //This field is not tied to any table column or table in tha database
    @Schema(name = "Cumulative Return", description = """
    Represents a multiplication factor of the Stock growth or crash, to access Stock Performance. > 1 represents growth,
    while < 1 represents crash
    """,
    example = "1.76")
    private BigDecimal cumulativeReturn;

    public BigDecimal getCumulativeReturn() {
        return cumulativeReturn;
    }

    public void setCumulativeReturn(BigDecimal cumulativeReturn) {
        this.cumulativeReturn = cumulativeReturn;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    /**
     * Custom getter method to simulate Join sectorName instance variable is not present,
     * but this getter method makes Jackson Library generate it on teh JSON side.
     * @return
     */
    @Schema(name = "SubSector Name", description = """
            Name of the sector to which the stocks belong   
            """,
    example = "AMD")
    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    /**
     * Custome getter method to simulate a Join sectorName instance variable is not present,
     * but this getter method makes Jackson library generate it on the JSON side.
     * @return
     */
    public String getSectorName(){
        return this.sector != null ? this.sector.getSectorName() : null;
    }

    public String getSubSectorName(){
        return this.subSector != null ? this.subSector.getSubSectorName() : null;
    }

    public String getTickerName(){
        return this.stock != null ? this.stock.getTickerName() : null;
    }

    //    public int getSectorID() {
//        return sectorID;
//    }
//
//    public void setSectorID(int sectorID) {
//        this.sectorID = sectorID;
//    }

//    public String getRandomJunk(){
//        return this.sectorLookup.getSectorName() + (this.sectorLookup.getSectorID());
//    }


    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public int getSubSectorID() {
        return subSectorID;
    }

    public void setSubSectorID(int subSectorID) {
        this.subSectorID = subSectorID;
    }

    public SubSector getSubSector() {
        return subSector;
    }

    public void setSubSector(SubSector subSector) {
        this.subSector = subSector;
    }

    public BigDecimal getMarketCap() {
        return marketCap;
    }

    public void setMarketCap(BigDecimal marketCap) {
        this.marketCap = marketCap;
    }

    public BigDecimal getCurrentRatio() {
        return currentRatio;
    }

    public void setCurrentRatio(BigDecimal currentRatio) {
        this.currentRatio = currentRatio;
    }

    @Override
    public String toString() {
        return "StockFundamentals{" +
                "tickerSymbol='" + tickerSymbol + '\'' +
                ", sector=" + sector +
                ", subSectorID=" + subSectorID +
                ", marketCap=" + marketCap +
                ", currentRatio=" + currentRatio +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StockFundamentals that = (StockFundamentals) o;
        return Objects.equals(tickerSymbol, that.tickerSymbol);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(tickerSymbol);
    }


    @Override
    public int compareTo(StockFundamentals o) {
        return Comparator.comparing(StockFundamentals::getTickerSymbol, Comparator.nullsLast(String::compareTo))
                .compare(this, o);
    }
}

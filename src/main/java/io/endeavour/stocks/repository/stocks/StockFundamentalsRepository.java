package io.endeavour.stocks.repository.stocks;

import io.endeavour.stocks.entity.stocks.StockFundamentals;
import io.endeavour.stocks.vo.TopStockBySectorVO;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StockFundamentalsRepository extends JpaRepository<StockFundamentals, String> {

    // Fetch related entities in the same query to avoid N+1 selects when loading fundamentals.
    //One way to overcome N+1 problem with ORM
    @EntityGraph(attributePaths = {"stock", "sector", "subSector"})
    List<StockFundamentals> findAll();

    //Method that gets Stock Fundamentals by sectorID
    //Make sure the field being searched on exists, and should be after '_'
    @EntityGraph(attributePaths = {"stock", "sector", "subSector"})
    List<StockFundamentals> findBySector_SectorID(int sectorID);

    // JPA Scalar queries
    @Query(name = "StockFundamentals.TopStockBySector", nativeQuery = true)
    List<TopStockBySectorVO> getTopStockForEachSector();

    //JPA Scaler query to get Top 3 Stocks per sector
    @Query(name = "StockFundamentals.TopThreeStocksBySector", nativeQuery = true)
    List<TopStockBySectorVO> getTopThreeStocksPerSector();

    @Query(nativeQuery = true, value = """
    select
        *
    from
         endeavour.stock_fundamentals sf
    where
         sf.market_cap is not null
     order by 
         sf.market_cap desc
    limit :limitValue
    
""")



    List<StockFundamentals> getTopNStocksSQL(@Param(value = "limitValue") int num);

//    @Query(value = """
//        select
//            sf
//        from
//            StockFundamentals sf
//        where
//            sf.currentRatio is not null
//        order by
//            sf.currentRatio desc
//        """)
//
//
//    @EntityGraph(attributePaths = {"stock", "sector", "subSector"}) // Solves the n+1 problem by doing a left join

        @Query("""
            select sf
            from StockFundamentals sf
                left join fetch sf.sector
                left join fetch sf.subSector
                left join fetch sf.stock
            where 
                   sf.currentRatio is not null
            order by 
                    sf.currentRatio desc
        """)

    List<StockFundamentals> getNotNullCurrentRatioStocks();

}

package io.endeavour.stocks.repository.stocks;

import io.endeavour.stocks.entity.stocks.StockFundamentals;
import io.endeavour.stocks.vo.TopStockBySectorVO;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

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


}

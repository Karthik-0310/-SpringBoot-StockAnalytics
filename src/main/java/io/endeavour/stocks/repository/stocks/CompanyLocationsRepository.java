package io.endeavour.stocks.repository.stocks;

import io.endeavour.stocks.entity.stocks.CompanyLocations;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyLocationsRepository extends JpaRepository<CompanyLocations, String> {

    @Override
    @EntityGraph(attributePaths = "stateLookup")
    List<CompanyLocations> findAll();
}

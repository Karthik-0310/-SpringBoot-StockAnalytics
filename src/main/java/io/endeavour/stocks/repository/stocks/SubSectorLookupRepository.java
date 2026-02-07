package io.endeavour.stocks.repository.stocks;

import io.endeavour.stocks.entity.stocks.SubsectorLookup;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubSectorLookupRepository extends JpaRepository<SubsectorLookup, Integer> {
}

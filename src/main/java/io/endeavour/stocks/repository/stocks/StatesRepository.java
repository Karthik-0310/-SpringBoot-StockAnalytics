package io.endeavour.stocks.repository.stocks;

import io.endeavour.stocks.entity.stocks.States;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StatesRepository extends JpaRepository<States, String> {
}

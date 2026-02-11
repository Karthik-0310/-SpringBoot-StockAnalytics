package io.endeavour.stocks.service;

import io.endeavour.stocks.entity.stocks.CompanyLocations;
import io.endeavour.stocks.repository.stocks.CompanyLocationsRepository;
import io.endeavour.stocks.repository.stocks.StatesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StocksPractiseService {

    private final CompanyLocationsRepository companyLocations;
    private final StatesRepository statesRepository;

    public StocksPractiseService(CompanyLocationsRepository companyLocations, StatesRepository statesRepository) {
        this.companyLocations = companyLocations;
        this.statesRepository = statesRepository;
    }

    //Method to get all company Locations
    public List<CompanyLocations> getAllCompanyLocations(){
        return companyLocations.findAll();
    }

    //Method to get all states
    public List<io.endeavour.stocks.entity.stocks.States> getAllStates(){
        return statesRepository.findAll();
    }



}

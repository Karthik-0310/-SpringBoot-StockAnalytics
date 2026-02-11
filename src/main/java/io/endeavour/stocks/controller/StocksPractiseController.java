package io.endeavour.stocks.controller;

import io.endeavour.stocks.entity.stocks.CompanyLocations;
import io.endeavour.stocks.entity.stocks.States;
import io.endeavour.stocks.service.StocksPractiseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/stockspractise")
public class StocksPractiseController {

    @Autowired
    StocksPractiseService stocksPractiseService;


    //Get all company locations
    @GetMapping(value = "/getAllCompanyLocations")
    public List<CompanyLocations> getAllCompanyLocations(){
        return stocksPractiseService.getAllCompanyLocations();
    }

    //Get all states names
    @GetMapping(value = "/getAllStates")
    public List<States> getAllStates(){
        return stocksPractiseService.getAllStates();
    }


}

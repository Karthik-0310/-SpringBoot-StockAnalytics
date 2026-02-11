package io.endeavour.stocks.entity.stocks;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Table( name = "state_lookup", schema = "endeavour")
public class States {
    @Id
    @Column(name = "state_symbol")
    private String stateSymbol;

    @Column(name = "state_name")
    private String stateName;


    @JsonIgnore
    @OneToMany(mappedBy = "stateLookup")
    List<CompanyLocations> companyLocations;

    public List<CompanyLocations> getCompanyLocations() {
        return companyLocations;
    }

    public void setCompanyLocations(List<CompanyLocations> companyLocations) {
        this.companyLocations = companyLocations;
    }

    public String getStateSymbol() {
        return stateSymbol;
    }

    public void setStateSymbol(String stateSymbol) {
        this.stateSymbol = stateSymbol;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        States states = (States) o;
        return Objects.equals(stateSymbol, states.stateSymbol);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(stateSymbol);
    }

    @Override
    public String toString() {
        return "States{" +
                "stateSymbol='" + stateSymbol + '\'' +
                ", stateName='" + stateName + '\'' +
                '}';
    }
}

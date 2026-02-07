package io.endeavour.stocks.entity.stocks;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "subsector_lookup", schema = "endeavour")
public class SubsectorLookup {

    @Column(name = "subsector_id")
    @Id
    private int subSectorID;

    @Column(name = "subsector_name")
    private String subSectorName;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "sector_id")
    SectorLookup sectorLookup;

    public int getSubSectorID() {
        return subSectorID;
    }

    public void setSubSectorID(int subSectorID) {
        this.subSectorID = subSectorID;
    }

    public String getSubSectorName() {
        return subSectorName;
    }

    public void setSubSectorName(String subSectorName) {
        this.subSectorName = subSectorName;
    }

    public SectorLookup getSectorLookup() {
        return sectorLookup;
    }

    public void setSectorLookup(SectorLookup sectorLookup) {
        this.sectorLookup = sectorLookup;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SubsectorLookup that = (SubsectorLookup) o;
        return subSectorID == that.subSectorID;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(subSectorID);
    }

    @Override
    public String toString() {
        return "SubsectorLookup{" +
                "subSectorID=" + subSectorID +
                ", subSectorName='" + subSectorName + '\'' +
                ", sectorLookup=" + sectorLookup +
                '}';
    }
}

package io.endeavour.stocks.entity.stocks;

import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "sector_lookup", schema = "endeavour")
public class SectorLookup {

    @Column(name = "sector_id")
    @Id
    private int sectorID;

    @Column(name = "sector_name")
    private String sectorName;

    @OneToMany(mappedBy = "sectorLookup", fetch = FetchType.EAGER)
    List<SubsectorLookup> subSectorList;

    public List<SubsectorLookup> getSubSectorList() {
        return subSectorList;
    }

    public void setSubSectorList(List<SubsectorLookup> subSectorList) {
        this.subSectorList = subSectorList;
    }

    public int getSectorID() {
        return sectorID;
    }

    public void setSectorID(int sectorID) {
        this.sectorID = sectorID;
    }

    public String getSectorName() {
        return sectorName;
    }

    public void setSectorName(String sectorName) {
        this.sectorName = sectorName;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SectorLookup that = (SectorLookup) o;
        return sectorID == that.sectorID;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(sectorID);
    }

    @Override
    public String toString() {
        return "Sector_Lookup{" +
                "sectorID=" + sectorID +
                ", sectorName='" + sectorName + '\'' +
                '}';
    }
}

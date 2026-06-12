package ru.yamz.demowms.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "warehouse")
public class Warehouse{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "warehouse_id")
    private Long warehouseID;
    
    @Column(name = "warehouse_address")
    private String warehouseAddress;

    @OneToMany(mappedBy = "warehouse", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Zone>zones = new ArrayList<>();
    

    public void  addZone(Zone zone){
        zones.add(zone);
        zone.setWarehouse(this);
    }

    public void removeZone(Zone zone){
        zones.remove(zone);
        zone.setWarehouse(null);
    }

}

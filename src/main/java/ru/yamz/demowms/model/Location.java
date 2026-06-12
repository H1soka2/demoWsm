package ru.yamz.demowms.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Location")
public class Location{

    @Id
    @GeneratedValue(strategy = GeneratedType.UUID)
    @Column(name = "Location_uuid")
    private UUID locationUUID;

   @Column(name = "location_name")
   private String locationName;

   @ManyToOne
   @JoinColumn(name = "zone_id")
   private Zone zone;
}

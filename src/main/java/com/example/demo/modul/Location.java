package com.example.demo.modul;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Location")
public class Location{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "Location_uuid")
    private UUID locationUUID;

    @Column(name = "location_name")
    private String locationName;

    @ManyToOne
    @JoinColumn(name = "zone_id")
    private Zone zone;
}

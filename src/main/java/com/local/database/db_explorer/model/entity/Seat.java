package com.local.database.db_explorer.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "seat")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seat {

    @Id
    private Long id;

    @Column(nullable = false)
    private String status;        // AVAILABLE, BOOKED

    @Column(nullable = false)
    private String movie;

    private String bookedBy;

    private boolean booked;

    @Version
    @Column(nullable = false)
    private Long version;
}

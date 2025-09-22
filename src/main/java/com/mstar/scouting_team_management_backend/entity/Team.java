package com.mstar.scouting_team_management_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="teams")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer yearlyScore;

    @OneToOne
    @JoinColumn(name="user_id")
    private User user;

    @OneToMany(mappedBy="team", cascade=CascadeType.ALL)
    private List<Unit> units = new ArrayList<>();

    @OneToMany(mappedBy="team", cascade=CascadeType.ALL)
    private List<Leader> leaders = new ArrayList<>();

    @OneToMany(mappedBy="team", cascade=CascadeType.ALL)
    private List<Scout> scouts = new ArrayList<>();
}

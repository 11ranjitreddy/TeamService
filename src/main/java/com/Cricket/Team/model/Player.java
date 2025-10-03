package com.Cricket.Team.model;

import jakarta.persistence.*;

@Entity
@Table(name = "players")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "player_id") // ID column mapping
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Role role;

    // Add ManyToOne mapping to Team
    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    public enum Role {
        BATSMAN, BOWLER, ALL_ROUNDER, WICKET_KEEPER
    }

    public Player() {}

    public Player(Long id, String name, Role role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public Team getTeam() { return team; }
    public void setTeam(Team team) { this.team = team; }
}

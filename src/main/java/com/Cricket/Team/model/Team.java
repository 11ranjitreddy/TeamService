    package com.Cricket.Team.model;

    import jakarta.persistence.*;

    import java.time.LocalDateTime;
    import java.util.List;

    @Entity
    @Table(name = "teams")
    public class Team {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "team_id")
        private Long id;
        private String name;
        private String captain;
        private LocalDateTime createdAt=LocalDateTime.now();

        @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
        @JoinColumn(name = "team_id")
        private List<Player> players;


        public Team(){}

        public Team(Long id, String name,String captain){
            this.id=id;
            this.name=name;
            this.captain=captain;
        }

        public Long getId(){return id;}
        public void setId(Long id){this.id=id;}

        public String getName(){return name;}
        public void setName(String name){this.name=name;}

        public String getCaptain(){return captain;}
        public void setCaptain(String captain){this.captain=captain;}

        public List<Player> getPlayers() {return players;}
        public void setPlayers(List<Player> players) { this.players = players;}


    }

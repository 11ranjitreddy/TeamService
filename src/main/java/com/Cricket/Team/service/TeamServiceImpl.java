package com.Cricket.Team.service;

import com.Cricket.Team.model.Player;
import com.Cricket.Team.model.Team;
import com.Cricket.Team.repository.TeamRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;

    public TeamServiceImpl(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @Override
    public Team createTeam(Team team) {
        // Link each player to the team to avoid detached entity errors
        if (team.getPlayers() != null) {
            for (Player player : team.getPlayers()) {
                player.setTeam(team);
                // Ensure new player IDs
                if (player.getId() != null) {
                    player.setId(null);
                }
            }
        }
        return teamRepository.save(team);
    }

    @Override
    public Team updateTeam(Long id, Team updatedTeam) {
        Team existingTeam = getTeamById(id);
        existingTeam.setName(updatedTeam.getName());
        existingTeam.setCaptain(updatedTeam.getCaptain());

        // Remove old players and add new/updated players
        if (existingTeam.getPlayers() != null) {
            existingTeam.getPlayers().clear();
        }

        if (updatedTeam.getPlayers() != null) {
            for (Player player : updatedTeam.getPlayers()) {
                player.setTeam(existingTeam);
                if (player.getId() != null) {
                    player.setId(null); // treat as new
                }
                existingTeam.getPlayers().add(player);
            }
        }

        return teamRepository.save(existingTeam);
    }

    @Override
    public Team getTeamById(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found"));
    }

    @Override
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    @Override
    public void deleteTeam(Long id) {
        Team existingTeam = getTeamById(id);
        teamRepository.delete(existingTeam);
    }
}

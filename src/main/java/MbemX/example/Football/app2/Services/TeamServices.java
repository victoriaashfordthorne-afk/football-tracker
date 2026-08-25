package MbemX.example.Football.app2.Services;

import MbemX.example.Football.app2.Dto.TeamDto;
import MbemX.example.Football.app2.Entity.Team;
import MbemX.example.Football.app2.Repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamServices {

    private final TeamRepository teamRepository;
    public TeamServices(TeamRepository teamRepository){
        this.teamRepository=teamRepository;
    }

   public List<TeamDto> findAll(){
        List<Team> teams = teamRepository.findAll();
        return teams.stream()
                .map(TeamDto::new)
                .toList();
   }

   public TeamDto findById(Long id){
   Team team = teamRepository.findById(id)
           .orElseThrow(()->new RuntimeException("Team not found"));
        return new TeamDto(team);
   }

   public TeamDto createTeam(TeamDto teamDto){
        Team team = new Team();
        team.setName(teamDto.getName());
        team.setEffective(teamDto.getEffective());
        team.setLocation(teamDto.getLocation());
        team.setPresident(teamDto.getPresident());

        Team saveTeam = teamRepository.save(team);
        return new TeamDto(saveTeam);
   }

   public TeamDto updateTeam(Long id,TeamDto teamDto){
        Team team = teamRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Team not found"));

        team.setName(teamDto.getName());
        team.setEffective(teamDto.getEffective());
        team.setPresident(teamDto.getPresident());
        team.setLocation(teamDto.getLocation());

        Team updateTeam = teamRepository.save(team);
        return new TeamDto(updateTeam);
   }

   public void deleteTeam(Long id){
        Team team = teamRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Team not found"));
        teamRepository.delete(team);
   }
}

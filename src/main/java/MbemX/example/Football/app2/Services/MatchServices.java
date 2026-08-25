package MbemX.example.Football.app2.Services;

import MbemX.example.Football.app2.Dto.MatchDto;
import MbemX.example.Football.app2.Entity.Match;
import MbemX.example.Football.app2.Entity.Stadium;
import MbemX.example.Football.app2.Entity.Team;

import MbemX.example.Football.app2.Repository.MatchRepository;
import MbemX.example.Football.app2.Repository.StadiumRepository;
import MbemX.example.Football.app2.Repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchServices {
    private final MatchRepository matchRepository;
    private final TeamRepository teamRepository;
    private final StadiumRepository stadiumRepository;
    public MatchServices(MatchRepository matchRepository,  TeamRepository teamRepository,
                         StadiumRepository stadiumRepository){
        this.matchRepository = matchRepository;
        this.teamRepository = teamRepository;
        this.stadiumRepository = stadiumRepository;
    }

    public List<MatchDto> findAll(){
        List<Match> matches = matchRepository.findAll();
        return matches.stream()
                .map(MatchDto::new)
                .toList();
    }

    public MatchDto findById(Long id){
        Match match = matchRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Match not found"));
        return new MatchDto(match);
    }

    public MatchDto create(MatchDto matchDto) {


        Team homeTeam = teamRepository.findById(matchDto.getHomeTeamId())
                .orElseThrow(() -> new RuntimeException("Home team not found"));

        Team awayTeam = teamRepository.findById(matchDto.getTeamAwayId())
                .orElseThrow(() -> new RuntimeException("Away team not found"));

        Stadium stadium = stadiumRepository.findById(matchDto.getStadiumId())
                .orElseThrow(() -> new RuntimeException("Stadium not found"));

        Match match = new Match();

        match.setHomeTeam(homeTeam);
        match.setTeamAway(awayTeam);
        match.setStadium(stadium);
        match.setDate(matchDto.getDate());
        match.setHour(matchDto.getHour());

        Match savedMatch = matchRepository.save(match);

        return new MatchDto(savedMatch);
    }

    public MatchDto updateMatch(Long id,MatchDto matchDto){
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Match not found"));

        Team homeTeam = teamRepository.findById(matchDto.getHomeTeamId())
                .orElseThrow(() -> new RuntimeException("Home team not found"));

        Team awayTeam = teamRepository.findById(matchDto.getTeamAwayId())
                .orElseThrow(() -> new RuntimeException("Away team not found"));

        Stadium stadium = stadiumRepository.findById(matchDto.getStadiumId())
                .orElseThrow(() -> new RuntimeException("Stadium not found"));

        match.setHomeTeam(homeTeam);
        match.setTeamAway(awayTeam);
        match.setStadium(stadium);
        match.setDate(matchDto.getDate());
        match.setHour(matchDto.getHour());

        Match updatedMatch = matchRepository.save(match);

        return new MatchDto(updatedMatch);
    }
    public void delete(Long id) {

        if (!matchRepository.existsById(id)) {
            throw new RuntimeException("Match not found");
        }

        matchRepository.deleteById(id);
    }
}

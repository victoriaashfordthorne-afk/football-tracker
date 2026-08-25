package MbemX.example.Football.app2.Services;

import MbemX.example.Football.app2.Dto.StadiumDto;
import MbemX.example.Football.app2.Entity.Stadium;
import MbemX.example.Football.app2.Repository.StadiumRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StadiumServices {
    private final StadiumRepository stadiumRepository;

    public StadiumServices(StadiumRepository stadiumRepository){
        this.stadiumRepository = stadiumRepository;
    }

 public List<StadiumDto> findAll(){
        List<Stadium> stadiums = stadiumRepository.findAll();
        return stadiums.stream()
                .map(StadiumDto::new)
                .toList();
 }

 public StadiumDto findById(Long id){
        return stadiumRepository.findById(id)
                .map(StadiumDto::new)
                .orElseThrow(()->new RuntimeException("Stadium not found"));
 }
 public StadiumDto createStadium(StadiumDto stadiumDto){
        Stadium stadium = new Stadium();
        stadium.setName(stadiumDto.getName());
        stadium.setAbility(stadiumDto.getAbility());
        stadium.setLocation(stadiumDto.getLocation());
        stadium.setParking(stadiumDto.getParking());

     Stadium savedStadium = stadiumRepository.save(stadium);
          return  new StadiumDto(savedStadium);
 }

 public StadiumDto updateStadium(Long id,StadiumDto stadiumDto){
        Stadium stadium = stadiumRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Stadium not found"));
        stadium.setName(stadiumDto.getName());
        stadium.setLocation(stadiumDto.getLocation());
        stadium.setAbility(stadiumDto.getAbility());
        stadium.setParking(stadiumDto.getParking());

        Stadium updateStadium = stadiumRepository.save(stadium);
        return new StadiumDto(updateStadium);
 }
 public void deleteStadium(Long id){
         Stadium stadium = stadiumRepository.findById(id)
                 .orElseThrow(()->new RuntimeException("stadium not found"));
         stadiumRepository.delete(stadium);
 }
}

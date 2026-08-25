package MbemX.example.Football.app2.Repository;

import MbemX.example.Football.app2.Entity.Stadium;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StadiumRepository  extends JpaRepository<Stadium,Long> {
}

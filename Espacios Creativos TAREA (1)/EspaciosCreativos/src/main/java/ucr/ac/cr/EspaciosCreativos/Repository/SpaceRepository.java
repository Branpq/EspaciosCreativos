package ucr.ac.cr.EspaciosCreativos.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ucr.ac.cr.EspaciosCreativos.Model.Space;

import java.util.List;

@Repository
public interface SpaceRepository extends JpaRepository<Space, Integer> {

    List<Space> findByType(String type);

    List<Space> findByLocation(String location);

    List<Space> findAllByOrderByNameAsc();

    @Query("SELECT s FROM Space s WHERE s.type = :type")
    List<Space> buscarType(@Param("type") String type);

    @Query("SELECT s FROM Space s WHERE s.location = :location")
    List<Space> buscarLocation(@Param("location") String location);

}
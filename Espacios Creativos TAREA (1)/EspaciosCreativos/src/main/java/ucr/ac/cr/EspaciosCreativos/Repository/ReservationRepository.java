package ucr.ac.cr.EspaciosCreativos.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ucr.ac.cr.EspaciosCreativos.Model.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    List<Reservation> findByUserId(Integer id);
    List<Reservation> findBySpaceId(Integer id);
    List<Reservation> findByReservationDate(Integer id);
}

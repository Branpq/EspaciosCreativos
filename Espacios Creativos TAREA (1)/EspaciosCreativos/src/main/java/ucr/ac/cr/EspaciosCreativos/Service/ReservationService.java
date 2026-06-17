package ucr.ac.cr.EspaciosCreativos.Service;

import org.springframework.beans.factory.annotation.Autowired;
import ucr.ac.cr.EspaciosCreativos.Model.DTO.ReservationDTO;
import ucr.ac.cr.EspaciosCreativos.Model.DTO.SpaceDTO;
import ucr.ac.cr.EspaciosCreativos.Model.DTO.UserDTO;
import ucr.ac.cr.EspaciosCreativos.Model.Reservation;
import ucr.ac.cr.EspaciosCreativos.Model.Space;
import ucr.ac.cr.EspaciosCreativos.Repository.ReservationRepository;

import java.util.ArrayList;
import java.util.List;

public class ReservationService {

    @Autowired
    private ReservationRepository repository;
    @Autowired
    private UserService userService;
    @Autowired
    private SpaceService spaceService;


    public Reservation create_reservation (Reservation reservation){
        UserDTO user= userService.findByIDUser(reservation.getUser().getId());
        SpaceDTO space = spaceService.findByID(reservation.getSpace().getId());


        if (user!= null && space !=null){
            return reservation;
        }
        return null;
    }

    public List<ReservationDTO> getReservationByUser(Integer id){
        List<Reservation> listR= repository.findByUserId(id);
        List<ReservationDTO> listReservationDTO = new ArrayList<>();
        for (Reservation reser :listR){
            listReservationDTO.add(covertDTO(reser));
        }
        return listReservationDTO;

    }

    public ReservationDTO covertDTO(Reservation reservation){
        return new ReservationDTO(
                reservation.getId(),
                reservation.getSpace().getId(),
                reservation.getSpace().getName(),
                reservation.getUser().getEmail(),
                reservation.getUser().getName(),
                reservation.getDateReserved(),
                reservation.getStatus()
                );
    }
}

package ucr.ac.cr.EspaciosCreativos.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ucr.ac.cr.EspaciosCreativos.Model.DTO.SpaceDTO;
import ucr.ac.cr.EspaciosCreativos.Model.Space;
import ucr.ac.cr.EspaciosCreativos.Repository.SpaceRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SpaceService {

    @Autowired
    private SpaceRepository repository;

    public SpaceDTO saveSpace(Space space) {

        Optional<Space> opt = this.repository.findById(space.getId());

        if (opt.isPresent()) {
            return null;
        }

        return this.convertSpaceDTO(this.repository.save(space));
    }

    public List<SpaceDTO> findAll() {
        return this.convertListDTO(this.repository.findAll());
    }

    public void deleteSpace(Integer id) {
        this.repository.deleteById(id);
    }

    public SpaceDTO editSpace(Integer id, Space spaceEdit) {

        Optional<Space> spaceOp = this.repository.findById(id);

        if (spaceOp.isPresent()) {

            Space space = spaceOp.get();

            space.setName(spaceEdit.getName());
            space.setType(spaceEdit.getType());
            space.setLocation(spaceEdit.getLocation());
            space.setPrice(spaceEdit.getPrice());

            return this.convertSpaceDTO(this.repository.save(space));
        }

        return null;
    }

    public SpaceDTO findByID(Integer id) {

        Optional<Space> optional = this.repository.findById(id);

        if (optional.isPresent()) {
            return this.convertSpaceDTO(optional.get());
        }

        return null;
    }

    public List<SpaceDTO> findByType(String type) {

        return this.convertListDTO(
                this.repository.findByType(type)
        );
    }

    public List<SpaceDTO> findByLocation(String location) {

        return this.convertListDTO(
                this.repository.findByLocation(location)
        );
    }

    public List<SpaceDTO> buscarType(String type) {

        return this.convertListDTO(
                this.repository.buscarType(type)
        );
    }

    public List<SpaceDTO> buscarLocation(String location) {

        return this.convertListDTO(
                this.repository.buscarLocation(location)
        );
    }

    public List<SpaceDTO> findAllByOrderByNameAsc() {

        return this.convertListDTO(
                this.repository.findAllByOrderByNameAsc()
        );
    }

    public SpaceDTO convertSpaceDTO(Space space) {

        SpaceDTO dto = new SpaceDTO();
        dto.setId(space.getId());
        dto.setName(space.getName());
        dto.setLocation(space.getLocation());
        dto.setPrice(space.getPrice());

        return dto;
    }

    public List<SpaceDTO> convertListDTO(List<Space> listSpace) {

        List<SpaceDTO> listDTO = new ArrayList<>();

        for (Space space : listSpace) {
            listDTO.add(this.convertSpaceDTO(space));
        }

        return listDTO;
    }
}
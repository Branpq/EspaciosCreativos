package ucr.ac.cr.EspaciosCreativos.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import ucr.ac.cr.EspaciosCreativos.Model.DTO.SpaceDTO;
import ucr.ac.cr.EspaciosCreativos.Model.Space;
import ucr.ac.cr.EspaciosCreativos.Service.SpaceService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/space")
@CrossOrigin("*")
public class SpaceController {

    @Autowired
    private SpaceService service;

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(this.service.findAll());
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveSpace(
            @Validated @RequestBody Space space,
            BindingResult result
    ) {

        if (result.hasErrors()) {

            Map<String, String> errors = new HashMap<>();

            for (FieldError error : result.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
            }

            return ResponseEntity.badRequest().body(errors);
        }

        SpaceDTO dto = this.service.saveSpace(space);

        if (dto == null) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("El espacio con el id indicado ya existe");
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findByID(@PathVariable Integer id) {

        SpaceDTO dto = this.service.findByID(id);

        if (dto == null) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Espacio no encontrado");
        }

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<?> findByType(@PathVariable String type) {

        if (this.service.findByType(type).isEmpty()) {

            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No hay espacios registrados con ese tipo");
        }

        return ResponseEntity.ok(this.service.findByType(type));
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<?> findByLocation(@PathVariable String location) {

        if (this.service.findByLocation(location).isEmpty()) {

            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No hay espacios registrados en esa ubicación");
        }

        return ResponseEntity.ok(this.service.findByLocation(location));
    }

    @GetMapping("/order")
    public ResponseEntity<?> findAllByOrderByNameAsc() {

        return ResponseEntity.ok(
                this.service.findAllByOrderByNameAsc()
        );
    }

    @GetMapping("/list-type/{type}")
    public ResponseEntity<?> buscarType(@PathVariable String type) {

        return ResponseEntity.ok(
                this.service.buscarType(type)
        );
    }

    @GetMapping("/list-location/{location}")
    public ResponseEntity<?> buscarLocation(@PathVariable String location) {

        return ResponseEntity.ok(
                this.service.buscarLocation(location)
        );
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editSpace(
            @PathVariable Integer id,
            @RequestBody Space space
    ) {

        SpaceDTO dto = this.service.editSpace(id, space);

        if (dto == null) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("El espacio no existe");
        }

        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSpace(@PathVariable Integer id) {

        SpaceDTO dto = this.service.findByID(id);

        if (dto == null) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("El espacio no existe");
        }

        this.service.deleteSpace(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}
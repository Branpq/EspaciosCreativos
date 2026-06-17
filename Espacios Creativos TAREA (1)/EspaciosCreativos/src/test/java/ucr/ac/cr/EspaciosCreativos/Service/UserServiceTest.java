package ucr.ac.cr.EspaciosCreativos.Service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ucr.ac.cr.EspaciosCreativos.Model.User;
import ucr.ac.cr.EspaciosCreativos.Repository.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;
    @BeforeEach
    void setUp() {

        user = new User();

        user.setId(1);

        user.setName("Anyeli");

        user.setEmail("anyi@espacioscreativos.com");

        user.setPassword("Prueba123!");

        user.setRol("Administrador");

    }

    @Test
    void saveUserCorrectamente() {

        // Simulamos que al buscar el ID 1, no encuentra nada (Optional.empty()).
        // Esto significa que el usuario es nuevo y es seguro guardarlo.
        when(userRepository.findById(1)).thenReturn(Optional.empty());


        // Simulamos que al guardar el usuario, se guarda bien y sirvio todo.
        when(userRepository.save(user)).thenReturn(user);


        //se hace la ejecucion
        var resultado = userService.saveUser(user);


        // Se verifica que el resultado no sea nulo que la variable venga con datos
        assertNotNull(resultado);

        // Se comprueba que los datos guardados sean los esperados que se pusiero antes arriba
        assertEquals("Anyeli", resultado.getName());
        assertEquals("anyi@espacioscreativos.com",
                resultado.getEmail());

        // Esto es lo que verifica que los métodos del repositorio si funcionaron
        verify(userRepository).findById(1);

        verify(userRepository).save(user);
    }

    @Test
    void saveUserErrorCuandoYaExiste() {

        // Simulamos que el usuario sí existe en la base de datos.
        when(userRepository.findById(1))
                .thenReturn(Optional.of(user));

        // Ejecutamos el metodo saveUser().
        var resultado = userService.saveUser(user);

        // Verificamos que el resultado sea nulo,
        // ya que el usuario no debe guardarse dos veces.
        assertNull(resultado);

        // Verificamos que el repositorio haya buscado el usuario.
        verify(userRepository).findById(1);

        // Verificamos que el metodo save() nunca se haya ejecutado.
        verify(userRepository, never()).save(any(User.class));
    }
} // Fin de la clase


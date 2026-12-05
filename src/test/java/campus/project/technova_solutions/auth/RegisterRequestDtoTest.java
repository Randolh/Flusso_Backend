package campus.project.technova_solutions.auth;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de la regla de complejidad de la contraseña en el registro.
 * Se valida solo el DTO, así que no hace falta levantar Spring ni la base de datos.
 */
class RegisterRequestDtoTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    private Set<ConstraintViolation<RegisterRequestDto>> validarPassword(String password) {
        RegisterRequestDto dto = new RegisterRequestDto("Claire Redfield", "claire@technova.com", password);
        return validator.validateProperty(dto, "password");
    }

    @ParameterizedTest
    @ValueSource(strings = {"Password123!", "Segura#2026", "Ñandú_9xyz"})
    void aceptaContrasenasQueCumplenTodasLasReglas(String password) {
        assertTrue(validarPassword(password).isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "password123!", // sin mayúscula
            "PASSWORD123!", // sin minúscula
            "Password!!!",  // sin número
            "Password123",  // sin símbolo
            "Password 123"  // el espacio no cuenta como símbolo
    })
    void rechazaContrasenasQueNoCumplenLaComplejidad(String password) {
        assertFalse(validarPassword(password).isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"Pa1!", "Ab1!Ab1"})
    void rechazaContrasenasMasCortasDe8Caracteres(String password) {
        assertFalse(validarPassword(password).isEmpty());
    }
}

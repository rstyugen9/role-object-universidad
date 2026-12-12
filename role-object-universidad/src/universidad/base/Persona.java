package universidad.base;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Objeto base (Core): conserva la identidad y administra los roles activos.
 * No tiene subclases por rol: agregar o quitar un rol no cambia esta clase.
 */
public class Persona {

    private final String id;
    private final String nombre;
    private final Map<Class<? extends RolPersona>, RolPersona> roles = new LinkedHashMap<>();

    public Persona(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String obtenerId() {
        return id;
    }

    public String obtenerNombre() {
        return nombre;
    }

    /** Asigna un rol (o reemplaza uno del mismo tipo). El rol debe pertenecer a esta persona. */
    public void agregarRol(RolPersona rol) {
        if (rol.persona() != this) {
            throw new IllegalArgumentException("El rol " + rol.nombreRol() + " pertenece a otra persona");
        }
        roles.put(rol.getClass(), rol);
    }

    /** Quita un rol; devuelve false si la persona no lo tenía. */
    public <T extends RolPersona> boolean quitarRol(Class<T> tipo) {
        return roles.remove(tipo) != null;
    }

    public <T extends RolPersona> Optional<T> obtenerRol(Class<T> tipo) {
        return Optional.ofNullable(tipo.cast(roles.get(tipo)));
    }

    public <T extends RolPersona> boolean tieneRol(Class<T> tipo) {
        return roles.containsKey(tipo);
    }

    public List<String> listarRoles() {
        List<String> nombres = new ArrayList<>();
        for (RolPersona rol : roles.values()) {
            nombres.add(rol.nombreRol());
        }
        return nombres;
    }
}

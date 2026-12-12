package universidad.base;

/** Interfaz común de todos los roles: cada rol conoce su nombre y a la persona a la que pertenece. */
public interface RolPersona {
    String nombreRol();

    Persona persona();
}

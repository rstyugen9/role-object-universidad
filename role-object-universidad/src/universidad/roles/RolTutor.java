package universidad.roles;

import universidad.base.Persona;
import universidad.base.RolPersona;

import java.util.ArrayList;
import java.util.List;

/** Rol: la persona acompaña a estudiantes como tutor. */
public class RolTutor implements RolPersona {

    private final Persona persona;
    private final List<String> tutorados = new ArrayList<>();

    public RolTutor(Persona persona) {
        this.persona = persona;
    }

    @Override
    public String nombreRol() {
        return "Tutor";
    }

    @Override
    public Persona persona() {
        return persona;
    }

    public String asesorar(Persona tutorado) {
        if (!tutorado.tieneRol(RolEstudiante.class)) {
            return "Asesoría rechazada: " + tutorado.obtenerNombre() + " no tiene el rol de estudiante";
        }
        tutorados.add(tutorado.obtenerNombre());
        return "Tutor " + persona.obtenerNombre() + " asesoró a " + tutorado.obtenerNombre()
                + " (tutorados atendidos: " + tutorados.size() + ")";
    }
}

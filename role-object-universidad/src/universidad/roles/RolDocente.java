package universidad.roles;

import universidad.base.Persona;
import universidad.base.RolPersona;

import java.util.Optional;

/** Rol: la persona imparte cursos y califica a quienes tienen el rol de estudiante. */
public class RolDocente implements RolPersona {

    private final Persona persona;
    private final String departamento;

    public RolDocente(Persona persona, String departamento) {
        this.persona = persona;
        this.departamento = departamento;
    }

    @Override
    public String nombreRol() {
        return "Docente";
    }

    @Override
    public Persona persona() {
        return persona;
    }

    public String calificar(Persona alumno, String curso, double nota) {
        Optional<RolEstudiante> rolEstudiante = alumno.obtenerRol(RolEstudiante.class);
        if (rolEstudiante.isEmpty()) {
            return "Calificación rechazada: " + alumno.obtenerNombre() + " no tiene el rol de estudiante";
        }
        if (nota < 0 || nota > 10) {
            return "Calificación rechazada: la nota debe estar entre 0 y 10";
        }
        rolEstudiante.get().registrarCalificacion(curso, nota);
        return "Docente " + persona.obtenerNombre() + " (" + departamento + ") calificó a "
                + alumno.obtenerNombre() + " con " + nota + " en \"" + curso + "\"";
    }
}

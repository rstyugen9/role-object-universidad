package universidad.roles;

import universidad.base.Persona;
import universidad.base.RolPersona;

import java.util.ArrayList;
import java.util.List;

/** Rol: la persona cursa materias y recibe calificaciones. */
public class RolEstudiante implements RolPersona {

    private final Persona persona;
    private final String matricula;
    private final List<String> cursos = new ArrayList<>();
    private final List<String> calificaciones = new ArrayList<>();

    public RolEstudiante(Persona persona, String matricula) {
        this.persona = persona;
        this.matricula = matricula;
    }

    @Override
    public String nombreRol() {
        return "Estudiante";
    }

    @Override
    public Persona persona() {
        return persona;
    }

    public String inscribirEnCurso(String curso) {
        cursos.add(curso);
        return persona.obtenerNombre() + " (matrícula " + matricula + ") se inscribió en \"" + curso + "\"";
    }

    public void registrarCalificacion(String curso, double nota) {
        calificaciones.add(curso + ": " + nota);
    }

    public List<String> obtenerCalificaciones() {
        return calificaciones;
    }
}

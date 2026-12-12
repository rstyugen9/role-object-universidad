package universidad.cliente;

import universidad.base.Persona;
import universidad.roles.RolDocente;
import universidad.roles.RolEstudiante;
import universidad.roles.RolTutor;

/** Cliente: consulta el rol que necesita y maneja de forma explícita cuando la persona no lo tiene. */
public class ClienteUniversidad {

    public void mostrarRoles(Persona persona) {
        System.out.println(persona.obtenerNombre() + " -> roles activos: " + persona.listarRoles());
    }

    public void inscribir(Persona persona, String curso) {
        persona.obtenerRol(RolEstudiante.class).ifPresentOrElse(
                rol -> System.out.println("   " + rol.inscribirEnCurso(curso)),
                () -> System.out.println("   " + persona.obtenerNombre()
                        + " no tiene el rol de estudiante: no se puede inscribir."));
    }

    public void calificar(Persona docente, Persona alumno, String curso, double nota) {
        docente.obtenerRol(RolDocente.class).ifPresentOrElse(
                rol -> System.out.println("   " + rol.calificar(alumno, curso, nota)),
                () -> System.out.println("   " + docente.obtenerNombre()
                        + " no tiene el rol de docente: no puede calificar."));
    }

    public void asesorar(Persona tutor, Persona tutorado) {
        tutor.obtenerRol(RolTutor.class).ifPresentOrElse(
                rol -> System.out.println("   " + rol.asesorar(tutorado)),
                () -> System.out.println("   " + tutor.obtenerNombre()
                        + " no tiene el rol de tutor: no puede asesorar."));
    }
}

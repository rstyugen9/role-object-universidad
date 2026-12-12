package universidad;

import universidad.base.Persona;
import universidad.cliente.ClienteUniversidad;
import universidad.roles.RolDocente;
import universidad.roles.RolEstudiante;
import universidad.roles.RolTutor;

public class Principal {

    public static void main(String[] args) {
        ClienteUniversidad cliente = new ClienteUniversidad();

        Persona ana = new Persona("P-01", "Ana");
        ana.agregarRol(new RolEstudiante(ana, "A2026-01"));
        ana.agregarRol(new RolTutor(ana));

        Persona carlos = new Persona("P-02", "Carlos");
        carlos.agregarRol(new RolDocente(carlos, "Sistemas"));
        carlos.agregarRol(new RolEstudiante(carlos, "M2026-07")); // docente que además estudia una maestría

        Persona marta = new Persona("P-03", "Marta");
        marta.agregarRol(new RolDocente(marta, "Matemáticas"));

        Persona luis = new Persona("P-04", "Luis");
        luis.agregarRol(new RolEstudiante(luis, "A2026-02"));

        System.out.println("=== Escenario 1: una misma persona con varios roles ===");
        for (Persona p : new Persona[]{ana, carlos, marta, luis}) {
            cliente.mostrarRoles(p);
        }

        System.out.println("\n=== Escenario 2: cada rol ejecuta su propia operación ===");
        cliente.inscribir(ana, "Patrones de diseño");      // Ana como estudiante
        cliente.asesorar(ana, luis);                        // Ana como tutora
        cliente.calificar(carlos, luis, "Patrones de diseño", 9.0); // Carlos como docente
        cliente.inscribir(carlos, "Seminario de tesis");    // Carlos como estudiante

        System.out.println("\n=== Escenario 3: rol ausente (manejo explícito) ===");
        cliente.inscribir(marta, "Álgebra");                // Marta no es estudiante
        cliente.calificar(carlos, marta, "Álgebra", 8.0);   // el alumno no tiene rol de estudiante
        cliente.asesorar(luis, ana);                        // Luis aún no es tutor

        System.out.println("\n=== Escenario 4: agregar y quitar roles sin crear subclases ===");
        luis.agregarRol(new RolTutor(luis));
        cliente.mostrarRoles(luis);
        cliente.asesorar(luis, ana);
        ana.quitarRol(RolTutor.class);
        cliente.mostrarRoles(ana);
        cliente.asesorar(ana, luis);
    }
}

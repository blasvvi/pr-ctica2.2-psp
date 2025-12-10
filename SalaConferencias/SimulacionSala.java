// Clase Principal
public class SimulacionSala {

    public static void main(String[] args) {
        // Configuración
        int capacidadSala = 5;
        int numeroEmpleados = 30;
        
        System.out.println(" INICIO DE SALA DE CONFERENCIAS ");
        System.out.println("Capacidad: " + capacidadSala + " | Empleados: " + numeroEmpleados);


        SalaConferencias sala = new SalaConferencias(capacidadSala);
        
        // Crear y lanzar los hilos de empleados
        for (int i = 1; i <= numeroEmpleados; i++) {
            new Empleado(i, sala).start();
        }
    }
}
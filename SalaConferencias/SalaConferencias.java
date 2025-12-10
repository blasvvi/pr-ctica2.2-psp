import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Clase que representa la Sala de Conferencias (Recurso Compartido)
class SalaConferencias {
    private final Semaphore semaforo;
    private final int capacidadMaxima;

    public SalaConferencias(int capacidad) {
        this.capacidadMaxima = capacidad;
        // true = Fairness (FIFO), los empleados entran en orden de llegada
        this.semaforo = new Semaphore(capacidad, true);
    }

    public boolean intentarEntrar(int tiempoEsperaSegundos) {
        try {
            // Intenta adquirir un permiso durante 12 segundos
            return semaforo.tryAcquire(tiempoEsperaSegundos, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public void salir() {
        // Libera un permiso, notificando automáticamente a los que esperan
        semaforo.release();
    }

    public int getEspaciosDisponibles() {
        return semaforo.availablePermits();
    }
    
    public int getOcupacionActual() {
        return capacidadMaxima - semaforo.availablePermits();
    }
}

// Clase que representa al Empleado (Hilo)
class Empleado extends Thread {
    private final int id;
    private final SalaConferencias sala;
    private final int intentosMaximos = 3;

    public Empleado(int id, SalaConferencias sala) {
        this.id = id;
        this.sala = sala;
    }

    @Override
    public void run() {
        // Simular llegada escalonada (opcional, para que no lleguen todos en el milisegundo 0)
        try { Thread.sleep(ThreadLocalRandom.current().nextInt(100, 2000)); } catch (InterruptedException e) {}

        for (int i = 1; i <= intentosMaximos; i++) {
            System.out.printf("Empleado #%d: Llegando a la sala. Intento %d/%d.%n", id, i, intentosMaximos);

            // Intenta entrar, esperando máximo 12 segundos
            boolean entro = sala.intentarEntrar(12);

            if (entro) {
                // --- DENTRO DE LA SALA ---
                System.out.printf(">>> Empleado #%d: ¡ENTRÓ! (Ocupación: %d/5). Trabajando 10s...%n", 
                        id, sala.getOcupacionActual());
                
                try {
                    // Está en la reunión 10 segundos
                    Thread.sleep(10000);
                    
                    // Proceso de salida (1.5 segundos ocupando espacio mientras sale)
                    System.out.printf("--- Empleado #%d: Terminó, saliendo (tarda 1.5s)...%n", id);
                    Thread.sleep(1500); 
                    
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    // --- SALIDA ---
                    sala.salir(); // Notifica a los demás liberando el permiso
                    System.out.printf("<<< Empleado #%d: Ha salido completamente. (Espacios libres: %d).%n", 
                            id, sala.getEspaciosDisponibles());
                }
                
                // Si entró y salió, terminamos el bucle (no hace más intentos)
                return; 
                
            } else {
                // --- SALA LLENA (TIMEOUT) ---
                System.out.printf("Empleado: Tiempo de espera agotado. Sala llena.%n", id);
                if (i < intentosMaximos) {
                    System.out.printf(" Empleado: Se retira momentáneamente para reintentar.%n", id);
                } else {
                    System.out.printf("Empleado: Se rinde tras 3 intentos fallidos. Se va a trabajar a su escritorio,", id);
                }
            }
        }
    }
}


public class Buffer {
    private int capacity = 10; // Capacidad máxima del búfer 
    private int count = 0;     // Elementos actuales en el búfer 
    
    // Método para producir un elemento 
    public synchronized void producir() throws InterruptedException {
        while (count == capacity) { // El productor verifica si el búfer está lleno 
            System.out.println("El búfer está lleno, esperando...");
            wait(); // Espera hasta que haya espacio en el búfer 
        }
        
        count++; // Si hay espacio, incrementa count [cite: 6]
        System.out.println("Producido 1 elemento. Elementos en el búfer: " + count);
        // Despierta a todos los hilos que están esperando (consumidores/productores) 
        notifyAll(); 
    }
    
    // Método para consumir un elemento 
    public synchronized void consumir() throws InterruptedException {
        while (count == 0) { // El consumidor verifica si el búfer está vacío 
            System.out.println("El búfer está vacío, esperando...");
            wait(); // Espera hasta que haya elementos para consumir 
        }
        
        count--; // Si hay elementos, decrementa count [cite: 9]
        System.out.println("Consumido 1 elemento. Elementos en el búfer: " + count);
        // Despierta a todos los hilos que están esperando (productores/consumidores) 
        notifyAll(); 
    }
}
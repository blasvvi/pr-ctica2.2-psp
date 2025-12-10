public class ProductorConsumidor {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();

        // Hilo Productor: Llama 20 veces a producir, esperando un segundo 
        Thread productor = new Thread(() -> { 
            try {
                for (int i = 0; i < 20; i++) {
                    buffer.producir();
                    Thread.sleep(500); // Simula el tiempo de producción
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Hilo Consumidor: Llama 20 veces a consumir, esperando un segundo 
        Thread consumidor = new Thread(() -> {
            try {
                for (int i = 0; i < 20; i++) {
                    buffer.consumir();
                    Thread.sleep(1000); // Simula el tiempo de consumo
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        productor.start();
        consumidor.start();
    }
}
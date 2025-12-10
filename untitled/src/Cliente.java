import java.util.Random;

class Cliente extends Thread {
    private CuentaBancaria cuenta;
    private String nombre;
    private Random rand = new Random();

    public Cliente(CuentaBancaria cuenta, String nombre) {
        this.cuenta = cuenta;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) { // Realizar 3 operaciones

            cuenta.entrar(nombre); // Solicitar acceso

            try {
                int cantidad = rand.nextInt(991) + 10; // Entre 10 y 1000€
                boolean ingresar = rand.nextBoolean(); // Decidir tipo de operación

                if (ingresar) {
                    System.out.println(nombre + " va a ingresar " + cantidad + "€...");
                    cuenta.ingresar(nombre, cantidad);
                } else {
                    System.out.println(nombre + " va a retirar " + cantidad + "€...");
                    cuenta.sacar(nombre, cantidad);
                }

                cuenta.consultarSaldo(nombre);

                // Simular tiempo de operación (1 a 3 segundos)
                Thread.sleep((rand.nextInt(3) + 1) * 1000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                // Siempre liberar la plaza al terminar
                cuenta.salir(nombre);
            }
        }
        System.out.println(">>> " + nombre + " finalizó sus operaciones.");
    }
}
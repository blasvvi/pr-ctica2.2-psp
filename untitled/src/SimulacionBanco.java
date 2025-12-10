public class SimulacionBanco {
    public static void main(String[] args) {
        // Recurso compartido con saldo inicial
        CuentaBancaria cuenta = new CuentaBancaria(5000);

        // Crear los 5 hilos (clientes)
        Cliente c1 = new Cliente(cuenta, "Cliente-1");
        Cliente c2 = new Cliente(cuenta, "Cliente-2");
        Cliente c3 = new Cliente(cuenta, "Cliente-3");
        Cliente c4 = new Cliente(cuenta, "Cliente-4");
        Cliente c5 = new Cliente(cuenta, "Cliente-5");

        // Iniciar ejecución
        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();
    }
}
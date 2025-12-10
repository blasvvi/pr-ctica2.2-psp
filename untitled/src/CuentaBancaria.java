class CuentaBancaria {
    private int saldo;
    private int clientesAccediendo = 0; // Contador de clientes actuales

    public CuentaBancaria(int saldoInicial) {
        this.saldo = saldoInicial;
    }

    // Gestiona la entrada: Máximo 2 clientes
    public synchronized void entrar(String cliente) {
        try {
            while (clientesAccediendo >= 2) {
                wait(); // Si está lleno, esperar
            }
            clientesAccediendo++;
            System.out.println(cliente + " ha entrado. Clientes dentro: " + clientesAccediendo);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Gestiona la salida y avisa a los que esperan
    public synchronized void salir(String cliente) {
        clientesAccediendo--;
        System.out.println(cliente + " ha salido. Clientes dentro: " + clientesAccediendo);
        notifyAll(); // Notificar hueco libre
    }

    public synchronized void ingresar(String cliente, int cantidad) {
        saldo += cantidad;
        System.out.println(cliente + " ingresó " + cantidad + "€. Saldo: " + saldo + "€");
    }

    public synchronized void sacar(String cliente, int cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println(cliente + " retiró " + cantidad + "€. Saldo: " + saldo + "€");
        } else {
            System.out.println(cliente + " intentó retirar " + cantidad + "€ (Saldo insuficiente: " + saldo + "€)");
        }
    }

    public synchronized int consultarSaldo(String cliente) {
        System.out.println(cliente + " consulta saldo: " + saldo + "€");
        return saldo;
    }
}
import java.util.List;
import java.util.Queue;

public class ModuloRegistro {
    private int contadorId = 1;

    public void registrarOperacion(String tipo, double monto, Queue<OperacionesBancarias> colaPendientes, List<OperacionesBancarias> historial) {
        if (monto <= 0) {
            System.out.println("Error: El monto debe ser mayor a $0.");
            return;
        }
        OperacionesBancarias nueva = new OperacionesBancarias(contadorId++, tipo, monto);
        colaPendientes.offer(nueva); // Se pone en la cola (tipo FIFO)
        historial.add(nueva);        // Y aqui se guarda en el historial general
        System.out.println("Operación registrada como pendiente -> " + nueva);
    }

    public void consultarPendientes(Queue<OperacionesBancarias> colaPendientes) {
        System.out.println("\n--- OPERACIONES PENDIENTES ---");
        if (colaPendientes.isEmpty()) {
            System.out.println("No hay operaciones pendientes.");
            return;
        }
        for (OperacionesBancarias op : colaPendientes) {
            System.out.println(op);
        }
    }

    public void consultarSaldo(double saldo) {
        System.out.printf("\nSaldo disponible actual: $%.2f\n", saldo);
    }
}
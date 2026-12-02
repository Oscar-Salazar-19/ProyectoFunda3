import java.util.Deque;
import java.util.List;
import java.util.Queue;
public class ModuloProcesamiento {
    public double procesarSiguiente(double saldo, Queue<OperacionesBancarias> colaPendientes, Deque<OperacionesBancarias> pilaProcesadas) {
        if (colaPendientes.isEmpty()) {
            System.out.println("No hay operaciones pendientes");
            return saldo;
        }
        OperacionesBancarias actual = colaPendientes.poll();
        if (actual.getTipo().equals("Deposito")) {
            saldo += actual.getMonto();
            actual.setEstado("Procesada");
            pilaProcesadas.push(actual);
        } else if (saldo >= actual.getMonto()) {
            saldo -= actual.getMonto();
            actual.setEstado("Procesada");
            pilaProcesadas.push(actual);
        } else {
            actual.setEstado("Rechazada");
        }
        System.out.printf("ID %d %s. Saldo: $%.2f%n", actual.getId(), actual.getEstado(), saldo);
        return saldo;
    }
    public double deshacerUltima(double saldo, Deque<OperacionesBancarias> pilaProcesadas) {
        if (pilaProcesadas.isEmpty()) {
            System.out.println("No hay operaciones para deshacer.");
            return saldo;
        }
        OperacionesBancarias ultima = pilaProcesadas.pop();
        if (ultima.getTipo().equals("Deposito")) {
            saldo -= ultima.getMonto();
        } else {
            saldo += ultima.getMonto();
        }
        ultima.setEstado("Deshecha");
        System.out.printf("ID %d %s. Saldo: $%.2f%n", ultima.getId(), ultima.getEstado(), saldo);
        return saldo;
    }
    public void mostrarHistorial(List<OperacionesBancarias> historial) {
        System.out.println("\nHistorial");
        if (historial.isEmpty()) {
            System.out.println("Historial vacio.");
            return;
        }
        for (OperacionesBancarias op : historial) {
            System.out.println(op);
        }
    }
}



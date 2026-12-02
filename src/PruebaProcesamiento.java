import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class PruebaProcesamiento {
    public static void main(String[] args) {
        double saldo = 1000.0;
        Queue<OperacionesBancarias> cola = new LinkedList<>();
        Deque<OperacionesBancarias> pila = new LinkedList<>();
        List<OperacionesBancarias> historial = new ArrayList<>();
        ModuloProcesamiento proc = new ModuloProcesamiento();

        String[] tipos = {"Deposito", "Retiro", "Retiro", "Deposito"};
        double[] montos = {300, 200, 1500, 100};
        for (int i = 0; i < 4; i++) {
            OperacionesBancarias op = new OperacionesBancarias(i + 1, tipos[i], montos[i]);
            cola.offer(op);
            historial.add(op);
        }

        for (int i = 0; i < 4; i++) {
            saldo = proc.procesarSiguiente(saldo, cola, pila);
        }
        saldo = proc.deshacerUltima(saldo, pila);
        proc.mostrarHistorial(historial);
        System.out.printf("Saldo final: $%.2f%n", saldo);
    }
}

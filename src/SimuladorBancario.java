import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class SimuladorBancario {
    public static void main(String[] args) {
        double saldo = 1000.0;
        Queue<OperacionesBancarias> colaPendientes = new ArrayDeque<>();
        Deque<OperacionesBancarias> pilaProcesadas = new ArrayDeque<>();
        List<OperacionesBancarias> historial = new ArrayList<>();

        ModuloRegistro reg = new ModuloRegistro();
        ModuloProcesamiento proc = new ModuloProcesamiento();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n---- BANCO ----");
            System.out.println("1. Registrar Deposito");
            System.out.println("2. Registrar Retiro");
            System.out.println("3. Procesar siguiente operacion pendiente");
            System.out.println("4. Consultar operaciones pendientes");
            System.out.println("5. Mostrar historial completo");
            System.out.println("6. Consultar saldo disponible");
            System.out.println("7. Deshacer ultima operacion procesada");
            System.out.println("8. Ejecutar Caso de Prueba automático");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Monto a depositar: $");
                    reg.registrarOperacion("Deposito", sc.nextDouble(), colaPendientes, historial);
                    break;
                case 2:
                    System.out.print("Monto a retirar: $");
                    reg.registrarOperacion("Retiro", sc.nextDouble(), colaPendientes, historial);
                    break;
                case 3:
                    saldo = proc.procesarSiguiente(saldo, colaPendientes, pilaProcesadas);
                    break;
                case 4:
                    reg.consultarPendientes(colaPendientes);
                    break;
                case 5:
                    proc.mostrarHistorial(historial);
                    break;
                case 6:
                    reg.consultarSaldo(saldo);
                    break;
                case 7:
                    saldo = proc.deshacerUltima(saldo, pilaProcesadas);
                    break;
                case 8:
                    System.out.println("\n--- CASO DE PRUEBA ---");
                    reg.registrarOperacion("Deposito", 300, colaPendientes, historial);
                    reg.registrarOperacion("Retiro", 200, colaPendientes, historial);
                    reg.registrarOperacion("Retiro", 1500, colaPendientes, historial);
                    reg.registrarOperacion("Deposito", 100, colaPendientes, historial);
                    for (int i = 0; i < 4; i++) {
                        saldo = proc.procesarSiguiente(saldo, colaPendientes, pilaProcesadas);
                    }
                    System.out.println("Y al final se deshace la ultima operacion procesada");
                    saldo = proc.deshacerUltima(saldo, pilaProcesadas);
                    proc.mostrarHistorial(historial);
                    reg.consultarSaldo(saldo);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}
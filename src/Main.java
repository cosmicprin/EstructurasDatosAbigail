import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MinHeap heap = new MinHeap();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nMenú MinHeap");
            System.out.println("1. Insertar");
            System.out.println("2. Peek mínimo");
            System.out.println("3. Eliminar mínimo");
            System.out.println("4. Heapify desde arreglo");
            System.out.println("5. Mostrar montículo");
            System.out.println("6. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Digita un número: ");
                    int val = sc.nextInt();
                    heap.insert(val);
                    break;

                case 2:
                    System.out.println("Mínimo = " + heap.peek());
                    break;

                case 3:
                    System.out.println("Eliminado = " + heap.eliminarMin());
                    break;

                case 4:
                    ArrayList<Integer> arr = new ArrayList<>();
                    System.out.println("¿Cuántos elementos?");
                    int n = sc.nextInt();
                    System.out.println("Digita los elementos:");
                    for (int i = 0; i < n; i++) arr.add(sc.nextInt());
                    heap.heapify(arr);
                    break;

                case 5:
                    heap.mostrarHeap();
                    break;
            }
        } while (opcion != 6);

        System.out.println("Gracias por usar el programa <3");
    }
}
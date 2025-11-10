import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Ingrese el orden del Árbol B+: ");
        int orden = Integer.parseInt(br.readLine());

        ArbolBMas arbol = new ArbolBMas(orden);
        int opcion = 0;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Insertar par (llave, dato)");
            System.out.println("2. Buscar llave");
            System.out.println("3. Eliminar llave");
            System.out.println("4. Recorrer n elementos a partir de una llave");
            System.out.println("5. Mostrar estructura del árbol");
            System.out.println("6. Salir");
            System.out.print("Opción: ");

            String entrada = br.readLine();
            if (entrada.isEmpty()) {
                System.out.println("Debe ingresar una opción.");
                continue;
            }

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la llave: ");
                    int llaveInsertar = Integer.parseInt(br.readLine());
                    System.out.print("Ingrese el dato: ");
                    String dato = br.readLine();
                    arbol.insertar(llaveInsertar, dato);
                    System.out.println("Par (" + llaveInsertar + ", " + dato + ") insertado correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese la llave a buscar: ");
                    int llaveBuscar = Integer.parseInt(br.readLine());
                    boolean encontrado = arbol.buscar(llaveBuscar);
                    System.out.println(encontrado ? "La llave existe en el árbol." : "La llave no se encuentra en el árbol.");
                    break;

                case 3:
                    System.out.print("Ingrese la llave a eliminar: ");
                    int llaveEliminar = Integer.parseInt(br.readLine());
                    arbol.eliminar(llaveEliminar);
                    System.out.println("Deleted.");
                    break;

                case 4:
                    System.out.print("Ingrese la llave inicial: ");
                    int llaveInicio = Integer.parseInt(br.readLine());
                    System.out.print("Ingrese la cantidad de elementos a recorrer: ");
                    int n = Integer.parseInt(br.readLine());
                    arbol.recorrer(llaveInicio, n);
                    break;

                case 5:
                    System.out.println("Estructura actual del árbol:");
                    arbol.imprimirArbol();
                    break;

                case 6:
                    System.out.println("Gracias por usar el programita.");
                    break;

                default:
                    System.out.println("Ingrese una opción válida (1–6).");
                    break;
            }

        } while (opcion != 6);
    }
}
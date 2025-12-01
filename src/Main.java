import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[]args){
        AVL arbol = new AVL();
        int opcion = -1;

        while (opcion != 5){
            imprimirMenu();
            System.out.println("Escoja una de las opcioens: ");
            opcion = sc.nextInt();

            switch (opcion){
                case 1:
                    System.out.println("Introduzca la llave que desea insertar: ");
                    int valorInsertar = sc.nextInt();
                    if (arbol.Existe(valorInsertar)){
                        System.out.println("La llave " + valorInsertar + " ya está en el AVL");
                        break;
                    }
                    arbol.insertar(valorInsertar);
                    System.out.println("Llave ingresada");
                    break;

                    case 2:
                        System.out.println("Introduzca la llave que desea buscar: ");
                        int valorBuscar = sc.nextInt();

                        if (arbol.Existe(valorBuscar))
                            System.out.println("La llave " + valorBuscar + " si está en el AVL");
                        else
                            System.out.println("La llave " + valorBuscar + " no existe en el AVL");
                        break;

                        case 3:
                            System.out.println("Introduzca la llave que desea eliminar: ");
                            int valorEliminar = sc.nextInt();
                            if (arbol.Existe(valorEliminar)){
                                arbol.eliminar(valorEliminar);
                                System.out.println("La llave " + valorEliminar + " ha sido eliminado");
                            }
                            else
                                System.out.println("La llave "  + valorEliminar + " no existe en el AVL");
                            break;

                            case 4:
                                System.out.println("AVL In Order: ");
                                arbol.imprimirEnOrden();
                                System.out.println();
                                break;

                                case 5:
                                    System.out.println("Gracias por usar el programa ⭐");
                                    break;

                                    default:
                                        System.out.println("Revise las opciones del menú...");
                                        break;
            }
        }
    }

    public static void imprimirMenu(){
        System.out.println("Menu de opciones: ");
        System.out.println("1. Insertar llave (nodo)");
        System.out.println("2. Buscar llave (nodo)");
        System.out.println("3. Eliminar llave (nodo)");
        System.out.println("4. Mostrar AVL en orden");
        System.out.println("5. Salir del programa");
    }
}
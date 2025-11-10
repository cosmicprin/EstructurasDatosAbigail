import java.util.ArrayList;
import java.util.List;

public class ArbolBMas {

    /*Atributos*/
    private int orden; /*numero máximo de llaves por nodo*/
    private NodoArbolBMas raiz; /*empieza vacío*/

    /*Métodos*/
    /*Constructor*/
    public ArbolBMas(int orden) { /*si yo creo un árbol*/
        this.orden = orden; /*y le pongo un orden*/
        this.raiz = new NodoArbolBMas(orden,true); /*la raíz empieza como hoja*/
    }

    /*Inserción de una llave y dato en el árbol B+*/ /*Interfaz Pública*/
    public void insertar(int llave, String dato) {

        if(raiz.getLlaves().size() == orden - 1) { /*si la raíz está llena (tiene orden -1)*/
            NodoArbolBMas nuevaRaiz = new NodoArbolBMas(orden, false); /*hay que crear una nueva raíz que no es hoja*/
            nuevaRaiz.getHijos().add(raiz); /*la raíz anterior pasa a ser hijo de la nueva raíz*/
            dividirHijo(nuevaRaiz, 0); /*dividir al hijo en la posición 0 de esa raíz nueva*/
            raiz = nuevaRaiz; /*actualizo el atributo raíz con la nueva raíz*/
        }
        insertarNoLleno(raiz, llave, dato); /*llama al metodo para insertar la llave y el dato en el arbol no lleno*/
    }

    /*Inserción privada de una llave en un nodo que no está lleno*/ /*Metodo insertarNoLleno()*/
    /*Si el nodo no es una hoja, la inserción de una nueva llave puede implicar la división de uno de sus hijos*/
    private void insertarNoLleno(NodoArbolBMas nodo, int llave, String dato) { /*nserta una llave y un dato en un nodo que no está lleno*/

                int i = nodo.getLlaves().size() - 1; /*índice para recorrer las llaves*/

                if (nodo.esHoja()) { /*si el nodo es hoja*/
                    i = 0; /*se empieza desde la primera posición*/
                    while (i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) { /*mientras i sea menor que el tamaño de la lista de llaves y la llave que quiero insertar sea mayor que la llave en posición i*/
                        i++; /*avanzo en i para encontrar el espacio para insertar la llave */
                    }

                    nodo.getLlaves().add(i, llave); /*inserta la nueva llave en la posición i*/
                    nodo.getDatos().add(i, dato); /*inserta el nuevo dato en la posición i*/

                    if (nodo.getLlaves().size() > orden - 1) { /*si el tamaño de las llaves está lleno (si la hoja está llena)*/
                        nodo.dividirHoja(); /*se divide la hoja*/
                    }
                } else { /*si al contrario, no es hoja*/
                    i = 0; /*empezar desde la primera posición igual que con la hoja*/
                    while(i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) { /*mientras i sea menor que el tamaño de la lista de llaves y la llave que quiero insertar sea mayor que la llave en posición i*/
                        i++; /*avanzo posición*/
                }

            NodoArbolBMas hijo = nodo.getHijos().get(i); /*tomar al hijo correcto*/

            if(hijo.getLlaves().size() == orden - 1) { /*si el hijo está lleno*/
                dividirHijo(nodo, i); /*dividirlo antes de bajar*/
                if(i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) { /*si i es menor que el tamaño de llaves y la llave a insertar es mayor que la llave en posición i*/
                    i++; /*bajar al siguiente hijo*/
                }
            }
            insertarNoLleno(nodo.getHijos().get(i), llave, dato); /*llamo al metodo en el hijo i donde tenemos que insertar la llave y el dato*/
        }
    }

    /*Dividir un nodo que está lleno*/
    private void dividirHijo(NodoArbolBMas padre, int indice) { /*dividir el hijo índice del padre*/
        NodoArbolBMas nodoLleno = padre.getHijos().get(indice); /*se obtiene el hijo del padre en la posición índice, que es el nodo lleno que se va a dividir*/
        NodoArbolBMas nuevoNodo = new NodoArbolBMas(orden, nodoLleno.esHoja()); /*creo un nuevo nodo con el mismo orden y con esHoja igual a nodoLleno*/

        int mitad = orden / 2; /*...*/

        if (nodoLleno.esHoja()) { /*si el nodo lleno es hoja*/
            /*hojas: mover mitad derecha de llaves y datos a nuevoNodo*/
            nuevoNodo.getLlaves().addAll(nodoLleno.getLlaves().subList(mitad, nodoLleno.getLlaves().size())); /*copio todas las llaves desde mitad hasta el final del nodo lleno al nuevo nodo*/
            nuevoNodo.getDatos().addAll(nodoLleno.getDatos().subList(mitad, nodoLleno.getDatos().size())); /*copio todos los datos desde mitad hasta el final del nodo lleno al nuevo nodo*/

            /*quitar esas entradas de la hoja original*/
            nodoLleno.getLlaves().subList(mitad, nodoLleno.getLlaves().size()).clear();
            nodoLleno.getDatos().subList(mitad, nodoLleno.getDatos().size()).clear();

            /*actualizar enlaces entre hojas*/
            nuevoNodo.setHojaSiguiente(nodoLleno.getHojaSiguiente()); /*nuevoNodo apunta a la hoja que seguía después de nodoLleno*/
            nodoLleno.setHojaSiguiente(nuevoNodo); /*nodo lleno apunta ahora al nuevo nodo*/

            /*El padre recibe como separador la primera llave del nuevo nodo*/
            int llaveSeparadora = nuevoNodo.getLlaves().get(0); /*tomo la primera llave del nuevo nodo como separadora para el padre*/
            padre.getLlaves().add(indice, llaveSeparadora); /*inserto esa llave en la posición indice del padre*/
            padre.getHijos().add(indice + 1, nuevoNodo); /*inserto nuevo nodo como hijo del padre, justo después del nodo original*/
        }
        else { /*si el nodo lleno no es hoja (es nodo interno)*/
            /*En nodos internos, la llave media sube y se elimina del hijo*/
            int llaveMedia = nodoLleno.getLlaves().get(mitad); /*tomo la llave media del nodo interno, que subirá al padre como separadora*/
            /*al nuevo nodo le paso las llaves y los hijos de la mitad derecha del nodo lleno*/
            nuevoNodo.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(mitad + 1, nodoLleno.getLlaves().size())));
            nuevoNodo.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(mitad + 1, nodoLleno.getHijos().size())));

            /*al nuevo nodo le paso las llaves y los hijos de la mitad derecha del nodo lleno*/
            nodoLleno.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(0, mitad)));
            nodoLleno.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(0, mitad + 1)));

            padre.getLlaves().add(indice, llaveMedia); /*inserto la llave media en el padre como separadora*/
            padre.getHijos().add(indice + 1, nuevoNodo); /*inserto la llave media en el padre como separadora*/
        }
    }

    /*Impresión del árbol como parte de la interfaz pública del árbol*/
    public void imprimirArbol() {
        imprimirNodo(raiz, "", true); /*imprime el árbol completo comenzando desde la raíz.*/
        /*"" no hay indentación al inicio*/ /*true indica que es el último nodo en este nivel*/
    }

    /*Impresión recursiva privada de los nodos a partir de uno inicial*/
    private void imprimirNodo(NodoArbolBMas nodo, String indentacion, boolean esUltimo) {
        System.out.println(indentacion + "+- " + (nodo.esHoja() ? "Hoja" : "Interno") + " Nodo: " + nodo.getLlaves()); /*imprimo la etiqueta del nodo actual, indicando si es hoja o interno, junto con sus llaves*/
        indentacion += esUltimo ? "   " : "|  "; /*si es el último hijo, agrego espacios " "*/ /*si no es el último, agrego línea vertical "| " para mostrar que hay más nodos al lado*/
        for(int i = 0; i < nodo.getHijos().size(); i++) { /*para cada hijo i del nodo, mientras i sea menor que el tamaño de la lista de hijos*/
            imprimirNodo(nodo.getHijos().get(i), indentacion, i == (nodo.getHijos().size() - 1)); /*se llama al metodo imprimirNodo para el hijo en la posición i*/ /*si i es igual a n-1 (último hijo), paso true como esUltimo, sino paso false*/
        }
    }

    /*Búsqueda de una llave (retorna true si existe)*/
    public boolean buscar(int llave) {
        return buscarNodo(raiz, llave);
    } /*inicio la búsqueda desde la raíz del árbol*/

    private boolean buscarNodo(NodoArbolBMas nodo, int llave) { /*metodo para buscar una llave dentro de un nodo dado*/

        int i = 0; /*inicio indice i en 0*/
        while(i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) { /*mientras i sea menor al tamaño de la lista de llaves y la llave buscada sea mayor que la llave en posición i*/
            i++; /*avanzo una posición hacia la derecha (i = i + 1)*/
        }
        if(i < nodo.getLlaves().size() && llave == nodo.getLlaves().get(i)) { /*si i es menor que el tamaño de las llaves y la llave en posición i es igual a la llave buscada*/
            return true; /*la llave fue encontrada: retornar verdadero*/
        }
        if(nodo.esHoja()) { /*si el nodo actual es hoja (no tiene hijos)*/
            return false; /*no se encontró la llave: retornar falso*/
        } else { /*en cambio, si no es hoja (tiene hijos)*/
            return buscarNodo(nodo.getHijos().get(i), llave); /*llamo al metodo buscarNodo() en el hijo en posición i (donde debería estar la llave si existiera)*/
        }
    }

    /*eliminar una llave del árbol B+*/
    public void eliminar(int llave) {
        eliminarNodo(raiz, llave);

        /*si después de eliminar, la raíz queda vacía y tiene hijos, ajustarla*/
        if (!raiz.esHoja() && raiz.getLlaves().isEmpty()) {
            raiz = raiz.getHijos().get(0);
        }
    }

    private void eliminarNodo(NodoArbolBMas nodo, int llave) {
        int i = 0;
        while (i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) {
            i++;
        }

        if (nodo.esHoja()) {
            /*si la llave existe en la hoja, se elimina junto con su dato*/
            if (i < nodo.getLlaves().size() && nodo.getLlaves().get(i) == llave) {
                nodo.getLlaves().remove(i);
                nodo.getDatos().remove(i);
            }
        } else {
            /*si no es hoja, buscar en el hijo correspondiente*/
            eliminarNodo(nodo.getHijos().get(i), llave);
        }
    }

    /*recorrer n elementos a partir de una llave dada*/
    public void recorrer(int llave, int n) {
        NodoArbolBMas actual = raiz;

        /*buscar la hoja donde estaría la llave*/
        while (!actual.esHoja()) {
            int i = 0;
            while (i < actual.getLlaves().size() && llave > actual.getLlaves().get(i)) {
                i++;
            }
            actual = actual.getHijos().get(i);
        }

        /*recorrer e imprimir n elementos a partir de esa hoja*/
        int i = 0;
        while (i < actual.getLlaves().size() && actual.getLlaves().get(i) < llave) {
            i++;
        }

        int contador = 0;
        while (actual != null && contador < n) {
            while (i < actual.getLlaves().size() && contador < n) {
                System.out.println("Llave: " + actual.getLlaves().get(i) + " | Dato: " + actual.getDatos().get(i));
                i++;
                contador++;
            }
            actual = actual.getHojaSiguiente();
            i = 0;
        }

        if (contador == 0) {
            System.out.println("No se encontraron elementos a partir de la llave " + llave);
        }
    }
}
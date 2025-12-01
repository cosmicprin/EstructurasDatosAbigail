public class nodoArvol { /*le pongo Arbol con V porque es AVL*/
    public int llave;
    public nodoArvol izquierdo, derecho;
    public int altura;

    public nodo(int llaveObjeto) {
        llave = llaveObjeto;
        izquierdo = null;
        derecho = null;
        altura = 1;
    }

    public static int alturaDe(nodoArvol nodo){
        return (nodo == null) ? 0  : nodo.altura;
    }

    public static int obtenerBalance(nodoArvol nodo){
        if (nodo == null) return 0;
        return alturaDe(nodo.izquierdo) - alturaDe(nodo.derecho);
    }

    public static void actualizarAltura(nodoArvol nodo){
        if (nodo != null){
            nodo.altura = 1 + Math.max(alturaDe(nodo.izquierdo), alturaDe(nodo.derecho));
        }
    }

    /*Rotaciones*/
    public nodoArvol rotarDerecha(nodoArvol x){}
}

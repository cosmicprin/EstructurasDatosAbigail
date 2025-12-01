public class nodoAVL {
    public int llave;
    public nodoAVL izquierdo;
    public nodoAVL derecho;
    public int altura;

    public nodoAVL(int llaveObjeto) {
        llave = llaveObjeto;
        izquierdo = null;
        derecho = null;
        altura = 1;
    }

    public static int alturaDe(nodoAVL nodo){
        return (nodo == null) ? 0  : nodo.altura;
    }

    public static int obtenerBalance(nodoAVL nodo){
        if (nodo == null) return 0;
        return alturaDe(nodo.izquierdo) - alturaDe(nodo.derecho);
    }

    public static void actualizarAltura(nodoAVL nodo){
        if (nodo != null){
            nodo.altura = 1 + Math.max(alturaDe(nodo.izquierdo), alturaDe(nodo.derecho));
        }
    }

    /*Rotaciones*/
    public nodoAVL rotarDerecha(nodoAVL y){
        if (y == null) return null;
        nodoAVL x = y.izquierdo;
        nodoAVL Temp = (x != null) ? x.derecho : null;

        if (x != null){
            x.derecho = y;
        }
        y.izquierdo = Temp;

        actualizarAltura(y);
        if (x != null) actualizarAltura(x);

        return x;
    }

    public nodoAVL rotarIzquierda(nodoAVL x){
        if (x == null) return null;
        nodoAVL y = x.derecho;
        nodoAVL Temp = (y != null) ? y.izquierdo : null;

        if (y != null){
            y.izquierdo = x;
        }
        x.derecho = Temp;

        actualizarAltura(x);
        if (y != null) actualizarAltura(y);

        return y;
    }

    public nodoAVL rotarIzquierdaDerecha(nodoAVL nodo){
        if (nodo == null) return null;
        if (nodo.izquierdo != null) {
            nodo.izquierdo = nodo.izquierdo.rotarIzquierda(nodo.izquierdo);
        }
        return rotarDerecha(nodo);
    }

    public nodoAVL rotarDerechaIzquierda(nodoAVL nodo){
        if (nodo == null) return null;
        if (nodo.derecho != null) {
            nodo.derecho = nodo.derecho.rotarDerecha(nodo.derecho);
        }
        return rotarIzquierda(nodo);
    }
}

public class AVL {
    private nodoAVL root;

    public AVL() {
        root = null;
    }

    public nodoAVL buscar(int llave){
        return buscarAux(root, llave);
    }

    public boolean Existe(int llave){
        if (buscarAux(root, llave) == null){
            return false;
        }
        return true;
    }

    private nodoAVL buscarAux(nodoAVL nodo, int llave){
        if (nodo == null) return null;
        if (llave == nodo.llave) return nodo;
        if (llave < nodo.llave) return buscarAux(nodo.izquierdo, llave);
        else return buscarAux(nodo.derecho, llave);
    }

    public void insertar(int llave){
        root = insertarAux(root, llave);
    }

    private nodoAVL insertarAux(nodoAVL nodo, int llave){
        if (nodo == null){
            return new nodoAVL(llave);
        }
        if (llave < nodo.llave){
            nodo.izquierdo = insertarAux(nodo.izquierdo, llave);
        } else if (llave > nodo.llave){
            nodo.derecho = insertarAux(nodo.derecho, llave);
        } else {
            return nodo;
        }

        nodoAVL.actualizarAltura(nodo);

        int balance = nodoAVL.obtenerBalance(nodo);

        if (balance > 1 && llave < nodo.izquierdo.llave){
            return nodo.rotarDerecha(nodo);
        }

        if (balance < -1 && llave > nodo.derecho.llave){
            return nodo.rotarIzquierda(nodo);
        }
        return nodo;
    }

    public void eliminar(int llave){
        root = eliminarAux(root, llave);
    }

    private nodoAVL eliminarAux(nodoAVL nodo, int llave){
        if (nodo == null) return null;

        if (llave < nodo.llave){
            nodo.izquierdo = eliminarAux(nodo.izquierdo, llave);
        } else if (llave > nodo.llave){
            nodo.derecho = eliminarAux(nodo.derecho, llave);
        } else {

            if (nodo.izquierdo == null || nodo.derecho == null){
                nodoAVL temp = (nodo.izquierdo != null) ? nodo.izquierdo : nodo.derecho;

                if (temp == null){
                    nodo = null;
                } else {
                    nodo = temp;
                }
            } else {

                nodoAVL sucesor = minValueNode(nodo.derecho);
                nodo.llave = sucesor.llave;

                nodo.derecho = eliminarAux(nodo.derecho, sucesor.llave);
            }
        }

        if (nodo == null) return null;

        nodoAVL.actualizarAltura(nodo);

        int balance = nodoAVL.obtenerBalance(nodo);

        if (balance > 1 && nodoAVL.obtenerBalance(nodo.izquierdo) <= 0){
            return nodo.rotarDerecha(nodo);
        }

        if (balance < -1 && nodoAVL.obtenerBalance(nodo.derecho) > 0){
            return nodo.rotarDerechaIzquierda(nodo);
        }

        return nodo;
    }

    private nodoAVL minValueNode(nodoAVL nodo){
        nodoAVL actual = nodo;
        while (actual != null && actual.izquierdo != null){
            actual = actual.izquierdo;
        }
        return actual;
    }

    public void imprimirEnOrden(){
        inOrdenAux(root);
        System.out.println();
    }

    private void inOrdenAux(nodoAVL nodo){
        if (nodo != null){
            inOrdenAux(nodo.izquierdo);
            System.out.print("(" + nodo.llave + ",h=" + nodo.altura + ") ");
            inOrdenAux(nodo.derecho);
        }
    }

    public void preOrdenConAlturasAux(nodoAVL nodo){
        if (nodo != null){
            System.out.println("(" + nodo.llave + ",h= " + nodo.altura + ") ");
            preOrdenConAlturasAux(nodo.izquierdo);
            preOrdenConAlturasAux(nodo.derecho);
        }
    }
}

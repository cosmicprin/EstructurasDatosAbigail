import java.util.ArrayList;
import java.util.List;

public class NodoArbolBMas {

    /*Atributos*/
    int orden;
    private boolean esHoja;
    private List<Integer> llaves; /*listaClaves*/
    private List<NodoArbolBMas> hijos; /*listaHijos*/

    /*Datos. Debe ser null si es un nodo interno*/
    private List<String> datos; /**/

    /*Enlace. (Es una instancia de la misma clase. Debe ser null si es un interno)*/
    private NodoArbolBMas hojaSiguiente; /*solo si es hoja*/

    /*Métodos*/
    /*Constructor. Debe modificarse para que el nodo sea capaz de almacenar los datos*/
    public NodoArbolBMas(int orden, boolean esHoja) {
        this.orden = orden;
        this.esHoja = esHoja;
        this.llaves = new ArrayList<>();
        this.hijos = new ArrayList<>();
        this.datos = new ArrayList<>();
        this.hojaSiguiente = null;

        if (esHoja){
            this.datos = new ArrayList<>();
            this.hojaSiguiente = null; /*al inicio no tiene siguiente*/
        }
    }

    /*Getters*/
    public boolean esHoja() {
        return esHoja;
    }

    public List<Integer> getLlaves() {
        return llaves;
    }

    public List<NodoArbolBMas> getHijos() {
        return hijos;
    }

    public List<String> getDatos() {
        return datos;
    }

    public NodoArbolBMas getHojaSiguiente() {
        return hojaSiguiente;
    }

    /*Setters*/
    public void setLlaves(List<Integer> llaves) {
        this.llaves = llaves;
    }

    public void setHijos(List<NodoArbolBMas> hijos) {
        this.hijos = hijos;
    }

    public void setDatos(List<String> datos) {
        this.datos = datos;
    }

    public void setHojaSiguiente(NodoArbolBMas hojaSiguiente) {
        this.hojaSiguiente = hojaSiguiente;
    }

    /*Metodo insertarClave*/
    public void insertarClave(int llave, String dato) { /*insertar llave y datos en nodos*/
        if (!esHoja){
            System.out.println("las llaves solo pueden ser añadidas a hojas");
            return;
        }

        /*insertar la llave en el lugar correcto para no interferir con el balanceo del árbol*/
        int i = 0; /*contador que inicia en 0, recorre las listas de llaves*/
        while (i < llaves.size() && llave > llaves.get(i)) { /*mientras i sea menor que el tamaño de la lista de llaves y la clave que quiero insertar sea mayor que la clave (i) que está en la posición i*/
            i++; /*aumento i en 1 para seguir buscando la posición correcta*/
        }

        llaves.add(i, llave); /*inserto la clave nueva en la posición i dentro de la lista de llaves*/

        datos.add(i, dato); /*inserto el dato en la misma posición i dentro de la lista de datos*/

        /*Verificar si la hoja se llenó*/
        if (llaves.size() > orden -1){ /*si el tamaño de la lista de llaves es mayor que el orden menos 1*/
            dividirHoja(); /*llama al metodo dividirHoja()*/
        }
    }

    /*Metodo dividirHoja()*/
    public void dividirHoja(){
        NodoArbolBMas nuevaHoja = new  NodoArbolBMas(orden, true); /*crea una nueva hoja con mismo orden y el true de esHoja*/

        int puntoMedio = (llaves.size() + 1) / 2; /*divide la lista por la mitad (el valor de la lista + 1 dividido entre 2)*/

        nuevaHoja.llaves.addAll(llaves.subList(puntoMedio, llaves.size())); /*en la lista de llaves de la nueva hoja, se añaden todas las llaves desde puntoMedio hasta el final*/
        nuevaHoja.datos.addAll(datos.subList(puntoMedio, datos.size())); /*en la lista de datos de la nueva hoja, se añaden todos los datos desde puntoMedio hasta el final*/

        llaves.subList(puntoMedio, llaves.size()).clear(); /*desde la lista original de llaves se eliminan los elementos desde puntoMedio hasta el final*/
        datos.subList(puntoMedio, datos.size()).clear(); /*desde la lista original de datos se eliminan los elementos desde puntoMedio hasta el final*/

        nuevaHoja.hojaSiguiente = hojaSiguiente; /*en la nueva hoja, el atributo hojaSiguiente recibe el valor que de hojaSiguiente actual (la que tenía antes de esta hoja)*/
        hojaSiguiente = nuevaHoja; /*ahora hojaSiguiente de esta hoja apunta a la nuevaHoja (enlaza ambas hojas, la actual y la nueva)*/
    }
}
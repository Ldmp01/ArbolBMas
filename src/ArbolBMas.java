import java.util.ArrayList;

public class ArbolBMas {

    // Atributos
    private final int orden;
    private NodoArbolBMas raiz;

    // Métodos
    // Constructor
    public ArbolBMas(int orden) {
        this.orden = orden;
        raiz = new NodoArbolBMas(true);
    }

    public void insertar(int clave, String datoAsociado) {
        insertarRecursivo(this.raiz, clave, datoAsociado);

        if(this.raiz.getClaves().size() == orden) {
            NodoArbolBMas nuevaRaiz = new NodoArbolBMas(false);
            nuevaRaiz.getHijos().add(this.raiz);
            dividirHijo(nuevaRaiz, 0);
            this.raiz = nuevaRaiz;
        }
    }

    private void insertarRecursivo(NodoArbolBMas nodo, int llave, String datoAsociado) {
        int i = nodo.getClaves().size() - 1;

        if(nodo.esHoja()) {
            while(i >= 0 && llave < nodo.getClaves().get(i)) {
                i--;
            }
            nodo.getClaves().add(i + 1, llave);
            nodo.getDatos().add(i + 1, datoAsociado);
        } else {
            while(i >= 0 && llave < nodo.getClaves().get(i)) {
                i--;
            }
            i++;
            NodoArbolBMas hijo = nodo.getHijos().get(i);

            insertarRecursivo(hijo, llave, datoAsociado);

            if(hijo.getClaves().size() == orden) {
                dividirHijo(nodo, i);
            }
        }
    }

    private void dividirHijo(NodoArbolBMas padre, int indice) {
        NodoArbolBMas nodoLleno = padre.getHijos().get(indice);
        NodoArbolBMas nuevoNodo = new NodoArbolBMas(nodoLleno.esHoja());
        int mitad = orden / 2;

        if (nodoLleno.esHoja()) {

            nuevoNodo.setClaves(new ArrayList<>(nodoLleno.getClaves().subList(mitad, nodoLleno.getClaves().size())));
            nuevoNodo.setDatos(new ArrayList<>(nodoLleno.getDatos().subList(mitad, nodoLleno.getDatos().size())));

            nodoLleno.setClaves(new ArrayList<>(nodoLleno.getClaves().subList(0, mitad)));
            nodoLleno.setDatos(new ArrayList<>(nodoLleno.getDatos().subList(0, mitad)));

            nuevoNodo.setSiguiente(nodoLleno.getSiguiente());
            nodoLleno.setSiguiente(nuevoNodo);

            int llaveMedia = nuevoNodo.getClaves().get(0);
            padre.getClaves().add(indice, llaveMedia);
            padre.getHijos().add(indice + 1, nuevoNodo);
        }
        else {

            int claveMedia = nodoLleno.getClaves().get(mitad);
            nuevoNodo.setClaves(new ArrayList<>(nodoLleno.getClaves().subList(mitad + 1, nodoLleno.getClaves().size())));
            nodoLleno.setClaves(new ArrayList<>(nodoLleno.getClaves().subList(0, mitad)));

            nuevoNodo.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(mitad + 1, nodoLleno.getHijos().size())));
            nodoLleno.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(0, mitad + 1)));

            padre.getClaves().add(indice, claveMedia);
            padre.getHijos().add(indice + 1, nuevoNodo);
        }
    }

    public String obtenerEstructuraArbol() {
        StringBuilder acumulador = new StringBuilder();
        generarStringNodo(raiz, "", true, acumulador);
        return acumulador.toString();
    }

    private void generarStringNodo(NodoArbolBMas nodo, String indentacion, boolean esUltimo, StringBuilder acumulador) {
        acumulador.append(indentacion).append("+- ").append(nodo.esHoja() ? "Hoja > " : "Interno > ").append(nodo.getClaves()).append("\n");
        indentacion += esUltimo ? "   " : "|  ";
        for(int i = 0; i < nodo.getHijos().size(); i++) {
            generarStringNodo(nodo.getHijos().get(i), indentacion, i == (nodo.getHijos().size() - 1), acumulador);
        }
    }

    public boolean buscar(int llave) {
        return buscarNodo(raiz, llave);
    }

    private boolean buscarNodo(NodoArbolBMas nodo, int llave) {
        int i = 0;
        while(i < nodo.getClaves().size() && llave > nodo.getClaves().get(i)) {
            i++;
        }
        if(i < nodo.getClaves().size() && llave == nodo.getClaves().get(i)) {
            return true;
        }
        if(nodo.esHoja()) {
            return false;
        } else {
            return buscarNodo(nodo.getHijos().get(i), llave);
        }
    }

    public void eliminar(int clave) {
        eliminarInterno(raiz, clave);

        if (!raiz.esHoja() && raiz.getClaves().isEmpty()) {
            raiz = raiz.getHijos().get(0);
        }
    }

    private void eliminarInterno(NodoArbolBMas nodo, int clave) {
        int idx = 0;
        while (idx < nodo.getClaves().size() && clave >= nodo.getClaves().get(idx)) {
            idx++;
        }

        if (nodo.esHoja()) {
            int posicion = nodo.getClaves().indexOf(clave);
            if (posicion != -1) {
                nodo.getClaves().remove(posicion);
                nodo.getDatos().remove(posicion);
            }
        } else {
            NodoArbolBMas hijoEncontrado = nodo.getHijos().get(idx);
            eliminarInterno(hijoEncontrado, clave);

            int minimo = orden / 2;
            if (hijoEncontrado.getClaves().size() < minimo) {
                if (hijoEncontrado.getClaves().isEmpty()) {
                    nodo.getHijos().remove(idx);
                    if (idx > 0 && nodo.getClaves().size() >= idx) {
                        nodo.getClaves().remove(idx - 1);
                    } else if (!nodo.getClaves().isEmpty()) {
                        nodo.getClaves().remove(0);
                    }
                }
            }
        }
    }

    public String obtenerRecorridoRango(int claveInicio, int n) {
        NodoArbolBMas actual = raiz;

        while (!actual.esHoja()) {
            int i = 0;
            while (i < actual.getClaves().size() && claveInicio >= actual.getClaves().get(i)) {
                i++;
            }
            actual = actual.getHijos().get(i);
        }

        int posHoja = 0;
        while (posHoja < actual.getClaves().size() && actual.getClaves().get(posHoja) < claveInicio) {
            posHoja++;
        }

        StringBuilder textoResultado = new StringBuilder();
        textoResultado.append("Elementos en rango:\n");
        int contador = 0;

        while (actual != null && contador < n) {
            while (posHoja < actual.getClaves().size() && contador < n) {
                textoResultado.append("Clave: [").append(actual.getClaves().get(posHoja))
                        .append("] -> Valor: ").append(actual.getDatos().get(posHoja)).append("\n");
                contador++;
                posHoja++;
            }
            actual = actual.getSiguiente();
            posHoja = 0;
        }

        if (contador == 0) {
            return "No hay llaves en el rango.";
        }
        return textoResultado.toString();
    }
}
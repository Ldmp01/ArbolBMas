import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        ArbolBMas arbol = new ArbolBMas(4);

        arbol.insertar(10, "Estudiante 10");
        arbol.insertar(20, "Estudiante 20");
        arbol.insertar(5,  "Estudiante 5");
        arbol.insertar(6,  "Estudiante 6");
        arbol.insertar(15, "Estudiante 15");
        arbol.insertar(30, "Estudiante 30");
        arbol.insertar(25, "Estudiante 25");
        arbol.insertar(40, "Estudiante 40");
        arbol.insertar(45, "Estudiante 45");
        arbol.insertar(50, "Estudiante 50");

        int opcionSeleccionada = 0;

        do {
            String menuText = "Menú\n"
                    + "1. Insertar llave nueva\n"
                    + "2. Eliminar llave\n"
                    + "3. Recorrer rango\n"
                    + "4. Mostrar estructura del árbol\n"
                    + "5. Salir del programa\n\n"
                    + "Digite una opción:";

            try {
                String entradaOpcion = JOptionPane.showInputDialog(null, menuText, "Menú Árbol B+", JOptionPane.QUESTION_MESSAGE);

                if (entradaOpcion == null) {
                    opcionSeleccionada = 5;
                    break;
                }

                opcionSeleccionada = Integer.parseInt(entradaOpcion);

                switch (opcionSeleccionada) {
                    case 1:
                        String txtClave = JOptionPane.showInputDialog(null, "Ingrese la clave):", "Insertar llave nueva", JOptionPane.QUESTION_MESSAGE);
                        if (txtClave != null) {
                            int nuevaClave = Integer.parseInt(txtClave);
                            String nuevoValor = JOptionPane.showInputDialog(null, "Ingrese el dato asociado:", "Insertar llave nueva", JOptionPane.QUESTION_MESSAGE);
                            if (nuevoValor != null) {
                                arbol.insertar(nuevaClave, nuevoValor);
                                JOptionPane.showMessageDialog(null, "Dato insertado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                            }
                        }
                        break;

                    case 2:
                        String txtBorrar = JOptionPane.showInputDialog(null, "Ingrese la clave que quiere borrar:", "Eliminar llave", JOptionPane.QUESTION_MESSAGE);
                        if (txtBorrar != null) {
                            int borrarClave = Integer.parseInt(txtBorrar);
                            arbol.eliminar(borrarClave);
                            JOptionPane.showMessageDialog(null, "Operación finalizada.", "Eliminar llave", JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 3:
                        String txtIni = JOptionPane.showInputDialog(null, "Clave numérica de inicio:", "Recorrer rango", JOptionPane.QUESTION_MESSAGE);
                        if (txtIni != null) {
                            int claveIni = Integer.parseInt(txtIni);
                            String txtN = JOptionPane.showInputDialog(null, "Cantidad de elementos a leer:", "Recorrer rango", JOptionPane.QUESTION_MESSAGE);
                            if (txtN != null) {
                                int nElementos = Integer.parseInt(txtN);

                                String resultadoRango = arbol.obtenerRecorridoRango(claveIni, nElementos);
                                JOptionPane.showMessageDialog(null, resultadoRango, "Elementos en Rango", JOptionPane.INFORMATION_MESSAGE);
                            }
                        }
                        break;

                    case 4:
                        String vistaArbol = arbol.obtenerEstructuraArbol();

                        javax.swing.JTextArea areaTexto = new javax.swing.JTextArea(vistaArbol);
                        areaTexto.setEditable(false);
                        areaTexto.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));

                        JOptionPane.showMessageDialog(null, new javax.swing.JScrollPane(areaTexto), "Vista del árbol", JOptionPane.PLAIN_MESSAGE);
                        break;

                    case 5:
                        JOptionPane.showMessageDialog(null, "Saliendo del menú.", "Salida", JOptionPane.INFORMATION_MESSAGE);
                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida.", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error en la digitación de datos.", "Error", JOptionPane.ERROR_MESSAGE);
                opcionSeleccionada = 0;
            }
        } while (opcionSeleccionada != 5);
    }
}
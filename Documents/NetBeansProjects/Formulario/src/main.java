public class main {

    public static void main(String[] args) {
        // Ejecutar el formulario en el hilo de eventos de Swing
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new FormNotas().setVisible(true);
            }
        });
    }
}
    
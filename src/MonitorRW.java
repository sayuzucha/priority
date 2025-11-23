public class MonitorRW {
    private int lectoresActivos = 0;
    private boolean escribiendo = false;


    public synchronized void iniciarLectura() throws InterruptedException {
        while (escribiendo) {
            wait();
        }
        lectoresActivos++;
    }


    public synchronized void terminarLectura() {
        lectoresActivos--;
        if (lectoresActivos == 0) {
            notifyAll();
        }
    }


    public synchronized void iniciarEscritura() throws InterruptedException {
        while (escribiendo || lectoresActivos > 0) {
            wait();
        }
        escribiendo = true;
    }


    public synchronized void terminarEscritura() {
        escribiendo = false;
        notifyAll();
    }
}

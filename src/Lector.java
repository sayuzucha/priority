public class Lector implements Runnable {
    private MonitorRW monitor;
    private int id;

    public Lector(int id, MonitorRW monitor) {
        this.id = id;
        this.monitor = monitor;
    }

    @Override
    public void run() {
        try {
            while (true) {
                monitor.iniciarLectura();
                System.out.println("Lector " + id + " está leyendo...");
                Thread.sleep(500);
                monitor.terminarLectura();

                Thread.sleep(300); // espera antes de volver a leer
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

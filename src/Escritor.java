public class Escritor implements Runnable {
    private MonitorRW monitor;
    private int id;

    public Escritor(int id, MonitorRW monitor) {
        this.id = id;
        this.monitor = monitor;
    }

    @Override
    public void run() {
        try {
            while (true) {
                monitor.iniciarEscritura();
                System.out.println("Escritor " + id + " está escribiendo...");
                Thread.sleep(700);
                monitor.terminarEscritura();

                Thread.sleep(500); // espera antes de volver a escribir
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

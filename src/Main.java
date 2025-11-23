
class Main {
     static void main() {
        MonitorRW monitor = new MonitorRW();


        for (int i = 1; i <= 3; i++) {
            new Thread(new Lector(i, monitor)).start();
        }


        for (int i = 1; i <= 2; i++) {
            new Thread(new Escritor(i, monitor)).start();
        }
    }
}

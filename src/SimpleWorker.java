public class SimpleWorker implements Runnable{
    private volatile boolean running = true;

    public void stop(){
        running = false;
    }

    @Override
    public void run() {
        int counter = 0;
        while(running){
            System.out.println("Работаю... счетчик: " + counter++);
            try {
                Thread.sleep(500);
            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("Поток остановлен");
    }
}

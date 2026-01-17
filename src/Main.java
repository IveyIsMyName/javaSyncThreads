

void main() {
    Thread thread1 = new Thread(() -> {
        for (int i = 0; i < 5; i++) {
            PrintTask.print("Поток 1: Строка номер " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    });

    Thread thread2 = new Thread(() -> {
        for (int i = 0; i < 5; i++) {
            PrintTask.print("Поток 2: Строка номер " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    });

    thread1.start();
    thread2.start();

    //-------------------------------------------------//

    SimpleWorker worker = new SimpleWorker();
    Thread workerThread = new Thread(worker);

    System.out.println("Запуская рабочий поток");
    workerThread.start();

    new Thread(() -> {
        try {
            Thread.sleep(3000);
            System.out.println("Время вышло! Останавливаю поток...");
            worker.stop();
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }).start();
}

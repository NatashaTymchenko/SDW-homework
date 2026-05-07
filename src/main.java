public class main {
    public static void main(String[] args) {

        // Потік для цифри 1 (затримка 1 секунда)
        Thread thread1 = new Thread(() -> {
            try {
                while (true) {
                    System.out.println("1");
                    Thread.sleep(1000); // 1000 мілісекунд = 1 секунда
                }
            } catch (InterruptedException e) {
                System.out.println("Потік 1 перервано");
            }
        });

        // Потік для цифри 2 (затримка 2 секунди)
        Thread thread2 = new Thread(() -> {
            try {
                while (true) {
                    System.out.println("2");
                    Thread.sleep(2000); // 2000 мілісекунд = 2 секунди
                }
            } catch (InterruptedException e) {
                System.out.println("Потік 2 перервано");
            }
        });

        // Потік для цифри 3 (затримка 3 секунди)
        Thread thread3 = new Thread(() -> {
            try {
                while (true) {
                    System.out.println("3");
                    Thread.sleep(3000); // 3000 мілісекунд = 3 секунди
                }
            } catch (InterruptedException e) {
                System.out.println("Потік 3 перервано");
            }
        });

        System.out.println("Запуск потоків...");

        // Запускаємо всі потоки одночасно
        thread1.start();
        thread2.start();
        thread3.start();
    }
}
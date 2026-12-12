public class TicketPrinter implements Runnable {
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " printing ticket");
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(Thread.currentThread().getName() + " printing done");
    }
}

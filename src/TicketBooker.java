public class TicketBooker extends Thread {
    @Override
    public void run() {
        System.out.println(getName() + " booking ticket");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(getName() + " booking done");
    }
}

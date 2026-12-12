public class Main {
    public static void main(String[] args) throws InterruptedException {
        TicketBooker booker = new TicketBooker();
        booker.setName("Booker-1");

        TicketPrinter printerTask = new TicketPrinter(); // same Runnable shared
        Thread printer1 = new Thread(printerTask, "Printer-1");
        Thread printer2 = new Thread(printerTask, "Printer-2");

        // State before start()
        System.out.println("Before start:");
        printState(booker, printer1, printer2);

        booker.start();
        printer1.start();
        printer2.start();

        // State right after start()
        System.out.println("After start:");
        printState(booker, printer1, printer2);

        booker.join();
        printer1.join();
        printer2.join();

        // State after join()
        System.out.println("After join:");
        printState(booker, printer1, printer2);

        System.out.println("All tasks completed");
    }

    private static void printState(Thread... threads) {
        for (Thread t : threads) {
            System.out.println("  " + t.getName() + " -> " + t.getState());
        }
    }
}

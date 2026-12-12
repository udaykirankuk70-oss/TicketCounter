Compile and run:
  cd src
  javac *.java
  java Main

Things to try:
  - Run several times: output order changes.
  - Replace start() with run(): no new thread is created.
  - Call start() twice on one thread: IllegalThreadStateException.
  - Bonus 1: add a shared int seats = 5 with a synchronized book() method.
  - Bonus 2: rewrite TicketPrinter as a lambda.

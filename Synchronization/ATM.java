class ATM {
    private int availableSeats = 1;

    public synchronized void bookSeat(String user) {
        if (availableSeats > 0) {
            System.out.println(user + " booked the seat!");
            availableSeats--;
        } else {
            System.out.println("Sorry " + user + ", no seats available!");
        }
    }

    public static void main(String[] args) {
        ATM booking = new ATM();

        Thread user1 = new Thread(() -> booking.bookSeat("Alice"));
        Thread user2 = new Thread(() -> booking.bookSeat("Bob"));

        user1.start();
        user2.start();
    }
}
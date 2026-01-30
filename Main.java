package TicketBookingSystem;

import java.util.concurrent.*;

public class Main {
//    public static void main(String[] args) {
//
//        SeatInventory train = new SeatInventory(2);
//
//        // Booking Pool
//        ExecutorService bookingPool = new ThreadPoolExecutor(
//                3,
//                5,
//                60,
//                TimeUnit.SECONDS,
//                new LinkedBlockingQueue<>(2),
//                Executors.defaultThreadFactory(),
//                new RejectionHandler()
//        );
//
//        // Cancellation Pool
//        ExecutorService cancellationPool = new ThreadPoolExecutor(
//                2,
//                3,  // max >= core ✔
//                60,
//                TimeUnit.SECONDS,
//                new LinkedBlockingQueue<>(2),
//                Executors.defaultThreadFactory(),
//                new ThreadPoolExecutor.CallerRunsPolicy()
//        );
//
//        // Submit booking tasks
//        for (int i = 1; i <= 10; i++) {
//            String username = "User-" + i;
//            bookingPool.execute(() -> train.bookSeat(username));
//        }
//
//        // Submit cancellation tasks
//        for (int i = 1; i <= 3; i++) {
//            String username = "User-" + i;
//            cancellationPool.execute(() -> train.cancelSeat(username));
//        }
//
//        // Shutdown both pools
//        bookingPool.shutdown();
//        cancellationPool.shutdown();
//
//        try {
//            bookingPool.awaitTermination(5, TimeUnit.SECONDS);
//            cancellationPool.awaitTermination(5, TimeUnit.SECONDS);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//
//        System.out.println("\nSeats left : " + train.getAvailableSeats());
//    }
public static void main(String[] args) {



            SeatInventory train = new SeatInventory(5);

            // Booking tasks
            Thread booking1 = new Thread(() -> train.bookSeat("User-1"), "BOOKING-1");
            Thread booking2 = new Thread(() -> train.bookSeat("User-2"), "BOOKING-2");
            Thread booking3 = new Thread(() -> train.bookSeat("User-3"), "BOOKING-3");

            // Cancellation tasks
            Thread cancel1 = new Thread(() -> train.cancelSeat("User-2"), "CANCEL-1");
            Thread cancel2 = new Thread(() -> train.cancelSeat("User-4"), "CANCEL-2");

            // Set thread priorities
            booking1.setPriority(Thread.MAX_PRIORITY);   // 10
            booking2.setPriority(Thread.NORM_PRIORITY);  // 5
            booking3.setPriority(Thread.NORM_PRIORITY);  // 5

            cancel1.setPriority(Thread.MIN_PRIORITY);    // 1
            cancel2.setPriority(Thread.MIN_PRIORITY);    // 1

            // Start threads
            booking1.start();
            booking2.start();
            booking3.start();

            cancel1.start();
            cancel2.start();

            // Wait for completion
            try {
                booking1.join();
                booking2.join();
                booking3.join();
                cancel1.join();
                cancel2.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("\nFinal Available Seats: " + train.getAvailableSeats());
        }
    }






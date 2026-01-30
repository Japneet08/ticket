package TicketBookingSystem;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SeatInventory {

    AtomicInteger SuccessfulBookings =new AtomicInteger(0);
    AtomicInteger SuccessfulCancellations= new AtomicInteger(0);
    // we will use here read write lock because many readers can see the available seats simultaneously but cannot use it directly

    // store the available seats
    // total no of seats
    //seats booked
    // seats availabe has to be in critical section
    private final ReadWriteLock lock= new ReentrantReadWriteLock();
    private int availableSeats;
    private final Set<String> bookedUsers = new HashSet<>();
// mehtod 1 -> uisng synchronised keyword
//    public synchronized void bookSeat(String username){


    // method 2 -> using locks
    public  SeatInventory ( int seats){
        this.availableSeats=seats;
    }


    public  boolean bookSeat(String username){
        lock.writeLock().lock();
        try {
            if(bookedUsers.contains((username))){
                System.out.println(username + "already has a seat booking");
                return false;
            }
        if(availableSeats>0){

            bookedUsers.add(username);
               availableSeats--;
               SuccessfulBookings.incrementAndGet();
               System.out.println(username+" : Seat booked");
               return true;
            }
        else{
            System.out.println("No seat left for username "+ username);
            return false;
        }


    }finally {
            lock.writeLock().unlock();
        }
        }

    public int getAvailableSeats(){
        lock.readLock().lock();
        try {
            return availableSeats;
        }finally {
            lock.readLock().unlock();
        }
        }




        public boolean cancelSeat(String username) {
            lock.writeLock().lock();
            try {
                if(bookedUsers.contains(username)){
                    availableSeats++;
                    bookedUsers.remove(username);
                    SuccessfulCancellations.incrementAndGet();
                    System.out.println(username + " Booking cancelled");
                    return true;
                }
                else{
                    System.out.println(username + " : Cannot cancel (no booking found)");
                    return false;
                }
            }finally {
                lock.writeLock().unlock();
            }


        }

}

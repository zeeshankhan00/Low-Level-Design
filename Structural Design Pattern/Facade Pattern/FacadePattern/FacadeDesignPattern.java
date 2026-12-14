package FacadePattern;
import java.util.*;

class PaymentService{
    public void makePayment(String orderId,double amount){
        System.out.println("Payment of ₹" + amount + " successful for Movie " + orderId);
    }
}

class SeatReservationService{
    public void reserveSeat(String movieId, String seatNumber){
        System.out.println("Reserving Seat " + seatNumber + " for Movie ID: " + movieId);
    }
}

class NotificationService{
    public void sendNotification(String userEmail){
        System.out.println("Sending notification to " + userEmail);
    }
}

class LoyaltyPointsService{
    public void loyaltyPoints(String accountId, double Points){
        System.out.println("Loyalty Points added for account " + accountId + ": " + Points);
    }
}

class TicketService{
    public void bookTicket(String movieId, String seatNumber){
        System.out.println("Booking Ticket for " + movieId + " " + seatNumber);
    }
}

class MovieTickerBookingService{
    private PaymentService paymentService;
    private SeatReservationService seatReservationService;
    private LoyaltyPointsService loyaltyPointsService;
    private NotificationService notificationService;
    private TicketService ticketService;

    public MovieTickerBookingService(){
        this.paymentService = new PaymentService();
        this.seatReservationService = new SeatReservationService();
        this.loyaltyPointsService = new LoyaltyPointsService();
        this.notificationService = new NotificationService();
        this.ticketService = new TicketService();
    }

    public void bookTicket(String accountId, String movieId, String seatNumber, String userEmail, double ticketPrice){
        paymentService.makePayment(movieId,ticketPrice);
        seatReservationService.reserveSeat(movieId, seatNumber);
        notificationService.sendNotification(userEmail);
        loyaltyPointsService.loyaltyPoints(accountId, 10);
        ticketService.bookTicket(movieId, seatNumber);

        System.out.println("Ticket Booked Successfully for " + movieId + " " + seatNumber);

    }
}
public class FacadeDesignPattern {
    public static void main(String[] args) {
        MovieTickerBookingService movieTickerBookingService = new MovieTickerBookingService();
        movieTickerBookingService.bookTicket("123","KING","A12","zshn@gmail.com",500.0);
    }
}

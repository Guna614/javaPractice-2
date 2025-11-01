//import java.util.*;
//import java.util.stream.Collectors;
//
//class Ticket {
//    String customerName;
//    int ticketPrice;
//
//    public Ticket(String customerName, int ticketPrice) {
//        this.customerName = customerName;
//        this.ticketPrice = ticketPrice;
//    }
//
//    @Override
//    public String toString() {
//        return "Customer: " + customerName + ", Price: ₹" + ticketPrice;
//    }
//}
//
//public class Activity19 {
//    public static void main(String[] args) {
//        List<Ticket> tickets = Arrays.asList(
//            new Ticket("Anil", 250),
//            new Ticket("Bhavana", 400),
//            new Ticket("Chaitanya", 350),
//            new Ticket("Deepak", 500),
//            new Ticket("Esha", 300)
//        );
//
//        List<Ticket> filteredTickets = tickets.stream()
//            .filter(ticket -> ticket.ticketPrice > 300)
//            .sorted(Comparator.comparing(ticket -> ticket.customerName))
//            .collect(Collectors.toList());
//
//        System.out.println("Tickets with price > ₹300 sorted by customer name:");
//        filteredTickets.forEach(System.out::println);
//    }
//}

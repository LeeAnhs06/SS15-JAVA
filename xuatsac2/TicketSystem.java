package session15.xuatsac2;

import java.util.LinkedList;
import java.util.Queue;

public class TicketSystem {

    private Queue<Ticket> ticketQueue = new LinkedList<>();
    private int currentNumber = 0;

    public Ticket issueTicket() {
        currentNumber++;
        Ticket ticket = new Ticket(currentNumber);
        ticketQueue.offer(ticket);
        return ticket;
    }

    public Ticket callNext() {
        return ticketQueue.poll();
    }
}

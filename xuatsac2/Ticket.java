package session15.xuatsac2;

import java.time.LocalDateTime;

public class Ticket {
    private int ticketNumber;
    private LocalDateTime issuedTime;

    public Ticket(int ticketNumber) {
        this.ticketNumber = ticketNumber;
        this.issuedTime = LocalDateTime.now();
    }

    public int getTicketNumber() {
        return ticketNumber;
    }
}
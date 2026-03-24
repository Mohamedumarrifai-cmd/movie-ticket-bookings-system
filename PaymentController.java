package controller;

import model.Payment;
import model.PaymentDB;
import model.BookingDB;
import java.sql.Timestamp;
import java.util.UUID;

public class PaymentController {
    private PaymentDB paymentDAO;
    private BookingDB bookingDAO;

    public PaymentController() {
        paymentDAO = new PaymentDB();
        bookingDAO = new BookingDB();
    }

    public boolean processPayment(int bookingId, double amount, String paymentMethod) {
        try {
            Payment payment = new Payment();
            payment.setBookingId(bookingId);
            payment.setAmount(amount);
            payment.setPaymentMethod(paymentMethod);
            payment.setPaymentStatus("SUCCESS");
            payment.setPaymentDate(new Timestamp(System.currentTimeMillis()));

            boolean paymentProcessed = paymentDAO.processPayment(payment);

            if (paymentProcessed) {
                // Update booking status to CONFIRMED
                return bookingDAO.updateBookingStatus(bookingId, "CONFIRMED");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private String generateTransactionId() {
        return "TXN" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public Payment getPaymentDetails(int bookingId) {
        return paymentDAO.getPaymentByBookingId(bookingId);
    }
}
// Agyekum Leslie  Student ID: 22459827  Question 4

public class NotificationTest {
    public static void main(String[] args) {
        System.out.println("=== Question 4: Student Notification Abstraction Test ===");

        NotificationService service = new NotificationService();

        // 1. Standard SMS (<= 160 chars -> GHS 0.05)
        service.add(new SmsNotification("0241234567", "DCIT 201 lab starts at 10:00 AM tomorrow."));

        // 2. Long SMS (> 160 chars -> 2 segments -> GHS 0.10)
        String longMsg = "Reminder: Please submit your DCIT 201 Assignment 1 ZIP archive to Sakai before the deadline. "
                + "Make sure your GitHub repository is public and includes your README.md file with all outputs.";
        service.add(new SmsNotification("0559876543", longMsg));

        // 3. Valid Email (GHS 0.00, Schedulable)
        service.add(new EmailNotification("agyekum.leslie@st.ug.edu.gh", "Your semester registration is confirmed."));

        // 4. Valid Push Notification (GHS 0.00, NOT Schedulable)
        service.add(new PushNotification("tok_student_9827", "New lecture slides uploaded for Session 4."));

        // 5. Invalid recipient (should fail sendAll and be skipped in scheduleAll & cost)
        service.add(new EmailNotification("invalid-email.com", "This should not be sent."));

        System.out.println("--- Sending All Notifications ---");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-28 08:00");
    }
}

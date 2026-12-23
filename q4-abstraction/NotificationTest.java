//Nana Kwame Oware Gyekye 22492333 question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Hello from the faculty."));
        service.add(new EmailNotification("student@example.com", "Faculty notice."));
        service.add(new PushNotification("tok_1234567890", "App notice."));
        service.add(new EmailNotification("not-an-email", "This recipient is invalid."));


        String longMessage = "Long SMS test message. ".repeat(8);
        service.add(new SmsNotification("0557654321", longMessage));

        double totalCost = service.sendAll();
        System.out.printf("Total notification cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2026-12-24 09:00");

        
    }
}   
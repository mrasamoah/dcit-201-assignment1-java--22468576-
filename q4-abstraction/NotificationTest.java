//Asamoah Kingley Ofosu 22468576 Question 4
public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
                "0509785412",
                "Your registration has been successful."
        );

        Notification email = new EmailNotification(
                "student@gmail.com",
                "Your examination timetable is now available."
        );

        Notification push = new PushNotification(
                "tok_1234567890",
                "You have received a new faculty announcement."
        );

        Notification invalidSms = new SmsNotification(
                "123456789",
                "This notification has an invalid number."
        );

        Notification longSms = new SmsNotification(
                "0248344600",
                "This is a very long SMS message that contains "
                + "more than one hundred and sixty characters. "
                + "It is included here to test whether the system "
                + "correctly charges for every additional block."
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        System.out.println("== SENDING NOTIFICATIONS ==");

        double totalCost = service.sendAll();

        System.out.println();

        System.out.printf(
                "Total Notification Cost: GHS %.2f%n",
                totalCost
        );

        System.out.println();

        System.out.println("== SCHEDULING NOTIFICATIONS ==");

        service.scheduleAll("2026-12-27 13:00");
    }

}

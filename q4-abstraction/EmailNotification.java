//Nana Kwame Oware Gyekye 22492333 question 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }


@Override
public String getChannel() {
    return "Email";
}

@Override
public boolean isValidRecipient() {
    String address = getRecipient();
    if (address == null) return false;

    int at = address.indexOf('@');
    return at >= 0 && address.indexOf('.', at + 1) > at;
}

@Override
public double getCost() {
    return 0.0;
}

@Override
public String schedule(String dateTime) {
    return "Email to " + getRecipient() + " scheduled for " + dateTime;
}
}
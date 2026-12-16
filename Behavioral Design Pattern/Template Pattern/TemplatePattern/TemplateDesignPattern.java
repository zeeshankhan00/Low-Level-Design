package TemplatePattern;
import java.util.*;

// Abstract class for defining the template method and common steps
abstract class NotificationSender{
    // Template method
    public final void send(String to, String rawMessage){
        //common logic
        rateLimitCheck(to);
        validateRecepient(to);
        String formatted = formatMessage(rawMessage);
        preSendAuditLog(to,formatted);

        //Specific logic predefined by subclassses

        String composedMessage = composeMessage(formatted);
        sendMessageTo(to,composedMessage);

        //optional Hook
        postSendAnalytics(to);
    }

    //Common step 1 : rate limit Check

    public void rateLimitCheck(String to){
        System.out.println("Rate limit checking for "+to);
    }
    //Common step 2 : Validate Recepient
    public void validateRecepient(String to){
        System.out.println("Validating "+to);
    }

    //Comon step 3 : format Message
    public String formatMessage(String rawMessage){
        return rawMessage.trim();
    }

    //COmmon Step 4 : preSendAuditLog
    public void preSendAuditLog(String to, String formattedMessage){
        System.out.println("Pre-Send Audit Log: "+formattedMessage + " to "+to);
    }

    // Hook for subclasses to implement custom message composition
    protected abstract String composeMessage(String formattedMessage);

    // Hook for subclasses to implement custom message sending
    protected abstract void sendMessageTo(String to, String composedMessage);

    //optional hook for analytics
    protected void postSendAnalytics(String to){
        System.out.println("Post-Send Analytics: "+to);
    }
}

// concrete class for Email Notification
class EmailNotification extends NotificationSender{
    // Implement meesage composiotion for email
    @Override
    protected String composeMessage(String formattedMessage){
        return "<html><body><p>" + formattedMessage + "</p></body></html>";
    }
    @Override
    protected void sendMessageTo(String to, String composedMessage){
        System.out.println("Sending Email Notification: "+to+" to "+composedMessage);
    }
}

class SMSNotification extends NotificationSender{
    @Override
    protected String composeMessage(String formattedMessage){
        return "[SMS] " + formattedMessage;
    }

    @Override
    protected void sendMessageTo(String to, String composedMessage){
        System.out.println("Sending SMS Notification: "+to+" to "+composedMessage);
    }

    // Override optional Hook for Custom SMS analytics
    @Override
    protected void postSendAnalytics(String to){
        System.out.println("Post-Send Analytics for SMS: "+to);
    }
}
public class TemplateDesignPattern {
    public static void main(String[] args) {
        NotificationSender emailSender = new EmailNotification();
        emailSender.send("zshnFiroz", "hi");

        System.out.println(" ");

        NotificationSender smsSender = new SMSNotification();
        smsSender.send("7995181946", "Hello");

    }
}

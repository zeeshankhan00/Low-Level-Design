import java.util.*;

// Defining Prototype Interface
interface EmailTemplate extends Cloneable{
    EmailTemplate clone(); // Recommended for Deep copy
    void setContent(String content);
    void sendTo(String user);
}

//Concrete class Implenting Clone logic
class WelcomeEmailTemplate implements EmailTemplate {
    private String subject;
    private String content;

    public WelcomeEmailTemplate(){
        this.subject = "Welcome to TUF+";
        this.content = "Hi there! thanks for joining us";
    }

    @Override
    public WelcomeEmailTemplate clone() {
        try {
            return (WelcomeEmailTemplate) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public void sendTo(String user) {
        System.out.println("Sending to " + user + ": [" + subject + "] " + content);
    }
}

// Template Registry to store and provide clones
class EmailTemplateRegistry{
    private static  final Map<String, EmailTemplate> emailTemplates = new HashMap<>();

    static {
        emailTemplates.put("welcome", new WelcomeEmailTemplate());
    }

    public static EmailTemplate getEmailTemplate(String type){
        return emailTemplates.get(type).clone(); // clone to avoid Modifying original
    }
}
public class PrototypeDesignPattern {
    public static void main(String[] args) {
        EmailTemplate welcomeEmail1 = EmailTemplateRegistry.getEmailTemplate("welcome");
        welcomeEmail1.setContent("Hi Alice, welcome to TUF Premium!");
        welcomeEmail1.sendTo("alice@example.com");

        EmailTemplate welcomeEmail2 = EmailTemplateRegistry.getEmailTemplate("welcome");
        welcomeEmail2.setContent("Hi Bob, thanks for joining!");
        welcomeEmail2.sendTo("bob@example.com");

        // Reuse the base WelcomeEmail structure, just changing dynamic content
    }
}

/*
The Prototype Pattern is a creational design pattern used to clone existing objects instead of constructing them from scratch. It enables efficient object creation, especially when the initialization process is complex or costly.
Formal Definition:
"Prototype pattern creates duplicate objects while keeping performance in mind. It provides a mechanism to copy the original object to a new one without making the code dependent on their classes."

In simpler terms:
Imagine you already have a perfectly set-up object - like a well-written email template or a configured game character. Instead of building a new one every time (which can be repetitive and expensive), you just copy the existing one and make small adjustments. This is what the Prototype Pattern does. It allows you to create new objects by copying existing ones, saving time and resources.
Real-life Analogy (Photocopy Machine)
Think of preparing ten offer letters. Instead of typing the same letter ten times, you write it once, photocopy it, and change just the name on each copy. This is how the Prototype Pattern works: start with a base object and produce modified copies with minimal changes.
* */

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

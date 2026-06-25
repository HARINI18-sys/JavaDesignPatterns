interface MessageService{
    void sendMessage(String message);
}

class EmailService implements MessageService{
    public void sendMessage(String message){
        System.out.println("Email Sent: "+message);
    }
}

class Notification{
    private MessageService service;

    public Notification(MessageService service){
        this.service=service;
    }

    public void notifyUser(String message){
        service.sendMessage(message);
    }
}

public class DependencyInjectionExample{
    public static void main(String[] args){
        MessageService service=new EmailService();

        Notification notification=
                new Notification(service);

        notification.notifyUser("Welcome to Dependency Injection Pattern");
    }
}
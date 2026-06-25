import java.util.*;

interface Observer{
    void update(String message);
}

class Customer implements Observer{
    private String name;

    public Customer(String name){
        this.name=name;
    }

    public void update(String message){
        System.out.println(name+" received notification: "+message);
    }
}

class Product{
    private List<Observer> observers=new ArrayList<>();

    public void subscribe(Observer observer){
        observers.add(observer);
    }

    public void notifyObservers(String message){
        for(Observer observer:observers){
            observer.update(message);
        }
    }
}

public class ObserverPatternExample{
    public static void main(String[] args){
        Product product=new Product();

        Observer c1=new Customer("Harin");
        Observer c2=new Customer("Rahul");

        product.subscribe(c1);
        product.subscribe(c2);

        product.notifyObservers("New Product Available!");
    }
}
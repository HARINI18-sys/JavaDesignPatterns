interface Coffee{
    String getDescription();
    double getCost();
}

class SimpleCoffee implements Coffee{
    public String getDescription(){
        return "Simple Coffee";
    }

    public double getCost(){
        return 50;
    }
}

abstract class CoffeeDecorator implements Coffee{
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee){
        this.coffee=coffee;
    }
}

class MilkDecorator extends CoffeeDecorator{
    public MilkDecorator(Coffee coffee){
        super(coffee);
    }

    public String getDescription(){
        return coffee.getDescription()+" + Milk";
    }

    public double getCost(){
        return coffee.getCost()+20;
    }
}

class SugarDecorator extends CoffeeDecorator{
    public SugarDecorator(Coffee coffee){
        super(coffee);
    }

    public String getDescription(){
        return coffee.getDescription()+" + Sugar";
    }

    public double getCost(){
        return coffee.getCost()+10;
    }
}

public class DecoratorPatternExample{
    public static void main(String[] args){
        Coffee coffee=new SimpleCoffee();

        coffee=new MilkDecorator(coffee);
        coffee=new SugarDecorator(coffee);

        System.out.println(coffee.getDescription());
        System.out.println("Cost: Rs."+coffee.getCost());
    }
}
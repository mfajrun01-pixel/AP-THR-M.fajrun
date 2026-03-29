package Q3;

class Food {
    protected String name;
    protected int basePrice;

    public Food(String name, int basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }
    public int calcPrice() {
        return this.basePrice + 5000;
    }

    public void getInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Price: " + calcPrice());
    }
}

class RegularMenu extends Food {
    public RegularMenu(String name, int basePrice) {
        super(name, basePrice);
    }

    @Override
    public int calcPrice() {
        return super.calcPrice() + 10000;
    }
}

class SpecialMenu extends Food {
    public SpecialMenu(String name, int basePrice) {
        super(name, basePrice);
    }

    @Override
    public int calcPrice() {
        return super.calcPrice() + 20000;
    }
}

public class Main {
    public static void main(String[] args) {
        Food food1 = new Food("Beef Rendang", 15000);
        RegularMenu food2 = new RegularMenu("Chicken Ramen", 20000);
        SpecialMenu food3 = new SpecialMenu("Fiery Fried Rice", 80000);

        food1.getInfo();
        System.out.println();
        food2.getInfo();
        System.out.println();
        food3.getInfo();
    }
}
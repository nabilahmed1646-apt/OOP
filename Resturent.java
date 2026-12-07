class Restaurant {
    protected double taxRate = 0.10;

    public double calculateTotalBill(double foodPrice) {
        double tax = foodPrice * taxRate;
        return foodPrice + tax;
    }

    public int estimateDeliveryTime() {
        return 40;
    }
}

class FastFoodRestaurant extends Restaurant {
    FastFoodRestaurant() {
        taxRate = 0.15;
    }

    @Override
    public int estimateDeliveryTime() {
        return 20;
    }
}

class FineDiningRestaurant extends Restaurant {
    @Override
    public int estimateDeliveryTime() {
        return 60;
    }
}

public class Resturent {
    static void placeOrder(String type, Restaurant r, double foodPrice) {
        System.out.println(type);
        System.out.println("Food price     : " + foodPrice);
        System.out.println("Total bill     : " + r.calculateTotalBill(foodPrice));
        System.out.println("Delivery time  : " + r.estimateDeliveryTime() + " mins");
        System.out.println("------------------------");
    }

    public static void main(String[] args) {
        Restaurant general = new Restaurant();
        Restaurant fastFood = new FastFoodRestaurant();
        Restaurant fineDining = new FineDiningRestaurant();

        placeOrder("General Restaurant", general, 1000);
        placeOrder("Fast-Food Restaurant", fastFood, 1000);
        placeOrder("Fine-Dining Restaurant", fineDining, 1000);
    }
}

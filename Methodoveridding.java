public class Methodoveridding {
    public static void main(String[] args) {
        Resturent r1 = new Resturent();
        Resturent r2 = new FastFoodResturant();
        Resturent r3 = new FineDiningResturant();
        double foodprice = 1500;
        System.out.println("Resturent");
        System.out.println("Total Bill: " + r1.finalbill(foodprice) + " " + "Delivery time: " + r1.Deltime() + " min");
        System.out.println("FastfoodResturent");
        System.out.println("Total Bill: " + r2.finalbill(foodprice) + " " + "Delivery time: " + r2.Deltime() + " min");
        System.out.println("FineDiningResturent");
        System.out.println("Total Bill: "+r3.finalbill(foodprice)+" "+"Delivery time: "+r3.Deltime()+" min");
        

    }
}

class Resturent {
    double finalbill(double foodprice) {
        double tax = foodprice * 0.1;
        return foodprice + tax;
    }

    int Deltime() {
        return 40;
    }
}

class FastFoodResturant extends Resturent {
    double finalbill(double foodprice) {
        double tax = foodprice * .15;
        return foodprice + tax;

    }

    int Deltime() {
        return 20;
    }
}

class FineDiningResturant extends Resturent {
    int Deltime() {
        return 60;
    }
}

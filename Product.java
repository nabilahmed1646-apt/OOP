
public class Product {

    void filterProducts(String category) {
        System.out.println("Searching by Category: " + category);
    }

    void filterProducts(double minPrice, double maxPrice) {
        System.out.println("Searching by Price: $" + minPrice + " to $" + maxPrice);
    }

    void filterProducts(String brand, boolean byBrand) {
        System.out.println("Searching by Brand: " + brand);
    }

    void filterProducts(String category, double minPrice, double maxPrice) {
        System.out.println("Category: " + category);
        System.out.println("Price Range: $" + minPrice + " to $" + maxPrice);
    }

    void filterProducts(String category, double minPrice, double maxPrice, String brand) {
        System.out.println("Category: " + category);
        System.out.println("Price Range: $" + minPrice + " to $" + maxPrice);
        System.out.println("Brand: " + brand);
    }

    public static void main(String[] args) {

        Main obj = new Main();

        obj.filterProducts("Electronics");

        obj.filterProducts(100.0, 500.0);

        obj.filterProducts("Apple", true);

        obj.filterProducts("Fashion", 100.0, 500.0);

        obj.filterProducts("Electronics", 100.0, 500.0, "Apple");
    }
}

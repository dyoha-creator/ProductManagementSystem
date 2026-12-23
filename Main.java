public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Coffee Machine");
        products[0].setCategory("Kitchen Appliances");
        products[0].setPrice(189000);

        products[1] = new Product("Desk Lamp", "Lighting", 12500);

        products[2] = new Product();
        products[2].setName("Football");
        products[2].setCategory("Sports");
        products[2].setPrice(9900);

        products[3] = new Product("Headphones", "Audio", 42000);
        products[4] = new Product("Water Bottle", "Travel", 5500);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}

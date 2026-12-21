public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Laptop");
        products[0].setCategory("Electronics");
        products[0].setPrice(450000.0);

        products[1] = new Product("Chair", "Furniture", 35000.0);

        products[2] = new Product();
        products[2].setName("Notebook");
        products[2].setCategory("Stationery");
        products[2].setPrice(1500.0);

        products[3] = new Product("Monitor", "Electronics", 95000.0);

        products[4] = new Product("Backpack", "Accessories", 18000.0);

        System.out.println("PRODUCT MANAGEMENT SYSTEM");
        System.out.println();
        for(int i =0; i<products.length; i++){
            System.out.println(products[i]);
        }

    }
}
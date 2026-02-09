public class Shirt {
    public int shirtID = 1;
    public String description = "Classic cotton t-shirt";
    public String color = "blue";
    public double price = 20.5;
    public int quantityInStock = 42;

    public void displayShirtInformation() {
        System.out.println("Shirt ID: " + shirtID);
        System.out.println("Shirt description: " + description);
        System.out.println("Color: " + color);
        System.out.println("Shirt price: $" + price);
        System.out.println("Quantity in stock: " + quantityInStock);
    }
}
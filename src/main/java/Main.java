public class Main {
    public static void main(String[] args) {
        Cart cart = new Cart();

        // Добавляем товары
        cart.addProduct(new Product("Ноутбук", 75000.0));
        cart.addProduct(new Product("Мышка", 1500.0));
        cart.addProduct(new Product("Клавиатура", 3000.0));

        cart.printCart();

        // Удаляем мышку
        System.out.println("Удаляем: Мышка");
        cart.removeProduct("Мышка");

        cart.printCart();
    }
}

class Main {
    static void main(String[] args) {
        Product spoon = new Product(1, "Ложка", 200, "Куханные принадлежности");
        Product fork = new Product(2, "Вилка", 100, "Куханные принадлежности");
        Product fork2 = new Product(2, "Вилка", 250, "Куханные принадлежности");

        Order order1 = new Order("Покупатель 1");
        Order order2 = new Order("Покупатель 2");

        order1.addProduct(spoon);
        order1.addProduct(fork);
        order2.addProduct(spoon);
        order2.addProduct(fork2);

        if (order1.equals(order2)) {
            System.out.println("Заказы одинаковые");
        } else {
            System.out.println("Заказы разные");
        }
    }
}
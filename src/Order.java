import java.util.Arrays;
import java.util.Objects;

public class Order {
    private String customer;
    private Product[] basket;

    public Order(String customer) {
        this.customer = customer;
        this.basket = new Product[0];
    }

    public void addProduct(Product product) {
        Product[] temp = new Product[basket.length + 1];
        for (int i = 0; i < basket.length; i++) {
            temp[i] = basket[i];
        }
        temp[temp.length - 1] = product;
        basket = temp;
    }

    public int getPorductsAmount() {
        return basket.length;
    }

    @Override
    public String toString() {
        return Arrays.toString(basket);
    }

    @Override
    public boolean equals(Object o) {
        // если ссылки на объекты одинаковые, то и заказ один и тот же
        if (o == this) return true;
        // если сравнимаемый объект NULL, заказы разные
        if (o == null || o.getClass() != getClass()) return false;
        Order order = (Order) o;
        // если разное количество товаров в корзине, заказы разные
        if(this.getPorductsAmount() != order.getPorductsAmount()) return false;
        // если разные покупатели, заказы разные
        if(!Objects.equals(this.customer, order.customer)) return false;
        for (int i = 0; i < this.basket.length; i++) {
            if(!this.basket[i].equals(order.basket[i])) return false;
        }
        return true;
    }
}

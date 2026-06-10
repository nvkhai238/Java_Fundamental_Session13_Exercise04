package business;

import model.Order;
import java.util.ArrayList;
import java.util.List;

public class OrderManager implements Manage<Order> {
    private List<Order> orders = new ArrayList<>();

    @Override
    public void add(Order item) {
        orders.add(item);
    }

    @Override
    public void update(int id, Order newItem) {
        for (Order s : orders) {
            if (s.getId() == id) {
                s.setName(newItem.getName());
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        orders.removeIf(s -> s.getId() == id);
    }

    @Override
    public void display() {
        for (Order s : orders) {
            System.out.println(s.getId() + ". ID : " + s.getId() + " , Ten sinh vien: " + s.getName());
        }
    }

    public boolean exists(int id) {
        return orders.stream().anyMatch(s -> s.getId() == id);
    }
}
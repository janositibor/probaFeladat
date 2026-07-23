package TZJanosi.probaFeladat.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="restaurants")
public class Restaurant extends User {


    @OneToMany(
            mappedBy = "restaurant",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Menu> menus = new ArrayList<>();


    @OneToMany(
            mappedBy = "restaurant",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Order> orders = new ArrayList<>();


    public Restaurant() {
        super();
    }


    public Restaurant(String username, String password) {
        super(username, password);
        addRole(Role.ROLE_RESTAURANT);
    }


    public List<Menu> getMenus() {
        return menus;
    }


    public List<Order> getOrders() {
        return orders;
    }


    public void addMenu(Menu menu) {
        menus.add(menu);
        menu.setRestaurant(this);
    }


    public void removeMenu(Menu menu) {
        menus.remove(menu);
        menu.setRestaurant(null);
    }


    public void addOrder(Order order) {
        orders.add(order);
        order.setRestaurant(this);
    }


    public void removeOrder(Order order) {
        orders.remove(order);
        order.setRestaurant(null);
    }

    public String getName(){
        return this.getName();
    }

}
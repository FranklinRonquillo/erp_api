package co.com.flexiespumas.erp.objects.worker;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.user.Users;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class Worker {
    private Users user;
    private ManufactOrder manufactOrder;

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public ManufactOrder getManufactOrder() {
        return manufactOrder;
    }

    public void setManufactOrder(ManufactOrder manufactOrder) {
        this.manufactOrder = manufactOrder;
    }
}

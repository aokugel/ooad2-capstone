package org.coursera.lab.capstone;

import java.util.ArrayList;
import java.util.Collections;

public interface Order {
    void execute(Staff staff);
}

class OrderCar implements Order {

    private Car car;

    public OrderCar(Car car) {
        this.car = car;
    }

    @Override
    public void execute(Staff staff) {
        staff.orderCar(car);
    }
}

class ServiceCar implements Order {

    private Car car;

    public ServiceCar(Car car) {
        this.car = car;

    }

    @Override
    public void execute(Staff staff) {
        staff.serviceCar(car);
    }
}

class BuyCar implements Order {

    private Car car;

    public BuyCar(Car car) {
        this.car = car;
    }

    @Override
    public void execute(Staff staff) {
        staff.buyCar(car);
    }
}

// lazy singleton pattern
class POSSystemSingleton {
    Order order;
    private Staff staff;

    // converted the following to make the invoker a lazy singleton.
    private POSSystemSingleton() {
    }

    private static class POSSystemHolder {
        private static final POSSystemSingleton INSTANCE = new POSSystemSingleton();
    }

    public static POSSystemSingleton getInstance() {
        return POSSystemHolder.INSTANCE;
    }

    public void setCommand(Order order) {
        this.order = order;
    }

    public void pickStaff(ArrayList<Staff> staffList) {
        Collections.shuffle(staffList);

        for (Staff currentStaff : staffList) {
            if (currentStaff.state.canTakeOrders()) {
                this.staff = currentStaff;
                return;
            } else {
                System.out.println(String.format("Sorry, %s is not in", currentStaff.name));
            }
        }

    }

    public String getStaff() {
        return this.staff.name;
    }

    public boolean checkIfStaffIsReady() {
        if (this.staff.state != null) {
            return this.staff.state.canTakeOrders();
        } else {
            return false;
        }

    }

    public void sendOrder() {
        order.execute(this.staff);
    }
}
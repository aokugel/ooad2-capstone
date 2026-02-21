package org.coursera.lab.capstone;



public class Staff {
    public String name;
    public int carsOrdered = 0;
    public int carsServiced = 0;
    public int carsBought = 0;
    public double comission = 0;

    public int arrivalTime;
    public int lunchTime;
    public int leaveTime;
    public StaffState state;

    public Staff(String name, int arrivalTime, int lunchTime, int leaveTime) {
        this.name = name;
        this.arrivalTime = arrivalTime;
        this.lunchTime = lunchTime;
        this.leaveTime = leaveTime;
        this.state = new NotInState();
    }

    public void orderCar(Car car) {
        carsOrdered++;
        double bonus = car.cost * .03;
        comission += bonus;
        System.out.println(String.format("%s is ordering %s for $%.2f", this.name, car.name, car.cost + bonus));
    }

    public void serviceCar(Car car) {
        carsServiced++;
        double bonus = car.cost * .01;
        comission += bonus;
        System.out.println(String.format("%s is servicing %s for $%.2f", this.name, car.name, car.cost + bonus));

    }

    public void buyCar(Car car) {
        carsBought++;
        double bonus = car.cost * .02;
        comission += bonus;
        System.out.println(String.format("%s is buying %s for $%.2f", this.name, car.name, car.cost + bonus));
    }

    public void displayStats() {
        System.out.println(this.name + ":");
        System.out.println(String.format("\tOrders: %d", this.carsOrdered));
        System.out.println(String.format("\tServices: %d", this.carsServiced));
        System.out.println(String.format("\tSales: %d", this.carsBought));
        System.out.println(String.format("\tBonus: $%.2f", this.comission));

    }

    public void update(int time) {
        if (time >= arrivalTime && time < lunchTime) {
            state.goToWork(this);
        } else if (time == lunchTime) {
            state.goToLunch(this);
        } else if (time > lunchTime && time < leaveTime) {
            state.goToWork(this);
        } else {
            state.leaveWork(this);
        }
    }

    public void setState(StaffState state) {
        this.state = state;
    }
}



// state design pattern.
interface StaffState {
    public void leaveWork(Staff staff);

    public void goToWork(Staff staff);

    public void goToLunch(Staff staff);

    public boolean canTakeOrders();

}

class NotInState implements StaffState {

    @Override
    public boolean canTakeOrders() {
        return false;
    }

    @Override
    public void leaveWork(Staff staff) {}

    @Override
    public void goToWork(Staff staff) {
        System.out.println(staff.name + " moved to Arriving");
        staff.setState(new ArrivingState());
    }

    @Override
    public void goToLunch(Staff staff) {
    }
}

class ArrivingState implements StaffState {

    @Override
    public boolean canTakeOrders() {
        return true;
    }

    @Override
    public void leaveWork(Staff staff) {
        System.out.println(staff.name + " moved to NotIn");
        staff.setState(new NotInState());
    }

    @Override
    public void goToWork(Staff staff) {
        System.out.println(staff.name + " moved to Available");
        staff.setState(new AvailableState());
    }

    @Override
    public void goToLunch(Staff staff) {
    }
}

class AvailableState implements StaffState {

    @Override
    public boolean canTakeOrders() {
        return true;
    }

    @Override
    public void leaveWork(Staff staff) {
        System.out.println(staff.name + " moved to NotIn");
        staff.setState(new NotInState());
    }

    @Override
    public void goToWork(Staff staff) {
    }

    @Override
    public void goToLunch(Staff staff) {
        System.out.println(staff.name + " moved to Lunch");
        staff.setState(new LunchState());
    }
}

class LunchState implements StaffState {

    @Override
    public boolean canTakeOrders() {
        return false;
    }

    @Override
    public void leaveWork(Staff staff) {
        System.out.println(staff.name + " moved to NotIn");
        staff.setState(new NotInState());
    }

    @Override
    public void goToWork(Staff staff) {
        System.out.println(staff.name + " moved to available");
        staff.setState(new AvailableState());
    }

    @Override
    public void goToLunch(Staff staff) {
    }
}

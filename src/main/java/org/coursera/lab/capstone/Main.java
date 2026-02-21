package org.coursera.lab.capstone;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

// add your classes to extend your prior command code
// to be able to use the state, singleton, and observer patterns
//
// see below for the main client code from the example
// use something similar for your own testing and for
// structuring your classes and subclasses
//
// see the test code for the autograder expectations

/* 
 * Anthony Kugel
 *  2/21/26
 * OOAD2 Captstone project
 */

public class Main {
    public static void main(String[] args) {
        // use the main to invoke the simulation
        Simulation s = new Simulation();
        s.run();
    }
}

class Simulation {
    public void run() {
        // create factories for car builds
        USFactory usFactory = new USFactory();
        JapanFactory japanFactory = new JapanFactory();

        // get singleton references to Clock and Invoker
        ClockSingleton clock = ClockSingleton.getInstance();
        POSSystemSingleton terminal = POSSystemSingleton.getInstance();

        // initialize Staff and have them subscribe to clock published events
        ArrayList<Staff> staffList = new ArrayList<Staff>(Arrays.asList(
                new Staff("Ann", 8, 12, 4),
                new Staff("Bob", 9, 13, 17),
                new Staff("Cal", 10, 14, 18),
                new Staff("Deb", 11, 15, 19)
        ));

        for (Staff stafff : staffList) {
            clock.registerObserver(stafff);
        }

        Random random = new Random();

        // Simulate 10 days of commands
        for (int day = 1; day <= 10; day++) {
            clock.advanceDay();
            for (int hour = 8; hour <= 19; hour++) {
                // increment the clock and let it notify the staff of new time
                clock.advanceHour();
                clock.notifyObservers();
                // (this uses Observer to drive State updates)
                // no one works at 7 PM, otherwise handle this hour's customer
                if (clock.time >= 19) {
                    break;
                }

                if (clock.time < 13) {
                    System.out.println(String.format("The time is now %dam", clock.time));
                } else {
                    System.out.println(String.format("The time is now %dpm", clock.time - 12));
                }

                // pick a random command    
                // create a random car instance
                int carIndex = random.nextInt(6);

                Car currentCar;

                switch (carIndex) {
                    case 0:
                        currentCar = usFactory.createSedan();
                        break;
                    case 1:
                        currentCar = usFactory.createCoupe();
                        break;
                    case 2:
                        currentCar = usFactory.createConvertible();
                        break;
                    case 3:
                        currentCar = japanFactory.createSedan();
                        break;
                    case 4:
                        currentCar = japanFactory.createCoupe();
                        break;
                    case 5:
                        currentCar = japanFactory.createConvertible();
                        break;
                    default:
                        currentCar = null;

                }

                // pick a random command
                int commandIndex = random.nextInt(3);
                Order currentOrder;
                switch (commandIndex) {
                    case 0:
                        currentOrder = new OrderCar(currentCar);
                        break;
                    case 1:
                        currentOrder = new ServiceCar(currentCar);
                        break;
                    case 2:
                        currentOrder = new BuyCar(currentCar);
                        break;
                    default:
                        currentOrder = null;
                        break;
                }

                // pick a staff member and check their state
                // if available, keep going
                // if not available, pick next staff member
                terminal.pickStaff(staffList);

                // have invoker set and make the request (command)
                terminal.setCommand(currentOrder);
                terminal.sendOrder();

                // continue clock increments until 7 PM

            }
        }
        // Display results by staff member
        System.out.println("Results:");
        for (Staff staff : staffList) {
        staff.displayStats();
        }
    } 
}


// eager singleton pattern
class ClockSingleton {
    int time;
    ArrayList<Staff> observerList;

    public static final ClockSingleton INSTANCE = new ClockSingleton();

    private ClockSingleton() {
        this.time = 7;
        this.observerList = new ArrayList<Staff>();
    }

    public static ClockSingleton getInstance(){
        return INSTANCE;
    }

    public void advanceHour() {
        time++;
    }

    public void advanceDay() {
        this.time = 7;
    }
    
    public void registerObserver(Staff staff) {
        this.observerList.add(staff);

    }

    public void removeObserver(Staff staff) {
        if (observerList.contains(staff)) {
            this.observerList.remove(staff);
        }
    }

    public void notifyObservers() {
        for (Staff staff: this.observerList) {
            staff.update(time);
        }
    }
}

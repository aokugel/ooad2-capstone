package org.coursera.lab.capstone;

public abstract class Car {
    protected String type;
    protected String name;
    protected String description;
    protected int cost;
    protected static int carCounter = 0;
    protected Engine engine;
    protected Suspension suspension;
    protected Tires tires;

    Car() {
        name = this.getClass().getSimpleName() + " " + carCounter;
    }

    public double getCost() {
        return this.cost;
    }

    public String getName() {
        return this.name;
    }

    public String getComponents() {
        return this.engine.getInfo() + ", " + this.suspension.getInfo() + ", " + this.tires.getInfo();
    }
}

class Sedan extends Car {

    Sedan() {
        super();
        carCounter++;
        this.cost = 10000;
    }

}

class Coupe extends Car {

    Coupe() {
        super();
        carCounter++;
        this.cost = 15000;
    }

}

class Convertible extends Car {

    Convertible() {
        super();
        carCounter++;
        this.cost = 20000;
    }

}


// new car subclasses for assignment 3
class USSedan extends Sedan {

    public USSedan() {
        super();
        this.cost = 13000;
        this.engine = new USStandardEngine();
        this.suspension = new USStandardSuspension();
        this.tires = new USStandardTires();
    }
}

class USCoupe extends Coupe {

    public USCoupe() {
        super();
        this.cost = 18000;
        this.engine = new USStandardEngine();
        this.suspension = new USRacingSuspension();
        this.tires = new USRacingTires();
    }
}

class USConvertible extends Convertible {

    public USConvertible() {
        super();
        this.cost = 23000;
        this.engine = new USRacingEngine();
        this.suspension = new USRacingSuspension();
        this.tires = new USRacingTires();
    }
}

class JapanSedan extends Sedan {

    public JapanSedan() {
        super();
        this.cost = 10000;
        this.engine = new JapanEconomyEngine();
        this.suspension = new JapanEconomySuspension();
        this.tires = new JapanEconomyTires();
    }
}

class JapanCoupe extends Coupe {

    public JapanCoupe() {
        super();
        this.cost = 15000;
        this.engine = new JapanSportEngine();
        this.suspension = new JapanEconomySuspension();
        this.tires = new JapanSportTires();
    }
}

class JapanConvertible extends Convertible {

    public JapanConvertible() {
        super();
        this.cost = 20000;
        this.engine = new JapanSportEngine();
        this.suspension = new JapanSportSuspension();
        this.tires = new JapanSportTires();
    }
}
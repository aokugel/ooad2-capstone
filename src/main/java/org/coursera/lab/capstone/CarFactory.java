package org.coursera.lab.capstone;


//Everything below is part of the abstract factory pattern.  
public interface CarFactory {
    Sedan createSedan();

    Coupe createCoupe();

    Convertible createConvertible();
}

abstract class Engine {
    String name = "Engine";

    public String getInfo() {
        return this.name;
    }
}

abstract class Suspension {
    String name = "Suspension";

    public String getInfo() {
        return this.name;
    }
}

abstract class Tires {
    String name = "Tires";

    public String getInfo() {
        return this.name;
    }
}

class USStandardEngine extends Engine {
    {
        name = "Standard Engine";
    }

}

class USRacingEngine extends Engine {
    {
        name = "Racing Engine";
    }

}

class JapanEconomyEngine extends Engine {
    {
        name = "Economy Engine";
    }
}

class JapanSportEngine extends Engine {
    {
        name = "Sport Engine";
    }
}

class USStandardSuspension extends Suspension {
    {
        name = "Standard Suspension";
    }

}

class USRacingSuspension extends Suspension {
    {
        name = "Racing Suspension";
    }

}

class JapanEconomySuspension extends Suspension {
    {
        name = "Economy Suspension";
    }

}

class JapanSportSuspension extends Suspension {
    {
        name = "Sport Suspension";
    }

}

class USStandardTires extends Tires {
    {
        name = "Standard Tires";
    }

}

class USRacingTires extends Tires {
    {
        name = "Racing Tires";
    }

}

class JapanEconomyTires extends Tires {
    {
        name = "Economy Tires";
    }

}

class JapanSportTires extends Tires {
    {
        name = "Sport Tires";
    }

}

class USFactory implements CarFactory {

    @Override
    public USSedan createSedan() {
        return new USSedan();
    }

    @Override
    public Coupe createCoupe() {
        return new USCoupe();
    }

    @Override
    public Convertible createConvertible() {
        return new USConvertible();
    }
}

class JapanFactory implements CarFactory {

    @Override
    public Sedan createSedan() {
        return new JapanSedan();
    }

    @Override
    public Coupe createCoupe() {
        return new JapanCoupe();
    }

    @Override
    public Convertible createConvertible() {
        return new JapanConvertible();
    }
}
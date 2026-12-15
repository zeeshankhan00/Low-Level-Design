package StrategyPattern;
import java.util.*;

// Strategy Interface

interface MatchingStrategy {
    void match(String riderLocation);
}

// Concrete Strategy : Driver Location

class NearestDriverStrategy implements MatchingStrategy {
    @Override
    public void match(String riderLocation) {
        System.out.println("Matching with nearest available driver : "+riderLocation);
    }
}

class AirportStrategy implements MatchingStrategy {
    @Override
    public void match(String riderLocation) {
        System.out.println("Matching with driver nearest to airport: "+riderLocation);
    }
}

class SurgePriorityStrategy implements MatchingStrategy {
    @Override
    public void match(String riderLocation) {
        System.out.println("Matching with surge priority to "+riderLocation);
    }
}

// Context class : RideMatchingService

class RideMatchingService{
    private MatchingStrategy strategy;
    public RideMatchingService(MatchingStrategy strategy) {
        this.strategy = strategy;
    }

    // setter method to change strategy dynamically
    public void setStrategy(MatchingStrategy strategy) {
        this.strategy = strategy;
    }

    public void match(String riderLocation) {
        strategy.match(riderLocation);
    }
}
public class StrategyDesignPattern {
    public static void main(String[] args) {
        //Using Airport Queue Strategy

        RideMatchingService service1 = new RideMatchingService(new AirportStrategy());
        service1.match("B.H. Area");

        RideMatchingService service2 = new RideMatchingService(new SurgePriorityStrategy());
        service2.match("C.H. Area");
        service2.setStrategy(new NearestDriverStrategy());
        service2.match("Bistupur");
    }
}

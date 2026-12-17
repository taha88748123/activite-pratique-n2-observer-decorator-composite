package ma.enset.decorator;

import ma.enset.decorator.components.Boisson;

public class CaramelDecorator extends AbstractDecorator {

    public static final double SUPPLEMENT = 0.8;

    public CaramelDecorator(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au caramel";
    }

    @Override
    public double cout() {
        return SUPPLEMENT + boisson.cout();
    }
}

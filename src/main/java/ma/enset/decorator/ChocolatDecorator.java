package ma.enset.decorator;

import ma.enset.decorator.components.Boisson;

public class ChocolatDecorator extends AbstractDecorator {

    public static final double SUPPLEMENT = 1.2;

    public ChocolatDecorator(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au chocolat";
    }

    @Override
    public double cout() {
        return SUPPLEMENT + boisson.cout();
    }
}

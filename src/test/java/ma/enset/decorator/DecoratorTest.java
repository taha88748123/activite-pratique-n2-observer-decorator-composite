package ma.enset.decorator;

import ma.enset.decorator.components.Boisson;
import ma.enset.decorator.components.Deca;
import ma.enset.decorator.components.Expresso;
import ma.enset.decorator.components.Sumatra;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DecoratorTest {

    @Test
    void boissonsDeBaseOntLeurPrixEtDescription() {
        assertEquals(12, new Expresso().cout());
        assertEquals("Expresso", new Expresso().getDescription());
        assertEquals(8, new Deca().cout());
        assertEquals(6, new Sumatra().cout());
    }

    @Test
    void unDecorateurAjouteSonCoutEtSaDescription() {
        Boisson boisson = new ChocolatDecorator(new Expresso());
        assertEquals(13.2, boisson.cout(), 1e-9);
        assertEquals("Expresso au chocolat", boisson.getDescription());
    }

    @Test
    void lesDecorateursSEmpilentRecursivement() {
        Boisson boisson = new CaramelDecorator(new ChocolatDecorator(new Sumatra()));
        assertEquals(6 + 1.2 + 0.8, boisson.cout(), 1e-9);
        assertEquals("Sumatra au chocolat au caramel", boisson.getDescription());
        assertTrue(boisson instanceof CaramelDecorator);
        assertTrue(boisson instanceof AbstractDecorator);
    }

    @Test
    void doubleChocolatEtNullRefuse() {
        Boisson boisson = new ChocolatDecorator(new ChocolatDecorator(new Deca()));
        assertEquals(8 + 2 * 1.2, boisson.cout(), 1e-9);
        assertThrows(IllegalArgumentException.class, () -> new ChocolatDecorator(null));
        assertThrows(IllegalArgumentException.class, () -> new CaramelDecorator(null));
    }
}

package tests.junit5;

import listener.RetryListenerJunit5;
import models.Cat;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;

@Tag("UNIT")
@ExtendWith(RetryListenerJunit5.class)
public class SimpleTests {

    @AfterAll
    public static void saveFailed(){
        RetryListenerJunit5.saveFailedTests();
    }

    private static int age = 0;


    @Test
    public void fasi() {
        int b = 6;
        age++;
        Assertions.assertEquals(2, b);
    }

    @Test
    public void testCat() {
        Cat cat = new Cat("barsik", "Egypt");
        System.out.println(cat);

        Cat cat1 = new Cat();
        cat1.setModel("russian");
        cat1.setName("Bob");

        Assertions.fail();
    }
}

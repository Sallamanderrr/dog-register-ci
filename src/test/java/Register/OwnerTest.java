package Register;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class OwnerTest {

    private final Dog dog = new Dog("Emma", "Grand danois", 6, 60);
    private final Owner henrik = new Owner("Henrik");

    @Test
    void addingADogUpdatesBothTheOwnerAndTheDog() {
        henrik.addDog(dog);

        assertTrue(henrik.hasDogInArray(dog));
        assertSame(henrik, dog.getOwner());
    }

    @Test
    void aDogThatHasAnOwnerCannotBeTakenBySomeoneElse() {
        Owner larry = new Owner("Larry");
        henrik.addDog(dog);

        larry.addDog(dog);

        assertSame(henrik, dog.getOwner());
        assertFalse(larry.hasDogInArray(dog));
    }

    @Test
    void removingADogUpdatesBothTheOwnerAndTheDog() {
        henrik.addDog(dog);

        henrik.removeDog(dog);

        assertFalse(henrik.hasDogInArray(dog));
        assertNull(dog.getOwner());
    }
}

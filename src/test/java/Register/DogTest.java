package Register;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DogTest {

    @Test
    void dachshundsAlwaysHaveTheSameTailLength() {
        Dog dog = new Dog("Ross", "Dachshund", 11, 9);

        assertEquals(3.7, dog.getTailLength());
    }

    @Test
    void tailLengthOfOtherBreedsDependsOnAgeAndWeight() {
        Dog dog = new Dog("Stitch", "Beagle", 12, 10);

        assertEquals(12.0, dog.getTailLength());
    }

    @Test
    void ageCannotBeDecreased() {
        Dog dog = new Dog("Luna", "Golden retriever", 5, 30);

        dog.increaseAge(-1);

        assertEquals(5, dog.getAge());
    }
}

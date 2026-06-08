import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PetTest {

    Person remco;
    Pet lizard;

    @BeforeEach
    void setUp() {
        remco = new Person("Remco", "Kuipers", 41, "male");
        lizard = new Pet("Mexy", 3, "Bearded Dragon");
    }

    @Test
    void testSetAndGetPets() {

        List<Pet> pets = new ArrayList<>();

        pets.add(lizard);

        remco.setPets(pets);

        assertEquals(pets, remco.getPets());
    }

    @Test
    void testSetAndGetPetName() {

        lizard.setName("Spike");

        assertEquals("Spike", lizard.getName());
    }

    @Test
    void testSetAndGetPetAge() {

        lizard.setAge(4);

        assertEquals(4, lizard.getAge());
    }

    @Test
    void testSetAndGetSpecies() {

        lizard.setSpecies("Gecko");

        assertEquals("Gecko", lizard.getSpecies());
    }

    @Test
    void testSetAndGetOwner() {

        lizard.setOwner(remco);

        assertEquals(remco, lizard.getOwner());
    }

}


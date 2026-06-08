import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {

    Person remco;
    Person xander;
    Person railey;
    Person hayden;
    Person sem;
    Person bart;
    Person mother;
    Pet lizard;
    Person father;


    @BeforeEach
    void setUp() {
        remco = new Person("Remco", "Kuipers", 41, "male");
        xander = new Person("Xander", "Kuipers", 42, "male");
        railey = new Person("Railey", "Kuipers", 10, "male");
        hayden = new Person("Hayden", "Kuipers", 12, "male");
        sem = new Person("Sem", "Kuipers", 11, "male");
        bart = new Person("Bart", "Kuipers", 80, "male");
        mother = new Person("Yvette", "Kuipers", 42, "female");
        father = new Person("Remco", "Kuipers", 41, "male");
        lizard = new Pet("Mexy", 3, "Bearded Dragon");
    }

    @Test
    void testAddParents() {

        railey.addParents(mother, father);

        assertEquals(mother, railey.getMother());
        assertEquals(father, railey.getFather());
    }

    @Test
    void testAddChildren() {

        father.addChild(railey);

        assertTrue(father.getChildren().contains(railey));
        assertEquals(father, railey.getFather());

    }

    @Test
    void testAddPet() {

        railey.addPet(lizard);

        assertTrue(railey.getPets().contains(lizard));
        assertEquals(railey, lizard.getOwner());
    }

    @Test
    void testAddSibling() {

        remco.addSibling(xander);

        assertTrue(remco.getSiblings().contains(xander));
        assertTrue(xander.getSiblings().contains(remco));

    }

    @Test
    void testAddMyselfAsSibling() {

        remco.addSibling(remco);

        assertFalse(remco.getSiblings().contains(remco));
    }

    @Test
    void testGetGrandChildren() {

        bart.addChild(remco);
        bart.addChild(xander);

        remco.addChild(railey);
        remco.addChild(hayden);

        xander.addChild(sem);

        List<Person> grandChildren = bart.getGrandChildren();

        assertEquals(3, grandChildren.size());
        assertTrue(grandChildren.contains(railey));
        assertTrue(grandChildren.contains(hayden));
        assertTrue(grandChildren.contains(sem));
    }

    @Test
    void testSetAndGetName() {

        remco.setName("Remco2");

        assertEquals("Remco2", remco.getName());
    }

    @Test
    void testSetAndGetMiddleName() {

        remco.setMiddleName("van");

        assertEquals("van", remco.getMiddleName());
    }

    @Test
    void testSetAndGetLastName() {

        remco.setLastName("Jansen");

        assertEquals("Jansen", remco.getLastName());
    }

    @Test
    void testSetAndGetAge() {

        remco.setAge(42);

        assertEquals(42, remco.getAge());
    }

    @Test
    void testSetAndGetSex() {

        remco.setSex("female");

        assertEquals("female", remco.getSex());
    }

    @Test
    void testSetAndGetMother() {

        railey.setMother(mother);

        assertEquals(mother, railey.getMother());
    }

    @Test
    void testSetAndGetFather() {

        railey.setFather(remco);

        assertEquals(remco, railey.getFather());
    }

    @Test
    void testSetAndGetChildren() {

        List<Person> children = new ArrayList<>();

        children.add(railey);
        children.add(hayden);

        remco.setChildren(children);

        assertEquals(children, remco.getChildren());
    }

    @Test
    void testSetAndGetSiblings() {

        List<Person> siblings = new ArrayList<>();

        siblings.add(xander);

        remco.setSiblings(siblings);

        assertEquals(siblings, remco.getSiblings());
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

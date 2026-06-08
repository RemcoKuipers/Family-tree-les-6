import java.util.List;
import java.util.ArrayList;

public class Person {
    private String name;
    private String middleName;
    private String lastName;
    private String sex;
    private int age;
    private Person mother;
    private Person father;
    private List<Person> siblings;
    private List<Person> children;
    private List<Pet> pets;
    private Person partner;

    public Person(String name, String lastName, int age, String sex) {
        this(name, null, lastName, age, sex);
    }

    public Person(String name, String middleName, String lastName, int age, String sex) {
        this.name = name;
        this.middleName = middleName;
        this.lastName = lastName;
        this.age = age;
        this.sex = sex;

        this.siblings = new ArrayList<>();
        this.children = new ArrayList<>();
        this.pets = new ArrayList<>();
    }

    public Person getPartner() {
        return partner;
    }

    public void setPartner(Person partner) {
        this.partner = partner;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public List<Person> getChildren() {
        return children;
    }

    public void setChildren(List<Person> children) {
        this.children = children;
    }

    public Person getFather() {
        return father;
    }

    public void setFather(Person father) {
        this.father = father;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public Person getMother() {
        return mother;
    }

    public void setMother(Person mother) {
        this.mother = mother;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public List<Person> getSiblings() {
        return siblings;
    }

    public void setSiblings(List<Person> siblings) {
        this.siblings = siblings;
    }

    public void addParents(Person mother, Person father) {
        this.mother = mother;
        this.father = father;
    }

    public void addChild(Person child) {
        this.children.add(child);
        if ("male".equals(this.sex)) {
            child.setFather(this);
        } else {
            child.setMother(this);
        }
    }

    public void addPet(Pet pet) {
        this.pets.add(pet);
        pet.setOwner(this);
    }

    public void addSibling(Person sibling) {

        if (this != sibling && !this.siblings.contains(sibling)) {
            this.siblings.add(sibling);

            if (!sibling.siblings.contains(this)) {
                sibling.getSiblings().add(this);
            }
        }
    }

    public List<Person> getGrandChildren(){
        List<Person> grandChildren = new ArrayList<>();

        for (Person child : this.children) {
            grandChildren.addAll(child.getChildren());
        }
        return grandChildren;
    }

    public List<Pet> getGrandChildrenPets(){
        List<Pet> grandChildrenPets = new ArrayList<>();
        for (Person grandChild : getGrandChildren()){
            grandChildrenPets.addAll(grandChild.getPets());
        }
        return grandChildrenPets;
    }

    public List<Person> getNiecesAndNephews(){
        List<Person> niecesAndNephews = new ArrayList<>();
        if (father != null){
            for (Person sibling : father.getSiblings()) {
                for (Person child : sibling.getChildren()){
                    if (!niecesAndNephews.contains(child)) {
                        niecesAndNephews.add(child);
                    }
                }
            }
        }
        if (mother != null){
            for (Person sibling : mother.getSiblings()) {
                for (Person child : sibling.getChildren()) {
                    if (!niecesAndNephews.contains(child)) {
                        niecesAndNephews.add(child);
                    }
                }
            }
        }
        return niecesAndNephews;
    }

    public void addPartner(Person partner) {

        if (this != partner &&
                this.partner == null &&
                partner.getPartner() == null) {

            this.partner = partner;
            partner.partner = this;
        }
    }

    public void removePartner() {

        if (this.partner != null) {

            Person exPartner = this.partner;

            this.partner = null;
            exPartner.partner = null;
        }
    }
}


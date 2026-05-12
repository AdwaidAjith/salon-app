package salon.model;

public abstract class Person {

    protected int id;
    protected String name;
    protected long phoneNumber; 

    public Person() {}

    public Person(int id, String name, long phoneNumber) {
        this.id          = id;
        this.name        = name;
        this.phoneNumber = phoneNumber;
    }

    public abstract void displayInfo();

    public int getId()                         { return id; }
    public void setId(int id)                  { this.id = id; }

    public String getName()                    { return name; }
    public void setName(String name)           { this.name = name; }

    public long getPhoneNumber()               { return phoneNumber; }
    public void setPhoneNumber(long phoneNumber){ this.phoneNumber = phoneNumber; }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "', phone=" + phoneNumber + "}";
    }
}
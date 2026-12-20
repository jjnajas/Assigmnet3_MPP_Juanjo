package SolProb1;
import java.util.Objects;

public class Person {
    private String name;
    private Job job; // null if the person has no job

    public Person(String name) {
        this(name, null);
    }

    public Person(String name, Job job) {
        this.name = name;
        this.job = job;
    }

    public String getName() {
        return name;
    }

    public Job getJob() {
        return job;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person other = (Person) obj;
        return Objects.equals(this.name, other.name) &&
                Objects.equals(this.job, other.job);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, job);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', job=" + job + "}";
    }

    public static void main(String[] args) {
        Person p1 = new Person("Joe", new Job(30000));
        Person p2 = new Person("Joe");

        System.out.println("p1.equals(p2)? " + p1.equals(p2));
        System.out.println("p2.equals(p1)? " + p2.equals(p1));

        Person p3 = new Person("Joe", new Job(30000));
        System.out.println("p1.equals(p3)? " + p1.equals(p3));
        System.out.println("p3.equals(p1)? " + p3.equals(p1));
    }
}
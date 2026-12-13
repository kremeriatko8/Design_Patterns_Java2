package ua.edu.ucu.apps.orders.mail;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/** A customer with an automatically assigned id. */
public class Client {
    private static final AtomicInteger NEXT_ID = new AtomicInteger();
    private final int id;
    private final String name;
    private final int age;
    private final Sex sex;
    private final String email;

    public Client(String name, int age, Sex sex, String email) {
        if (name == null || name.isBlank() || age < 0) {
            throw new IllegalArgumentException("valid name and age are required");
        }
        this.name = name;
        this.age = age;
        this.sex = Objects.requireNonNull(sex, "sex");
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email is required");
        }
        this.email = email;
        this.id = NEXT_ID.getAndIncrement();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public Sex getSex() { return sex; }
    public String getEmail() { return email; }
}

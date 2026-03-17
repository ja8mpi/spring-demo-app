package crud_app.controllers;

public class Profile {
    private String name;
    private String email;

    // No-args constructor (Required for Jackson)
    public Profile() {}

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Setters (Crucial for @RequestBody to work)
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
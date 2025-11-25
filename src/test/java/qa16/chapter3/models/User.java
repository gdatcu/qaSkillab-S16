package qa16.chapter3.models;

public class User {
    private String firstName;
    private String lastName;
    private String email;
    private String password;

    // Constructor privat
    private User(Builder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.password = builder.password;
    }

    // Getteri...
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    // Clasa Statică Builder
    public static class Builder {
        private String firstName;
        private String lastName;
        private String email;
        private String password;

        public Builder setFirstName(String firstName) { this.firstName = firstName; return this; }
        public Builder setLastName(String lastName) { this.lastName = lastName; return this; }
        public Builder setEmail(String email) { this.email = email; return this; }
        public Builder setPassword(String password) { this.password = password; return this; }

        public User build() {
            return new User(this);
        }
    }
}

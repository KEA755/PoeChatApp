public class login {
    private String username;
    private String password;
    private String cellNumber;
    private boolean isRegistered;

    public login(String username, String password, String cellNumber) {
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;
        this.isRegistered = false;
    }

    public String registerUser() {
        if (username == null || username.isEmpty()) {
            return "Username cannot be empty. Registration failed.";
        }

        if (password == null || password.isEmpty()) {
            return "Password cannot be empty. Registration failed.";
        }

        if (cellNumber == null || cellNumber.isEmpty()) {
            return "Phone number cannot be empty. Registration failed.";
        }

        this.isRegistered = true;
        return "User registered successfully!";
    }

    public boolean checkUserName() {
        return username != null && !username.isEmpty();
    }

    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    public String returnLoginStatus(String firstName, String lastName, String enteredUsername, String enteredPassword) {
        if (!isRegistered) {
            return "User is not registered. Please register first.";
        }

        boolean loginSuccess = loginUser(enteredUsername, enteredPassword);

        if (loginSuccess) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again!";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // Getters for testing
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getCellNumber() { return cellNumber; }
    public boolean isRegistered() { return isRegistered; }
}
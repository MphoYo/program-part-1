public class Login {

    private String username;
    private String password;
    private String cellNumber;
    private String firstName;
    private String lastName;

    // check username (underscore + <=5 chars)
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // check password complexitym
    public boolean checkPasswordComplexity(String password) {
        return password.length() >= 8
                && password.matches(".*[A-Z].*")
                && password.matches(".*[0-9].*")
                && password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");
    }

    // check cell number format (+27 and 9 digits)
    public boolean checkCellPhoneNumber(String cell) {
        return cell.matches("\\+27\\d{9}");
    }

    // register user
    public String registerUser(String username, String password, String cell,
                               String firstName, String lastName) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(cell)) {
            return "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";
        }

        // save if all checks pass
        this.username = username;
        this.password = password;
        this.cellNumber = cell;
        this.firstName = firstName;
        this.lastName = lastName;

        return "Registration successful.";
    }

    // login check
    public boolean loginUser(String username, String password) {
        return this.username != null
                && this.username.equals(username)
                && this.password.equals(password);
    }

    // login status message
    public String returnLoginStatus(boolean loginSuccess) {
        if (loginSuccess) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
import static org.testng.Assert.*;
import org.testng.annotations.Test;

public class LoginNGTest {

    // USERNAME CHECKS

    @Test
    public void testCheckUserName_Valid() {
        Login l = new Login();
        assertTrue(l.checkUserName("ab_1"));
    }

    @Test
    public void testCheckUserName_Invalid_NoUnderscore() {
        Login l = new Login();
        assertFalse(l.checkUserName("abcde"));
    }

    @Test
    public void testCheckUserName_Invalid_TooLong() {
        Login l = new Login();
        assertFalse(l.checkUserName("abcd_1"));
    }

    // PASSWORD CHECKS

    @Test
    public void testCheckPasswordComplexity_Valid() {
        Login l = new Login();
        assertTrue(l.checkPasswordComplexity("Qwerty9!"));
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_NoCapital() {
        Login l = new Login();
        assertFalse(l.checkPasswordComplexity("qwerty9!"));
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_NoNumber() {
        Login l = new Login();
        assertFalse(l.checkPasswordComplexity("Qwerty!!"));
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_NoSpecial() {
        Login l = new Login();
        assertFalse(l.checkPasswordComplexity("Qwerty99"));
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_TooShort() {
        Login l = new Login();
        assertFalse(l.checkPasswordComplexity("Qw9!a"));
    }

    // CELL NUMBER CHECKS

    @Test
    public void testCheckCellPhoneNumber_Valid() {
        Login l = new Login();
        assertTrue(l.checkCellPhoneNumber("+27838968976"));
    }

    @Test
    public void testCheckCellPhoneNumber_Invalid_NoIntlCode() {
        Login l = new Login();
        assertFalse(l.checkCellPhoneNumber("0838968976"));
    }

    @Test
    public void testCheckCellPhoneNumber_Invalid_Length() {
        Login l = new Login();
        assertFalse(l.checkCellPhoneNumber("+2783"));
    }

    // REGISTER: MESSAGE ORDER & TEXT

    @Test
    public void testRegisterUser_FailsOnUsernameFirst() {
        Login l = new Login();
        String msg = l.registerUser(
                "kyle1",
                "Qwerty9!",
                "+27831234567",
                "Kyle",
                "Smith"
        );
        assertEquals(msg,
                "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
    }

    @Test
    public void testRegisterUser_FailsOnPasswordSecond() {
        Login l = new Login();
        String msg = l.registerUser(
                "ky_le",
                "password",
                "+27831234567",
                "Kyle",
                "Smith"
        );
        assertEquals(msg,
                "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
    }

    @Test
    public void testRegisterUser_FailsOnCellThird() {
        Login l = new Login();
        String msg = l.registerUser(
                "ky_le",
                "Qwerty9!",
                "0831234567",
                "Kyle",
                "Smith"
        );
        assertEquals(msg,
                "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.");
    }

    @Test
    public void testRegisterUser_Success() {
        Login l = new Login();
        String msg = l.registerUser(
                "ky_le",
                "Qwerty9!",
                "+27831234567",
                "Kyle",
                "Smith"
        );
        assertEquals(msg, "Registration successful.");
    }

    // LOGIN & STATUS MESSAGES

    @Test
    public void testLogin_Success_AndWelcomeMessage() {
        Login l = new Login();
        l.registerUser("ky_le", "Qwerty9!", "+27831234567", "Kyle", "Smith");

        boolean ok = l.loginUser("ky_le", "Qwerty9!");
        assertTrue(ok);

        String status = l.returnLoginStatus(ok);
        assertEquals(status, "Welcome Kyle, Smith it is great to see you again.");
    }

    @Test
    public void testLogin_Fail_AndErrorMessage() {
        Login l = new Login();
        l.registerUser("ky_le", "Qwerty9!", "+27831234567", "Kyle", "Smith");

        boolean ok = l.loginUser("ky_le", "Wrong9!");
        assertFalse(ok);

        String status = l.returnLoginStatus(ok);
        assertEquals(status, "Username or password incorrect, please try again.");
    }
}

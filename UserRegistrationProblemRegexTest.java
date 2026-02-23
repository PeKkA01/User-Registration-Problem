package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserRegistrationProblemRegexTest {
    UserRegistrationProblemRegex1 obj=new UserRegistrationProblemRegex1();
    @Test
    void TestFirstName(){
        assertTrue(obj.validFirstName("Sujal"));
    }
    @Test
    void TestLastName(){
        assertTrue(obj.validLastName("Sachdeva"));
    }
    @ParameterizedTest
    @ValueSource(strings = {
            "sujal@gmail.co",
            "sujalll@bl.co.in",
            "abc.xyz@bl.co",
            "sujal2gmail.com.com",
            "Sujal@gmail.com"
    })

    void TestMail(String email){
        assertTrue(email.matches("^[a-z]+(\\.[a-z]+)?@[a-z]+\\.[a-z]{2}(\\.[a-z]{2})?$"));
    }
    @Test
    void TestNumber(){
        assertTrue(obj.validNumber("91 7009327221"));
    }
    @Test
    void TestPassword(){
        assertTrue(obj.validPassword("Sachdeva0@"));
    }
}

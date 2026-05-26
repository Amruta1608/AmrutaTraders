/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projectpractice.config;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Amruta
 */
public class PasswordValidator {
    public boolean validate(String password) {

        boolean result = false;
        String passwordReg = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,20}$";

        if (!password.isEmpty()) {
            // At least 1 capital letter , At least 1 Small letter, 1 special charecter and one number 
            Pattern pt = Pattern.compile(passwordReg);
            Matcher mt = pt.matcher(password);
            result = mt.find();
        }

        return result;
    }
}

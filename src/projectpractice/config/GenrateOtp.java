/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projectpractice.config;

import java.util.Random;

/**
 *
 * @author Amruta
 */
public class GenrateOtp {
    
    public String generate(int length){
        Random r = new Random();
        StringBuilder s = new StringBuilder();
        
        for(int i = 0 ; i < length ; i++){
            s.append(r.nextInt(10));
        }
        
        return s.toString();
    }
  
}

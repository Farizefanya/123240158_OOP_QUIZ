/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package account;

/**
 *
 * @author Lab Informatika
 */

import User.User;

public class SavingAccount implements Account {
    private final User user;
    
    public SavingAccount(){
        this.save = new User();
    }
    
    @Override
    public void depo(User user) {
        System.out.println("Name: " + user.getName());
        System.out.println("NIK: " + user.getNik());

    }

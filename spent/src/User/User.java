/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package User;

/**
 *
 * @author Lab Informatika
 */
public class User {
    private String name;
    private String nik;
    private int age;
    private double money;
    
    public User(String name, String nik, int age, double money) {
        this.setName(name);
        this.setNik(nik);
        this.setAge(age);
        this.setMoney(money);
    }
        public String getName(){
            return name;
        }
        
        public void setName(String name) {
            if(name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("User name cannot be Empty");
            }
            this.name = name.trim();
        }
        
        public String getNik(){
            return nik;
        }
        
        public void setNik(String nik) {
            if(nik == null || nik.trim().isEmpty()) {
                throw new IllegalArgumentException("User NIK cannot be empty");
            }
            this.nik = nik.trim();
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package melody;

/**
 *
 * @author LOQ
 */
public class Enemy extends Character{

    public Enemy(String name) {
        super(name);
    }

    @Override
    public String speak() {
        return String.format(this.getName() + ": ");
    }
    
    

    }
   
 


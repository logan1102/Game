import java.util.Scanner;
class enemy{
    int health;
    int damage;
    String name;
    boolean isAlive = true;
    public enemy(){

    }
    public void takeDamage(int damageTaken){
        health -= damageTaken;
        System.out.println("You dealt " + damageTaken + " damage to " + this.name);
        if(health > 0){
            System.out.println(name + " health: " + health);
        } else{
            System.out.println("Deafeated " + name);
            System.out.println("");
            isAlive = false;
        }
    }
}
class fourthChorus extends enemy{
    public fourthChorus(){
        this.health = 150;
        this.damage = 40;
        this.name = "fourth Chorus";
    }
}
class lace extends enemy{
    public lace(){
        this.health = 80;
        this.damage = 30;
        this.name = "Lace";
    }
}
class SisterSplinter extends enemy{
    public SisterSplinter(){
        this.health = 200;
        this.damage = 10;
        this.name = "Sister Splinter";
    }
}
class player{
    int health;
    int damage;
    boolean isAlive;
    public player(){
        health = 100;
        damage = 50;
        isAlive  = true;
    }
    public void takeDamage(int damageTaken, String attacker){
        health -= damageTaken;
        System.out.println(attacker + " attacked you and dealt " + damageTaken + " damage");
        if(health>0){
            System.out.println("Current health: " + health);
        } else{
            isAlive = false;
        }
        
    }
    public void heal(){
        health+=20;
        System.out.println("You healed 30 health");
    }
}
public class Main{
    static void battle(player myPlayer, enemy myEnemy,Scanner myScanner ){
        System.out.println(myEnemy.name + " is blocking your path");
        System.out.println("Battle initiated");
        while(myEnemy.isAlive == true && myPlayer.isAlive == true){
            boolean correctInput = false;
            while(correctInput == false){
                System.out.println("Your turn(type 1 for attack and 2 for heal):");
                int playerChoice = myScanner.nextInt();
                if(playerChoice == 1){
                    myEnemy.takeDamage(myEnemy.damage);
                    correctInput = true;
                } else if(playerChoice  ==2){
                    myPlayer.heal();   
                    correctInput = true;
                } else{
                    System.out.println("incorrect input"); 
                }
            }
            
            if(myEnemy.isAlive){
                 myPlayer.takeDamage(myEnemy.damage, myEnemy.name);
            }
           
        }
        
    }
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);
        fourthChorus myChorus = new fourthChorus();
        lace myLace = new lace();
        SisterSplinter mySplinter = new SisterSplinter();
        player myPlayer = new player();
        battle(myPlayer,myLace,myScanner);
        myPlayer.health =100;
        battle(myPlayer,myChorus,myScanner);
        myPlayer.health =100;
        battle(myPlayer,mySplinter,myScanner);
    }
}


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/**
 * Write a description of class sssss here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class sssss
{
    // instance variables - replace the example below with your own
    
    ArrayList<Integer> even = new ArrayList<Integer>();
    int[] number= new int[100];
    int[] numbers= new int[100];
    private HashMap<String,String> location = new HashMap<String,String>(); 
    Scanner a = new Scanner(System.in);
    /**
     * Constructor for objects of class sssss
     */
    public sssss()
    {
        // initialise instance variables
        
    }
    
    public void question1(int price){
        if(price >100){
            System.out.println("expensive");
        }
        else{
            System.out.println("cheap");
        }
    }
    
    public void question2(int price){
        System.out.println(price>100 ? "expensive" : "cheap");
    }
    
    public void question3(String command){
        if(command.equals("help")){
            help();
        }else if(command.equals("quit")){
            quit();
        }
        else{
            System.out.println("sorry dont understand");
        }
        }
    private void help(){
            System.out.println("help");
        }
    private void quit(){
            System.out.println("quit");
        }
        
    public void question4(String command){
        switch(command){
           case "help": help();
           break;
           case "quit": quit();
           break;
           default:
            System.out.println("sorry, I don’t understand your command");
        }
    }
    
    public void question5(){
        int i = 1;
        while(i <=10){
            System.out.println(i);
            i++;
        }
    }
    
    public void question6(){
        int sum=0;
        for(int i=0; i<=10;i++){
            sum = sum + i;
        }
        System.out.println(sum);
        }
        
    public void question7(){
        int i=0;
        while(i<=10){
            if(i % 2 ==0){
                System.out.println(i);
            }
            i++;
        }
    }
    
    public void question8(int a,int b){
        while(a<=b){
            if(a % 2 ==0){
                System.out.println(a);
            }
            a++;
        }
    }
    
    public ArrayList<Integer> question9(int a,int b){
        while(a<=b){
            if(a%2==0){
                even.add(a);
            }
            a++;
        }
        return even;
    }
    
    public boolean question10(int i){
        if(even.contains(i)){
            return true;
        }else{
            return false;
        }
    }
    //study 11 its really hard
    public void question11(int a){
        for(int i=0;i<even.size();i++){
            if(even.get(i)>a){
                even.remove(i);
                i--;
            }
        }
        }
    //dont get this one too
    public void question12(){
        for(int i=0;i<numbers.length;i++){
            numbers[i] = number[1] * 2;
        }
    }
    
    public void question13(){
        location.put("john","water street");
        location.put("adam","may street");
        location.put("dan","gator street");
        System.out.println(location);
    }
    
    public String question14(){
        if(location.containsKey("mary")){
            return location.get("mary");
        }else{
            return "not found";
        }
        
    }
    
    public void question15(){
        Scanner a = new Scanner(System.in);
        
         System.out.print("Enter name: ");
         String name = a.nextLine();
        
         System.out.print("Enter address: ");
         String adress = a.nextLine();
         
         location.put(name,adress);
    }
}
        
            


    


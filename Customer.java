import java.util.*;
public class Customer {
    private String name;
    private int mobileNum;
    private java.util.Date lastVisit;

    public Customer(String num) {
        this.name = "Unknown";
        this.mobileNum = Integer.parseInt(num);
    }

    public Customer(String name, String num){
        this.name = name;
        this.mobileNum = Integer.parseInt(num);
    }

    @Override
    public String toString(){
        return this.name + "-"+this.mobileNum + this.getLastVisit();
    }
    
    @Override
    public boolean equals(Object o){
        if (o instanceof Customer) {
        
            // 2. THIS is where otherCustomer is declared and cast from 'o'
            Customer otherCustomer = (Customer) o; 
            
            // 3. Now you can compare their mobile numbers
            if (this.mobileNum == otherCustomer.mobileNum) {
                return true;
            }
        }
        return false;
        //return this.mobileNum == ((Customer)o).mobileNum;
          
    }
    
    public Date getLastVisit(){
        return lastVisit;
    }
    public void setLastVisit(Date newDate){
        this.lastVisit = newDate;
     }

     public String getName(){
        return this.name;
     }
     

     
    
}

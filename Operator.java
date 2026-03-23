import java.util.*;

//import javax.swing.JOptionPane;
import javax.swing.*;
 //import javax.swing.SwingUtilities;


public class Operator implements Comparable<Operator> {
    protected ArrayList<Customer> registeredCustomers;
    protected GenericQueue<Customer> queue;
    public int servedCustomers;
    public ArrayList<Customer> servedList = new ArrayList<>();

    public Operator(GenericQueue<Customer> q, String fileName) {
        this.queue = q;
        this.registeredCustomers = FileInput.readFile(fileName);
        if (this.registeredCustomers == null) {
            this.registeredCustomers = new ArrayList<>();
        }
    }


    public String nextCustomer() {
        String message = "";
        if (this.queue.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No customers waiting in queue.");
            return "";
        }
        Customer currentCustomer = queue.dequeue();
        servedList.add(currentCustomer); // track who was served
        boolean found = false;
        for (int i = 0; i < registeredCustomers.size(); i++) {
            Customer registeredCust = registeredCustomers.get(i);
            if (currentCustomer.equals(registeredCust)) {
                currentCustomer.setLastVisit(new Date());
                found = true;
              //  this.servedCustomers++;
                message += "Welcome " + currentCustomer.getName() + ", we are serving you";
                JOptionPane.showMessageDialog(null, message);
            }
        }

        this.servedCustomers++; // count served regardless of registration status
        if (!found) {
           // JOptionPane.showMessageDialog(null, "No customers waiting in queue.");
            message = "Serving unregistered customer: " + currentCustomer.getName();
            JOptionPane.showMessageDialog(null, message);
        }



        return message;
    }


    public void listCustomers(Date d1, Date d2) {
        String list = "";
        for (Customer c : registeredCustomers) {
            if (c.getLastVisit().compareTo(d1) >= 0 && c.getLastVisit().compareTo(d2) <= 0) {
                list += c.toString() + "\n";
            }
        }
        JOptionPane.showMessageDialog(null, list);

    }

    @Override
    public int compareTo(Operator o) {
        return this.servedCustomers - o.servedCustomers;
    }


}







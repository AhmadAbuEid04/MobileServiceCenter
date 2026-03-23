import javax.swing.*;
import java.util.ArrayList;

public class Distributor{
    public ArrayList<Operator> operators = new ArrayList<>();
    public GenericQueue<Customer> zainCustomers = new GenericQueue<>();
    public GenericQueue<Customer> orangeCustomers = new GenericQueue<>();
    public GenericQueue<Customer> umniahCustomers = new GenericQueue<>();

    public Distributor(){

    }

    public void addOperator(){
        String input = JOptionPane.showInputDialog("Enter Operator Number:\n1.Zain\n2.Orange\n3.Umniah");
        if(input == null ){return;}
        if(input.trim().equals("1")){
            //GenericQueue<Customer> zainCustomers = new GenericQueue<>();
            operators.add(new Zain(zainCustomers));
            JOptionPane.showMessageDialog(null,"Zain Customers added successfully");

        }else if(input.trim().equals("2")){
            operators.add(new Orange(orangeCustomers));
            // GenericQueue<Customer> orangeCustomers = new GenericQueue<>();
            JOptionPane.showMessageDialog(null,"Orange Customers added successfully");

        }else if(input.trim().equals("3")){
            operators.add(new Umniah(umniahCustomers));
           // GenericQueue<Customer> umniahCustomers = new GenericQueue<>();
            JOptionPane.showMessageDialog(null,"Umniah Customers added successfully");

        }else{
            JOptionPane.showMessageDialog(null, "Invalid Input");
        }
    }

    public int newCustomer(){

        String name = JOptionPane.showInputDialog("Enter Customer Name:");
        if (name == null) return -1;
        String regex  = "\\d{10}";
        String mobileNumber = JOptionPane.showInputDialog("Enter Mobile Number:");
        if(mobileNumber == null){return -1;}
        while(!mobileNumber.matches(regex)){
            JOptionPane.showMessageDialog(null, "Invalid Mobile Number");
            mobileNumber = JOptionPane.showInputDialog("Enter Mobile Number:");
            if(mobileNumber == null){return -1;}
            //outwhile
//            if(mobileNumber.matches("079.*")){
//                Customer zainCustomer = new Customer(mobileNumber);
//            }else if(mobileNumber.matches("077.*")){
//                Customer orangeCustomer = new Customer(mobileNumber);
//            }else if(mobileNumber.matches("078.*")){
//                Customer umniahCustomer = new Customer(mobileNumber);
//            }else{
//                JOptionPane.showMessageDialog(null, "Unknown carrier prefix. Number not added");
//                return -1;
//            }
        }
        if(mobileNumber.matches("079.*")){
           // Customer zainCustomer = new Customer(mobileNumber);
            zainCustomers.enQueue(new Customer(name,mobileNumber));
            JOptionPane.showMessageDialog(null, "Customer added to Zain queue.");
        }else if(mobileNumber.matches("077.*")){
         //   Customer orangeCustomer = new Customer(mobileNumber);
            orangeCustomers.enQueue(new Customer(name,mobileNumber));
            JOptionPane.showMessageDialog(null, "Customer added to Orange queue.");
        }else if(mobileNumber.matches("078.*")){
           // Customer umniahCustomer = new Customer(mobileNumber);
            umniahCustomers.enQueue(new Customer(name,mobileNumber));
            JOptionPane.showMessageDialog(null, "Customer added to Umniah queue.");
        }else{
            JOptionPane.showMessageDialog(null, "Unknown carrier prefix. Number not added");
            return -1;
        }
        return 0;
    }
//The survey method should show a message dialog box with the total number of
//customers served by each operator’s type as in the following message dialog box.
    public void survey(){
        int zainServed = 0;
        int orangeServed = 0;
        int umniahServed = 0;
        for(Operator o: operators){
            if(o instanceof Zain){
                zainServed += o.servedCustomers;
            }else if(o instanceof Orange){
                orangeServed += o.servedCustomers;
            }else if(o instanceof Umniah){
                umniahServed += o.servedCustomers;
            }
        }

        JOptionPane.showMessageDialog(null, "Number of Zain served customers: " + zainServed
        + "\nNumber of Orange served customers: " + orangeServed+ "\nNumber of Umniah served customers: " + umniahServed);

    }

    public void showServedCustomers() {
        String report = "";
        for (int i = 0; i < operators.size(); i++) {
            Operator op = operators.get(i);
            String type = op.getClass().getSimpleName();
            report += "--- " + type + " (Operator " + i + ") ---\n";
            if (op.servedList.isEmpty()) {
                report += "  No customers served yet.\n";
            } else {
                for (Customer c : op.servedList) {
                    report += "  " + c.getName() + " - " + c.toString() + "\n";
                }
            }
        }
        JOptionPane.showMessageDialog(null, report);
    }
}
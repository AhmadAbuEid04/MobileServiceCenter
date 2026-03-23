import java.util.*;
import javax.swing.JOptionPane;

public class Main{

    public static void main(String[] args){
        // Create the main distributor object that holds the queues and operators
        Distributor distributor = new Distributor();

        while(true) {
            String operation = JOptionPane.showInputDialog("What do you want to do?\n"
                    + "1. Add a new Operator\n"
                    + "2. Add a new Customer\n"
                    + "3. Serve next Customer\n"
                    + "4. Show Survey Statistics\n"
                    + "5. Show Served Customers\\n\"\n" +
                    "6. Exit");

            // Handle the case where the user clicks "Cancel" or the close button
            if (operation == null) {
                break;
            }

            switch(operation) {
                case "1":
                    // Asks the user which type of operator to add and links the queue
                    distributor.addOperator();
                    break;

                case "2":
                    // Asks for a 10-digit number, creates a customer, and adds to the correct queue
                    distributor.newCustomer();
                    break;

                case "3":
                    // To serve a customer, we need to pick which operator is doing the serving
                    if (distributor.operators.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No operators available! Please add an operator first.");
                    } else {
//                        String indexStr = JOptionPane.showInputDialog("Which operator is serving? Enter index (0 to "
//                                + (distributor.operators.size() - 1) + "):");
                        StringBuilder opList = new StringBuilder("Select an operator by index:\n");
                        //Build a list showing each operator's type and index so the user knows what to pick
                        for (int i = 0; i < distributor.operators.size(); i++) {
                            Operator op = distributor.operators.get(i);
                            String type = op.getClass().getSimpleName(); // "Zain", "Orange", or "Umniah"
                            opList.append(i).append(". ").append(type)
                                    .append(" (served: ").append(op.servedCustomers).append(")\n");
                        }

                        String indexStr = JOptionPane.showInputDialog(opList.toString());
                        if (indexStr == null) break;
                        try {
                            int index = Integer.parseInt(indexStr);
                            if (index >= 0 && index < distributor.operators.size()) {
                                // Calls the overridden nextCustomer() method for Zain, Orange, or Umniah
                                distributor.operators.get(index).nextCustomer();
                            } else {
                                JOptionPane.showMessageDialog(null, "Invalid operator index.");
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number.");
                        }
                    }//end else
                    break;

                case "4":
                    // Displays the total number of customers served by each operator type
                    distributor.survey();
                    break;

                case "5":
                    //JOptionPane.showMessageDialog(null, "Exiting the Mobile Service Center program.");
                    distributor.showServedCustomers();
                    break;
                // return;
                case "6":
                    //JOptionPane.showMessageDialog(null, "Exiting the Mobile Service Center program.");
                    JOptionPane.showMessageDialog(null, "Exiting the Mobile Service Center program.");
                    return;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Try again.");
            }
        }
    }

}
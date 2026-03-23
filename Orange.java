import javax.swing.*;

public class Orange extends Operator{
    public Orange (GenericQueue<Customer> q){
        super(q,"orange.out");

    }

    @Override
    public String nextCustomer(){

        String farewell = super.nextCustomer();
        if(!farewell.isEmpty()){
            String message = "Visit us again soon @ Orange Jordan";
            JOptionPane.showMessageDialog(null,message);
            return message;
        }
        return farewell;
    }
}

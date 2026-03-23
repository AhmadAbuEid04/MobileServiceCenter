
import javax.swing.JOptionPane;

public class Zain extends Operator {
    private int points;

    public Zain(GenericQueue<Customer> q) {
        super(q, "zain.out");
    }

    @Override
    public String nextCustomer() {
        String result = super.nextCustomer();

        if (!result.isEmpty()) {
            String input = JOptionPane.showInputDialog("Please give a rating from 0 to 5:");
            if (input != null) {
                try {
                    int rating = Integer.parseInt(input.trim());
                    if (rating >= 0 && rating <= 5) {
                        this.points = rating;
                    } else {
                        this.points = 0;
                    }
                } catch (NumberFormatException e) {
                    this.points = 0;
                }
            }
            return this.points + "";
        }
        return result;
    }

    @Override
    public int compareTo(Operator o) {
        if (o instanceof Zain) {
            return this.points - ((Zain) o).points;
        } else {
            return super.compareTo(o);
        }
    }
}


//
//import javax.swing.JOptionPane;
//
//public class Zain extends Operator {
//    private int points;
//
//    public Zain (GenericQueue<Customer> q){
//        super(q,"zain.out");
//    }
//
//
//    @Override
//    public String nextCustomer(){
//        String result = super.nextCustomer();
//        this.points = Integer.parseInt(JOptionPane.showInputDialog("Please give me a rating from 0-5:"));
//        // Call super first — it handles the empty queue check and serving message
//      //  String result = super.nextCustomer();
//
//        // Only ask for a rating if a customer was actually served
//        if (!result.isEmpty()) {
//            String input = JOptionPane.showInputDialog("Please give a rating from 0 to 5:");
//            if (input != null) {
//                try {
//                    int rating = Integer.parseInt(input.trim());
//                    if (rating >= 0 && rating <= 5) {
//                        this.points = rating;
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Rating must be between 0 and 5. Defaulting to 0.");
//                        this.points = 0;
//                    }
//                } catch (NumberFormatException e) {
//                    JOptionPane.showMessageDialog(null, "Invalid rating input. Defaulting to 0.");
//                    this.points = 0;
//                }
//            }
//            return this.points + "";
//        }
//
//        return result; // empty string — no customer was served
//
//      //  return this.points +"";
//
//    }
//
//    //The compareTo method should be overridden such that if the operator passed as an
//    //argument is a Zain operator it should return the difference between the two operators
//    //points. Otherwise, if the passed operator is not a Zain operator it should invoke the
//    //compareTo method of the super class to compare the two operators.
//    public int compareTo(Operator o){
//        if(o instanceof Zain){
//            return this.points-((Zain)o).points;
//        }else{
//            return super.compareTo(o);
//        }
//
//    }
//}

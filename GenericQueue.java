import java.util.ArrayList;

public class GenericQueue <E> {
   private ArrayList <E> list;//to be fixed

   public GenericQueue(){
        list = new ArrayList<>();
   }

   public int getSize(){
        return list.size();
   }

   public boolean isEmpty(){
        return list.isEmpty();
   }
  
   public E dequeue(){
        return list.remove(0);
   }

   public void enQueue(E o){
        list.add(o);
   }
   


    


}

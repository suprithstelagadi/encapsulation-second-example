package en;

public class Manager  extends Emp {
    
    public void  manage(){
        System.out.println("i  manage company");

        super.id = 103;
        super.name = "swami";
        super.sal = 90000.00;

        System.out.println("name is  : "+name);
          System.out.println("id is  : "+id);
            System.out.println("sal is  : "+sal);
    }
    
}

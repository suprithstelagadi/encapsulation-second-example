package en;

public class Tester extends Emp {
    
    public void  tees(){
        System.out.println("i test code");

        super.id = 105;
        super.name = "sana";
        super.sal = 400000.00;

        System.out.println("name is  : "+name);
          System.out.println("id is  : "+id);
            System.out.println("sal is  : "+sal);
    }
    
}

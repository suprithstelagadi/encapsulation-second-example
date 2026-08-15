package en;

public class Developer extends Emp {

    public void  write(){
        System.out.println("i write code");

        super.id = 101;
        super.name = "suppi";
        super.sal = 4000.00;

        System.out.println("name is  : "+name);
          System.out.println("id is  : "+id);
            System.out.println("sal is  : "+sal);
    }
    
}

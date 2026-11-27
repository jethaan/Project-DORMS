// this class will inherit from Person
public class Staff extends Person{
    private String position;
    public Staff(String id, String name, int contactNo, String position){
        super(id, name, contactNo);
        this.position = position;
    }

    public String getPosition(){
        return position;
    }
    
    @Override 
    public String getRole(){
        return "Staff";
    }
}

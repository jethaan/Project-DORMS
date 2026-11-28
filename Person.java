// abstract class and parent class of resident and staff
public abstract class Person {
     private final String id;
    private String name;
    private int contactNo;
    Person(String id, String name, int contactNo){
        this.id = id;
        this.name = name;
        this.contactNo = contactNo;
    }
    // these are getters
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getContact() {
        return contactNo;
    }
    public abstract String getRole();

    // for updating resident details
    public void updateDetails(String name, int contactNo){
        this.name = name;
        this.contactNo = contactNo;
    }
    // method for getting details
    public String getDetails(){
        return getRole() 
        + " | ID: " + id 
        + "| Name: " + name 
        + "| Contact Number: " + contactNo;
    }
}

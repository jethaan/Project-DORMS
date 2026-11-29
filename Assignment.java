import java.time.LocalDate;

public class Assignment {
    private final String assignmentID;
    private final Resident resident;    
    private final Room room;
    private final LocalDate dateAssigned;
    private LocalDate dateCheckedOut;

    public Assignment(String assignmentID, Resident resident, Room room) {
        this.assignmentID = assignmentID;
        this.resident = resident;
        this.room = room;
        this.dateAssigned = LocalDate.now();
    }
    public boolean isActive(){
        return dateCheckedOut == null;
    }
    public void checkOut(){
        dateCheckedOut = LocalDate.now();    
    }
    // getters
    public String getAssignmentID(){
        return assignmentID;
    }
    public Resident getResident(){
        return resident;
    }
    public Room getRoom(){
        return room;
    }
    public LocalDate getDateAssigned(){
        return dateAssigned;
    }
    public LocalDate getDateCheckedOut(){
        return dateCheckedOut;
    }
}

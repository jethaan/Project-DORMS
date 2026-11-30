// Methods status:
/* ----------------
addResident() - DONE
removeResident() - DONE
searchResidentId() - DONE
updateResident() - DONE
addRoom() - DONE
removeRoom() - DONE
searchRoom() - DONE
updateRoom() - DONE
checkRoomAvailability()
displayVacantRooms()
displayOccupiedRooms()
calculateRent() - DONE
recordPayment() - DONE
viewPaymentHistory() - DONE
assignRoom() - DONE
checkOut() - DONE
transferResident()
---------------- */

import java.util.ArrayList;
import java.util.List;

public class DormitoryManager {
    
    private final List<Resident> residents = new ArrayList<>();
    private final List<Room> rooms = new ArrayList<>();
    private final List<Assignment> assignments = new ArrayList<>();
    private final List<Payment> payments = new ArrayList<>();
    private int assignmentCounter = 1;
    // AddResident method
    public boolean addResident(Resident r) {
        if (searchResident(r.getId()) != null){
            return false;
        }else{
            residents.add(r);
            return true;
        }
    }

    // removeResident method
    public void removeResident(String id) {
        Resident resident = searchResident(id);

        if (resident != null) {
            residents.remove(resident);
        }
    }

    // searchResident method
    public Resident searchResident(String id) {
        for (Resident resident: residents) {
            if (resident.getId().equals(id)) {
                return resident;
            }
        }

        return null;
    }

    // updateResident method
    public boolean updateResident(String id, String name, int contactNo){
        Resident r = searchResident(id);
        if (r == null){
            return false;
        }else{
            r.updateDetails(name, contactNo);
            return true;
        }
    }

    // addRoom method
    public boolean addRoom(Room room){
        if (searchRoom(room.getRoomNo()) != null){
            return false;
        }else{
            rooms.add(room);
            return true;
        }
    }

    // removeRoom method
    public boolean removeRoom(String roomNo){
        Room r = searchRoom(roomNo);
        if (r == null || r.getOccupantCount() > 0){
            return false;
        }   // this if block cant remove an occupied room
        return rooms.remove(r);
    }

    // searchRoom method
    public Room searchRoom(String roomNo){
        for (Room r : rooms)
            if (r.getRoomNo().equalsIgnoreCase(roomNo))
                return r;
        return null;
        }

    // updateRoom method
    public boolean updateRoom(String roomNo, int capacity, int vacantBed, int occupied){
        Room r = searchRoom(roomNo);
        if (r == null){
            return false;
        }else{
            r.updateRoom(capacity, vacantBed, occupied);
            return true;
        }
    }

    // checkRoomAvailability method
    public boolean checkRoomAvailability(String roomNo){
        Room r = searchRoom(roomNo);
        return r != null && r.hasVacancy();
    }

    // displayVacantRooms method


    // displayOccupiedRooms method


    // calculateRent method
    public double calculateRent(String id, double baseRent){
        Resident r = searchResident(id);
            if (r == null){
                return -1;
            }else{
                return Room.applyDiscount(r, baseRent);
            }
    }

    // recordPayment method
    public void recordPayment(Payment payment) {
        payments.add(payment);

        Resident resident = searchResident(payment.getResidentId());

        if (resident != null) {
            resident.recordPayment(payment);
        }
    }

    // viewPaymentHistory method
    public List <Payment> viewPaymentHistory(String residentId) {

        List<Payment> history = new ArrayList<>();

        for (Payment payment : payments) {
            if (payment.getResidentId().equals(residentId)) {
                history.add(payment);
            }
        }

        return history;

    }

    // assignRoom method
    public boolean assignRoom(String name, String roomNo){
        Resident r = findResident(name);
        Room room = searchRoom(roomNo);
        if (r == null || room == null){
            return false;
        }
        if (r.getRoomNo() != null){
            return false;
        }
        if (!room.hasVacancy()){
            return false;
        }
        room.addOccupant();
        r.assignRoom(room.getRoomNo());
        assignments.add(new Assignment("ASSIGN-" + assignmentCounter++, r, room));
        return true;
    }

    // checkOut method
    public boolean checkOut(String id){
        Assignment a = activeAssignmentOf(id);
        if (a == null){
            return false;
        }
        a.getRoom().removeOccupant();
        a.getResident().checkOut();
        a.checkOut();
        return true;
    }

    // transferResident method

    // -- other methods
     private Assignment activeAssignmentOf(String id) {
        for (Assignment a : assignments)
            if (a.isActive() && a.getResident().getId().equalsIgnoreCase(id)) return a;
        return null;
    }
}

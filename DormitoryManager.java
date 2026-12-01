// Methods status:
/* ----------------
addResident() - DONE
removeResident() - DONE
searchResidentId() - DONE
updateResidentId() - DONE
addRoom() - DONE
removeRoom() - DONE
searchRoom() - DONE
updateRoom() - DONE
checkRoomAvailability() - DONE
displayVacantRooms() - DONE
displayOccupiedRooms() -DONE
calculateRent() - DONE
recordPayment() - DONE
viewPaymentHistory() - DONE
assignRoom() - DONE
checkOut() - DONE
transferResident() - DONE
---------------- */

import java.util.ArrayList;
import java.util.List;

public class DormitoryManager {
    
    private List<Resident> residents;
    private List<Room> rooms;
    private List<Assignment> assignments;
    private List<Payment> payments;

    public DormitoryManager() {
        residents = new ArrayList<>();
        rooms = new ArrayList<>();
        assignments = new ArrayList<>();
        payments = new ArrayList<>();
    }

    // AddResident method
    public void addResident(Resident resident) {
        residents.add(resident);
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
    public void updateResident(String id, String newName, int newContactNo) {
        Resident resident = searchResident(id);

        if (resident != null) {
            resident.updateDetails(newName, newContactNo);
        }
    }

    // addRoom method
    public void addRoom(Room room) {
        rooms.add(room);
    }

    // removeRoom method
    public void removeRoom(String roomNo) {

        Room room = searchRoom(roomNo);

        if (room != null) {
            rooms.remove(room);
        }
    }

    // searchRoom method
    public Room searchRoom(String roomNo) {
        for (Room room : rooms) {
            if (room.getRoomNo().equals(roomNo)) {
                return room;
            }
        }

        return null;
    }

    // updateRoom method
    public void updateRoom(String roomNo, int capacity, int vacantBeds, int occupantCount) {
        Room room = searchRoom(roomNo);

        if (room != null) {
            room.updateRoom(capacity, vacantBeds, occupantCount);
        }
    }

    // checkRoomAvailability method
    public boolean checkRoomAvailability(String roomNo) {
        Room room = searchRoom(roomNo);

        return room != null && room.hasVacancy();
    }

    // displayVacantRooms method
    public void displayVacantRooms() {
        for (Room room : rooms) {
            if (room.hasVacancy()) {
                System.out.println(room);
            }
        }
    }

    // displayOccupiedRooms method
    public void displayOccupiedRooms() {
        for (Room room : rooms) {
            if (room.isOccupied()) {
                System.out.println(room);
            }
        }
    }

    // calculateRent method
    public double calculateRent(String residentId, String roomNo) {
        Resident resident = searchResident(residentId);
        Room room = searchRoom(roomNo);

        if (resident == null || room == null) {
            return 0;
        }

        return room.computeCharge(resident);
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
    public void assignRoom(String assignmentID, String residentId, String roomNo) {
        Resident resident = searchResident(residentId);
        Room room = searchRoom(roomNo);

        if (resident == null || room == null) {
            return;
        }

        if (!room.hasVacancy()) {
            return;
        }

        Assignment assignment = new Assignment(assignmentID, resident, room);

        assignments.add(assignment);
        resident.assignRoom(roomNo);
        room.addOccupant();
    }


    // checkOut method
    public void checkOut(String residentId) {
        for (Assignment assignment : assignments) {
            if (assignment.isActive() && assignment.getResident().getId().equals(residentId)) {
                
                assignment.checkOut();
                assignment.getRoom().removeOccupant();
                assignment.getResident().checkOut();

                return;
            }
        }
    }

    // transferResident method
    public void transferResident(String residentId, String newRoomNo) {
        Resident resident = searchResident(residentId);
        Room newRoom = searchRoom(newRoomNo);

        if (resident == null || newRoom == null) {
            return;
        }

        if (!newRoom.hasVacancy()) {
            return;
        }

        checkOut(residentId);

        String assignmentID = "A" + (assignments.size() + 1);

        assignRoom(assignmentID, residentId, newRoomNo);
    }
}

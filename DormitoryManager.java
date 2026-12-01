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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DormitoryManager {
    
    private List<Resident> residents = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();
    private List<Assignment> assignments = new ArrayList<>();
    private List<Payment> payments = new ArrayList<>();
    private int assignmentCounter = 1;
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
    public void updateResident(String id, String[] details) {
        Resident resident = searchResident(id);

        if (resident != null && details.length >= 2) {
            resident.updateDetails(details[0], details[1]);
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
    public List<Room> displayVacantRooms() {
        List<Room> vacantList = new ArrayList<>();
        for (Room rm : rooms) {
            if (rm.isVacant()) {
                vacantList.add(rm);
            }
        }
        return vacantList;
    }

    // displayOccupiedRooms method
    public List<Room> displayOccupiedRooms() {
        List<Room> occupiedList = new ArrayList<>();
        for (Room rm : rooms) {
            if (rm.isOccupied()) {
                occupiedList.add(rm);
            }
        }
        return occupiedList;
    }

    // calculateRent method
    public double calculateRent(String id, double baseRent) {
        Resident r = searchResident(id);
        if (r == null) return -1;

        if (!r.getRoomNo().equals("None")) {
            Room rm = searchRoom(r.getRoomNo());
            if (rm != null && baseRent == 0) {
                return rm.computeCharge(r);
            }
        }
        return r.isStudent() ? baseRent * 0.85 : baseRent;
    }

    // recordPayment method
    public void recordPayment(String id, double amt, LocalDate validUntil) {
        Resident r = searchResident(id);
        if (r != null){
            String payId = "PAY-" + (payments.size() + 1);
            Payment p = new Payment(payId, id, amt, LocalDate.now(), validUntil);
            payments.add(p);
            r.recordPayment(p);
        }
    }

    // viewPaymentHistory method
    public List<Payment> viewPaymentHistory(String id) {
        List<Payment> history = new ArrayList<>();
        for (Payment p : payments) {
            if (p.getResidentId().equalsIgnoreCase(id)) {
                history.add(p);
            }
        }
        return history;
    }

    // assignRoom method: can read id or name of residents
    public boolean assignRoom(String idOrName, String roomNo) {
        Resident r = findResident(idOrName);
        Room rm = searchRoom(roomNo);

        if (r != null && rm != null && rm.hasVacancy()) {
            if (!r.getRoomNo().equals("None")) {
                checkOut(r.getId());
            }
            r.assignRoom(rm.getRoomNo());
            rm.addOccupant();
            String assignId = "ASN-" + (assignments.size() + 1);
            assignments.add(new Assignment(assignId, r.getId(), rm.getRoomNo(), LocalDate.now()));
            return true;
        }
        return false;
    }


    // checkOut method
     public boolean checkOut(String id) {
        Resident r = searchResident(id);
        if (r != null && !r.getRoomNo().equals("None")) {
            Room rm = searchRoom(r.getRoomNo());
            if (rm != null) {
                rm.removeOccupant();
            }
            for (Assignment a : assignments) {
                if (a.getResidentId().equalsIgnoreCase(id) && a.isActive()) {
                    a.checkOut();
                }
            }
            r.checkOut();
            return true;
        }
        return false;
    }

    // transferResident method
    public boolean transferResident(String id, String newRoomNo) {
        Resident r = searchResident(id);
        Room newRoom = searchRoom(newRoomNo);

        if (r != null && newRoom != null && newRoom.hasVacancy()) {
            if (!r.getRoomNo().equals("None")) {
                checkOut(id);
            }
            return assignRoom(id, newRoomNo);
        }
        return false;
    }
    private Resident findResident(String idOrName) {
        for (Resident r : residents) {
            if (r.getId().equalsIgnoreCase(idOrName) || r.getName().equalsIgnoreCase(idOrName)) {
                return r;
            }
        }
        return null;
    }
}
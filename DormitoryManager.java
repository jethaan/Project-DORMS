// Methods status:
/* ----------------
addResident() - DONE
removeResident() - DONE
searchResidentId() - DONE
updateResidentId()
addRoom()
removeRoom()
searchRoom()
updateRoom()
checkRoomAvailability()
displayVacantRooms()
displayOccupiedRooms()
calculateRent()
recordPayment() - DONE
viewPaymentHistory() - DONE
assignRoom()
checkOut()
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


    // addRoom method


    // removeRoom method


    // searchRoom method


    // updateRoom method


    // checkRoomAvailability method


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


    // checkOut method


    // transferResident method

    
}

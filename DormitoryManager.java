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


    // addRoom method


    // removeRoom method


    // searchRoom method


    // updateRoom method


    // checkRoomAvailability method


    // displayVacantRooms method


    // displayOccupiedRooms method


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

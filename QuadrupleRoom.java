// --- this class will inherit from Room.java
public class QuadrupleRoom extends Room {
    public QuadrupleRoom(String roomNo, double rate, int initialOccupants){
        super(roomNo, 4, rate, initialOccupants);
    }
    @Override 
    public double computeCharge(Resident r){
        return applyDiscount(r, getRate());
    }
}

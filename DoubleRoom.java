// --- this class will inherit from Room.java
public class DoubleRoom extends Room {
    public DoubleRoom(String roomNo, double rate, int initialOccupants){
        super(roomNo, 2, rate, initialOccupants);
    }
    @Override 
    public double computeCharge(Resident r){
        return applyDiscount(r, getRate());
    }
}

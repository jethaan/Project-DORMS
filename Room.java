// --- parent class for two types of room: single and double or double and four person per room
public abstract class Room implements Chargeable{
    private String roomNo;
    private int capacity;
    private int occupantCount;
    private int vacantBeds;
    private double rate;
    protected double STUDENT_DISCOUNT = 0.15; // 15% student discount?? or 5% lang?
    public Room(String roomNo, int capacity, int occupantCount, int vacantBeds, double rate){
        this.roomNo = roomNo;
        this.capacity = capacity;
        this.occupantCount = occupantCount;
        this.vacantBeds = vacantBeds;
        this.rate = rate;
        calculateVacantBeds();
    }
    public String getRoomNo(){
        return roomNo;
    }
    public int getCapacity(){
        return capacity;
    }
    public int getOccupantCount(){
        return occupantCount;
    }
    public int getVacantBeds(){
        return vacantBeds;
    }
    public double getRate(){
        return rate;
    }
    // this method updates and returns the number of vacant beds
    public final int calculateVacantBeds(){
        this.vacantBeds = Math.max(0, this.capacity - this.occupantCount); // this will return which number is larger between 0 and the formula 
        return this.vacantBeds;
    }
    public boolean hasVacancy(){
        return vacantBeds > 0;
    }
    public boolean isVacant(){
        return occupantCount < capacity;
    }
    public boolean isOccupied(){
        return occupantCount > 0;
    }
    public void addOccupant(){
        if(hasVacancy()){
            occupantCount++;
            calculateVacantBeds();
        }
    }
    public void removeOccupant(){
        if (occupantCount > 0){
            occupantCount--;
            calculateVacantBeds();
        }
    }
    public void updateRoom(int capacity, int vacantBeds, int occupantCount){
        this.capacity = capacity;
        this.vacantBeds = vacantBeds;
        this.occupantCount = occupantCount;
    }
    @Override 
    public abstract double computeCharge(Resident r);

    @Override 
    public String toString() {
        return getClass().getSimpleName() 
            + " [" + roomNo + "] | Capacity: " + capacity
            + " | Occupants: " + occupantCount 
            + " | Vacant: " + vacantBeds
            + " | Rate: " + rate;
    }
}

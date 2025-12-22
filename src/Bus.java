public class Bus extends Vehicle {
    private int capacity;
    private int currentPassengers;

    public Bus(int id, String routeName, int capacity) {
        super(id, routeName);
        this.capacity = capacity;
        this.currentPassengers = 0;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentPassengers() {
        return currentPassengers;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean boardPassenger() {
        if (currentPassengers < capacity) {
            currentPassengers++;
            return true;
        }
        return false;
    }

    public boolean exitPassenger() {
        if (currentPassengers > 0) {
            currentPassengers--;
            return true;
        } else {
            System.out.println("Bus " + " is already empty");
            return false;
        }
    }

    @Override
    public String getType() {
        return "Bus";
    }

    @Override
    public String toString() {
        return "Bus{id=" + getId() +
                ", routeName='" + getRouteName() + '\'' +
                ", capacity=" + capacity +
                ", currentPassengers=" + currentPassengers;
    }
}

public class Bus {
    private int busId;
    private String routeName;
    private int capacity;
    private int currentPassengers;

    public Bus(int busId, String routeName, int capacity) {
        this.busId = busId;
        this.routeName = routeName;
        this.capacity = capacity;
        this.currentPassengers = 0;
    }

    public int getBusId() {
        return busId;
    }

    public String getRouteName() {
        return routeName;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentPassengers() {
        return currentPassengers;
    }

    public void setBusId(int busId) {
        this.busId = busId;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setCurrentPassengers(int currentPassengers) {
        this.currentPassengers = currentPassengers;
    }

    public boolean boardPassenger() {
        if (currentPassengers < capacity) {
            currentPassengers++;
            return true;
        } else {
            System.out.println("Bus " + busId + " is full");
            return false;
        }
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
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bus)) {
            return false;
        }
        Bus bus = (Bus) obj;
        return this.busId == bus.busId;
    }

    @Override
    public String toString() {
        return "Bus{" +
                "busId='" + busId + '\'' +
                ", routeName='" + routeName + '\'' +
                ", capacity=" + capacity +
                ", currentPassengers=" + currentPassengers +
                '}';
    }
}

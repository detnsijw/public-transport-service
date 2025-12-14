public class Passenger {
    private String name;
    private int cardId;
    private double balance;

    public Passenger(String name, int cardId, double balance) {
        this.name = name;
        this.cardId = cardId;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public int getCardId() {
        return cardId;
    }

    public double getBalance() {
        return balance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCardId(int cardId) {
        this.cardId = cardId;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void turnUp(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println(name + " tried to turn up his balance with zero or negative amount!");
        }
    }

    public boolean payFare(double fare) {
        if (fare <= balance) {
            balance -= fare;
            return true;
        } else {
            System.out.println(name + " does not have enough balance!");
            return false;
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Passenger)) {
            return false;
        }
        Passenger passenger = (Passenger) obj;
        return this.cardId == passenger.cardId;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "name='" + name + '\'' +
                ", cardId='" + cardId + '\'' +
                ", balance=" + balance +
                '}';
    }
}

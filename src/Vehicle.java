import java.util.Objects;

public abstract class Vehicle {
    private int id;
    private String routeName;

    protected Vehicle(int id, String routeName) {
        this.id = id;
        this.routeName = routeName;
    }

    public int getId() {
        return id;
    }
    public String getRouteName() {
        return routeName;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return getType() + "{id=" + id
                + ", routeName='"
                + routeName + "'}";
    }

    // Считаем, что уникальность Vehicle = по id
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vehicle)){
            return false;
        }
        Vehicle vehicle = (Vehicle) o;
        return id == vehicle.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

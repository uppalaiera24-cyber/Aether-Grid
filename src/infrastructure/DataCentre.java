
package infrastructure;

public class DataCentre {

    private int dataCentreId;
    private String name;
    private String location;
    private String status;

    // Default constructor
    public DataCentre() {
    }

    // Parameterized constructor
    public DataCentre(int dataCentreId, String name,
                      String location, String status) {

        this.dataCentreId = dataCentreId;
        this.name = name;
        this.location = location;
        this.status = status;
    }

    // Getters and Setters

    public int getDataCentreId() {
        return dataCentreId;
    }

    public void setDataCentreId(int dataCentreId) {
        this.dataCentreId = dataCentreId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Display data centre details
    public void displayDetails() {

        System.out.println("Data Centre ID: " + dataCentreId);
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Status: " + status);
    }
}

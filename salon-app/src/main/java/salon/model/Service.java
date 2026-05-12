package salon.model;

public class Service {

    private int    serviceId;
    private String serviceName;
    private int    servicePrice;
    private int    serviceDuration;  
    private String serviceDescription;

    public Service() {}

    public Service(int serviceId, String serviceName,
                   int servicePrice, int serviceDuration,
                   String serviceDescription) {
        this.serviceId          = serviceId;
        this.serviceName        = serviceName;
        this.servicePrice       = servicePrice;
        this.serviceDuration    = serviceDuration;
        this.serviceDescription = serviceDescription;
    }

    public String getServiceDetails() {
        return  "Service ID   : " + serviceId          + "\n" +
                "Name         : " + serviceName        + "\n" +
                "Price        : ₹" + servicePrice      + "\n" +
                "Duration     : " + serviceDuration + " mins\n" +
                "Description  : " + serviceDescription;
    }

    public void updateService(String newName, int newPrice,
                              int newDuration, String newDescription) {
        if (newName != null && !newName.isEmpty())       this.serviceName = newName;
        if (newPrice > 0)                               this.servicePrice = newPrice;
        if (newDuration > 0)                            this.serviceDuration = newDuration;
        if (newDescription != null && !newDescription.isEmpty()) this.serviceDescription = newDescription;
        System.out.println("Service ID " + serviceId + " updated.");
    }

    public void displayService() {
        System.out.println("----------------------------");
        System.out.println(getServiceDetails());
    }

    public int    getServiceId()                 { return serviceId; }
    public void   setServiceId(int serviceId)    { this.serviceId = serviceId; }

    public String getServiceName()               { return serviceName; }
    public void   setServiceName(String serviceName) { this.serviceName = serviceName; }

    public int    getServicePrice()              { return servicePrice; }
    public void   setServicePrice(int servicePrice) { this.servicePrice = servicePrice; }

    public int    getServiceDuration()           { return serviceDuration; }
    public void   setServiceDuration(int serviceDuration) { this.serviceDuration = serviceDuration; }

    public String getServiceDescription()        { return serviceDescription; }
    public void   setServiceDescription(String desc) { this.serviceDescription = desc; }

    @Override
    public String toString() {
        return serviceName + " (₹" + servicePrice + ")";
    }
}
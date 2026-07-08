package CollectionFramework.MapInterface;
/*Garbage Collection is the process by which JVM automatically removes objects from memory that are no longer reachable, freeing heap space.
  * You don’t delete objects manually in Java
  * JVM decides when and what to clean up
  */

public class GarbageC {
    public static void main(String[] args) {

        Phone phone = new Phone("Apple", "16 pro max");
        System.out.println(phone);
        phone = null;

        // Request JVM to run GC
        System.gc();
        System.out.println(phone);
    }
}



class Phone{
    String brand;
    String model;

    public String getBrand() {
        return brand;
    }



    public String getModel() {
        return model;
    }

    public  Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Phone{");
        sb.append("brand='").append(brand).append('\'');
        sb.append(", model='").append(model).append('\'');
        sb.append('}');
        return sb.toString();
    }
}

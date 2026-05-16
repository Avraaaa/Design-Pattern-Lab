public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("John", "Doe", "john.doe@example.com");
        System.out.println("Customer Full Name: " + customer.getFullName());
        System.out.println("Customer Email: " + customer.getEmail());
    }
}
package Praktikum14;

import java.util.ArrayList;

public class DemoArrayList17 {
    public static void main(String[] args) {

        ArrayList<Customer17> customers = new ArrayList<>();

        ArrayList<Customer17> newCustomers = new ArrayList<>();

        newCustomers.add(new Customer17(201, "Della"));
        newCustomers.add(new Customer17(202, "Victor"));
        newCustomers.add(new Customer17(203, "Sarah"));

        customers.addAll(newCustomers);

        System.out.println(customers);

        Customer17 customer1 = new Customer17(1, "Zakia");
        Customer17 customer2 = new Customer17(5, "Budi");

        customers.add(customer1);
        customers.add(customer2);

        customers.add(new Customer17(4, "Cica"));

        customers.add(2, new Customer17(100, "Rosa"));

        System.out.println(customers.indexOf(customer2));

        Customer17 customer = customers.get(1);
        System.out.println(customer.name);
        customer.name = "Budi Utomo";

        for (Customer17 cust : customers) {
            System.out.println(cust.toString());
        }
    }
}
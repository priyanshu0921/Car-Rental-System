import java.util.*;

class Car {
    private int id;
    private String brand;
    private String model;
    private boolean isRented;

    public Car(int id, String brand, String model) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.isRented = false;
    }

    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public boolean isRented() { return isRented; }
    public void setRented(boolean rented) { isRented = rented; }

    @Override
    public String toString() {
        return id + ": " + brand + " " + model + " (" + (isRented ? "Rented" : "Available") + ")";
    }
}

class Customer {
    private int id;
    private String name;
    private String phone;

    public Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return id + ": " + name + " (" + phone + ")";
    }
}

class Rental {
    private int rentalId;
    private Car car;
    private Customer customer;
    private Date rentDate;
    private Date returnDate;

    public Rental(int rentalId, Car car, Customer customer, Date rentDate) {
        this.rentalId = rentalId;
        this.car = car;
        this.customer = customer;
        this.rentDate = rentDate;
        this.returnDate = null;
    }

    public int getRentalId() { return rentalId; }
    public Car getCar() { return car; }
    public Customer getCustomer() { return customer; }
    public Date getRentDate() { return rentDate; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date date) { this.returnDate = date; }

    @Override
    public String toString() {
        return "Rental " + rentalId + ": Car[" + car + "], Customer[" + customer + "], Rented: " + rentDate +
                (returnDate != null ? ", Returned: " + returnDate : ", Not Returned");
    }
}

class CarRentalSystem {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private int carIdCounter = 1;
    private int customerIdCounter = 1;
    private int rentalIdCounter = 1;

    // Car management
    public void addCar(String brand, String model) {
        cars.add(new Car(carIdCounter++, brand, model));
        System.out.println("Car added.");
    }

    public void listCars() {
        if (cars.isEmpty()) {
            System.out.println("No cars available.");
            return;
        }
        for (Car car : cars) System.out.println(car);
    }

    public Car findCar(int id) {
        for (Car car : cars) if (car.getId() == id) return car;
        return null;
    }

    public void updateCar(int id, String brand, String model) {
        Car car = findCar(id);
        if (car != null) {
            cars.set(cars.indexOf(car), new Car(id, brand, model));
            System.out.println("Car updated.");
        } else {
            System.out.println("Car not found.");
        }
    }

    public void deleteCar(int id) {
        Car car = findCar(id);
        if (car != null) {
            cars.remove(car);
            System.out.println("Car deleted.");
        } else {
            System.out.println("Car not found.");
        }
    }

    // Customer management
    public void addCustomer(String name, String phone) {
        customers.add(new Customer(customerIdCounter++, name, phone));
        System.out.println("Customer registered.");
    }

    public void listCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }
        for (Customer c : customers) System.out.println(c);
    }

    public Customer findCustomer(int id) {
        for (Customer c : customers) if (c.getId() == id) return c;
        return null;
    }

    // Rental management
    public void rentCar(int carId, int customerId) {
        Car car = findCar(carId);
        Customer customer = findCustomer(customerId);
        if (car == null || customer == null) {
            System.out.println("Car or customer not found.");
            return;
        }
        if (car.isRented()) {
            System.out.println("Car is already rented.");
            return;
        }
        car.setRented(true);
        rentals.add(new Rental(rentalIdCounter++, car, customer, new Date()));
        System.out.println("Car rented successfully.");
    }

    public void returnCar(int rentalId) {
        for (Rental rental : rentals) {
            if (rental.getRentalId() == rentalId && rental.getReturnDate() == null) {
                rental.setReturnDate(new Date());
                rental.getCar().setRented(false);
                System.out.println("Car returned successfully.");
                return;
            }
        }
        System.out.println("Rental not found or already returned.");
    }

    public void listRentals() {
        if (rentals.isEmpty()) {
            System.out.println("No rentals found.");
            return;
        }
        for (Rental r : rentals) System.out.println(r);
    }
}

public class CarRentalSystemApp {
    public static void main(String[] args) {
        CarRentalSystem system = new CarRentalSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Car Rental System ---");
            System.out.println("1. Add Car");
            System.out.println("2. List Cars");
            System.out.println("3. Update Car");
            System.out.println("4. Delete Car");
            System.out.println("5. Register Customer");
            System.out.println("6. List Customers");
            System.out.println("7. Rent Car");
            System.out.println("8. Return Car");
            System.out.println("9. List Rentals");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Brand: ");
                    String brand = sc.nextLine();
                    System.out.print("Model: ");
                    String model = sc.nextLine();
                    system.addCar(brand, model);
                    break;
                case "2":
                    system.listCars();
                    break;
                case "3":
                    System.out.print("Car ID to update: ");
                    int upId = Integer.parseInt(sc.nextLine());
                    System.out.print("New Brand: ");
                    String upBrand = sc.nextLine();
                    System.out.print("New Model: ");
                    String upModel = sc.nextLine();
                    system.updateCar(upId, upBrand, upModel);
                    break;
                case "4":
                    System.out.print("Car ID to delete: ");
                    int delId = Integer.parseInt(sc.nextLine());
                    system.deleteCar(delId);
                    break;
                case "5":
                    System.out.print("Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    system.addCustomer(name, phone);
                    break;
                case "6":
                    system.listCustomers();
                    break;
                case "7":
                    System.out.print("Car ID to rent: ");
                    int carId = Integer.parseInt(sc.nextLine());
                    System.out.print("Customer ID: ");
                    int custId = Integer.parseInt(sc.nextLine());
                    system.rentCar(carId, custId);
                    break;
                case "8":
                    System.out.print("Rental ID to return: ");
                    int rentalId = Integer.parseInt(sc.nextLine());
                    system.returnCar(rentalId);
                    break;
                case "9":
                    system.listRentals();
                    break;
                case "0":
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
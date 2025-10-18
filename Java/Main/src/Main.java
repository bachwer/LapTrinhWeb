import java.util.*;

abstract class Pet {
    private static int idCounter = 0;
    protected int id;
    protected String type;
    protected double price;
    protected boolean isAvailable = true;

    public Pet(String type, double price) {
        this.id = idCounter++;
        this.type = type;
        this.price = price;
    }

    public int getId() { return id; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return isAvailable; }

    public void sell() { isAvailable = false; }
    public void restock() { isAvailable = true; }

    public abstract double calculatePrice(int quantity);
    public abstract String getSpecialCareInstructions();
    public abstract String getOriginInfo();
    public abstract String getCategory();
}

class Dog extends Pet {
    public Dog(String type, double price) { super(type, price); }
    public double calculatePrice(int quantity) { return price * quantity; }
    public String getSpecialCareInstructions() { return "Dắt đi dạo hằng ngày, tiêm phòng định kỳ"; }
    public String getOriginInfo() { return "Chó thuần chủng, trại nhân giống uy tín"; }
    public String getCategory() { return "Dog"; }
}

class Cat extends Pet {
    public Cat(String type, double price) { super(type, price); }
    public double calculatePrice(int quantity) { return price * quantity; }
    public String getSpecialCareInstructions() { return "Dọn khay cát thường xuyên, tiêm phòng định kỳ"; }
    public String getOriginInfo() { return "Mèo nhà lai, thân thiện"; }
    public String getCategory() { return "Cat"; }
}

class Bird extends Pet {
    public Bird(String type, double price) { super(type, price); }
    public double calculatePrice(int quantity) { return price * quantity; }
    public String getSpecialCareInstructions() { return "Cho ăn hạt và trái cây, giữ lồng sạch sẽ"; }
    public String getOriginInfo() { return "Nhập khẩu từ vùng nhiệt đới"; }
    public String getCategory() { return "Bird"; }
}

class Customer {
    private static int idCounter = 0;
    int id;
    String name, email, phone;

    public Customer(String name, String email, String phone) {
        this.id = idCounter++;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getDetails() {
        return "ID: " + id + " | Name: " + name + " | Email: " + email + " | Phone: " + phone;
    }
}

class Sale {
    private static int idCounter = 0;
    int saleId;
    Customer customer;
    Pet pet;
    int quantity;
    double totalPrice;

    public Sale(Customer customer, Pet pet, int quantity) {
        this.saleId = idCounter++;
        this.customer = customer;
        this.pet = pet;
        this.quantity = quantity;
        this.totalPrice = pet.calculatePrice(quantity);
    }

    public String getDetails() {
        return "Sale ID: " + saleId + " | Customer: " + customer.name +
                " | Pet: " + pet.getType() +
                " | Quantity: " + quantity +
                " | Total: " + totalPrice +
                " | Origin: " + pet.getOriginInfo();
    }

    public double getTotalPrice() { return totalPrice; }
    public int getCustomerId() { return customer.getId(); }
}

class PetShop {
    List<Pet> pets = new ArrayList<>();
    List<Customer> customers = new ArrayList<>();
    List<Sale> sales = new ArrayList<>();

    public void addPet(Pet pet) {
        pets.add(pet);
    }

    public Customer addCustomer(String name, String email, String phone) {
        Customer c = new Customer(name, email, phone);
        customers.add(c);
        return c;
    }

    public Sale sellPet(int customerId, int petId, int quantity) {
        Customer c = customers.stream().filter(x -> x.getId() == customerId).findFirst().orElse(null);
        Pet p = pets.stream().filter(x -> x.getId() == petId).findFirst().orElse(null);
        if (c == null || p == null) return null;
        if (!p.isAvailable()) {
            System.out.println("Đã được bán!!");
            return null;
        }
        p.sell();
        Sale s = new Sale(c, p, quantity);
        sales.add(s);
        return s;
    }

    public void restockPet(int petId) {
        Pet p = pets.stream().filter(x -> x.getId() == petId).findFirst().orElse(null);
        if (p == null) return;
        if (p.isAvailable()) {
            System.out.println("Chưa được bán");
            return;
        }
        p.restock();
    }

    public void listAvailablePets() {
        pets.stream().filter(Pet::isAvailable)
                .forEach(p -> System.out.println("ID: " + p.getId() + " | Info: " + p.getOriginInfo()));
    }

    public void listCustomerPurchases(int customerId) {
        sales.stream().filter(s -> s.getCustomerId() == customerId)
                .forEach(s -> System.out.println(s.getDetails()));
    }

    public double calculateTotalRevenue() {
        double total = sales.stream().mapToDouble(Sale::getTotalPrice).sum();
        System.out.println("Tổng Doanh Thu: " + total);
        return total;
    }

    public void getPetTypeCount() {
        Map<String, Long> count = pets.stream().collect(
                java.util.stream.Collectors.groupingBy(Pet::getCategory, java.util.stream.Collectors.counting())
        );
        count.forEach((k, v) -> System.out.println(k + ": " + v));
    }

    public void getPetTypeCountDetails() {
        Map<String, Long> count = pets.stream().collect(
                java.util.stream.Collectors.groupingBy(p -> p.getCategory() + ": " + p.getType(), java.util.stream.Collectors.counting())
        );
        count.forEach((k, v) -> System.out.println(k + ": " + v));
    }

    public void getPetCareInstructionsAndOrigin(int petId) {
        Pet p = pets.stream().filter(x -> x.getId() == petId).findFirst().orElse(null);
        if (p == null) {
            System.out.println("Không tồn tại");
            return;
        }
        System.out.println("Hướng dẫn chăm sóc: " + p.getSpecialCareInstructions());
        System.out.println("Nguồn gốc: " + p.getOriginInfo());
    }

    public void findAllById(String entity, int id) {
        switch (entity) {
            case "customer" -> {
                Customer c = customers.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
                if (c == null) System.out.println("Không tìm thấy Customer");
                else System.out.println(c.getDetails());
            }
            case "pet" -> {
                Pet p = pets.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
                if (p == null) System.out.println("Không tìm thấy Pet");
                else System.out.println("ID: " + p.getId() + " | Type: " + p.getType() + " | Price: " + p.getPrice() + " | Available: " + p.isAvailable() + " | Origin: " + p.getOriginInfo());
            }
            case "sale" -> {
                Sale s = sales.stream().filter(x -> x.saleId == id).findFirst().orElse(null);
                if (s == null) System.out.println("Không tìm thấy Sale");
                else System.out.println(s.getDetails());
            }
        }
    }

    public void showAllID(String entity) {
        switch (entity) {
            case "customer" -> customers.forEach(c -> System.out.println(c.getDetails()));
            case "pet" -> pets.forEach(p -> System.out.println("ID: " + p.getId() + " | Type: " + p.getType() + " | Price: " + p.getPrice() + " | Available: " + p.isAvailable() + " | Origin: " + p.getOriginInfo()));
            case "sale" -> sales.forEach(s -> System.out.println(s.getDetails()));
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PetShop shop = new PetShop();
        boolean running = true;

        while (running) {
            System.out.println("""
            1. Thêm khách hàng mới
            2. Thêm thú cưng mới
            3. Bán thú cưng
            4. Nhập lại hàng
            5. Hiển thị danh sách thú còn hàng
            6. Hiển thị danh sách giao dịch của một khách hàng
            7. Tính và hiển thị tổng doanh thu
            8. Đếm số lượng từng loại thú
            9. Tìm kiếm và hiển thị thông tin bằng mã định danh
            10. Hiển thị hướng dẫn chăm sóc và nguồn gốc thú
            11. Show ALL thông tin
            12. Thoát chương trình
            """);

            System.out.print("Nhập lựa chọn: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Tên: "); String name = sc.nextLine();
                    System.out.print("Email: "); String email = sc.nextLine();
                    System.out.print("Phone: "); String phone = sc.nextLine();
                    shop.addCustomer(name, email, phone);
                    System.out.println("Add Success !!");
                }
                case 2 -> {
                    System.out.println("1. Dog 2. Cat 3. Bird");
                    int t = sc.nextInt(); sc.nextLine();
                    System.out.print("Loài: "); String type = sc.nextLine();
                    System.out.print("Giá: "); double price = sc.nextDouble();
                    Pet p = (t==1)? new Dog(type, price) : (t==2)? new Cat(type, price) : new Bird(type, price);
                    shop.addPet(p);
                    System.out.println("Add Success !!");
                }
                case 3 -> {
                    System.out.print("ID Khách: "); int cid = sc.nextInt();
                    System.out.print("ID Pet: "); int pid = sc.nextInt();
                    System.out.print("Số lượng: "); int q = sc.nextInt();
                    Sale s = shop.sellPet(cid, pid, q);
                    System.out.println((s != null)? "Bán thành công: "+s.getDetails() : "Error");
                }
                case 4 -> {
                    System.out.print("Nhập ID Pet: "); int pid = sc.nextInt();
                    shop.restockPet(pid);
                }
                case 5 -> shop.listAvailablePets();
                case 6 -> {
                    System.out.print("ID Khách: "); int cid = sc.nextInt();
                    shop.listCustomerPurchases(cid);
                }
                case 7 -> shop.calculateTotalRevenue();
                case 8 -> {
                    System.out.println("1. Xem số lượng theo loại");
                    System.out.println("2. Xem chi tiết từng loại");
                    int t = sc.nextInt();
                    if (t==1) shop.getPetTypeCount();
                    else if (t==2) shop.getPetTypeCountDetails();
                    else System.out.println("Invalid");
                }
                case 9 -> {
                    System.out.println("1. Customer 2. Pet 3. Sale");
                    int t = sc.nextInt();
                    System.out.print("Nhập ID: "); int id = sc.nextInt();
                    if (t==1) shop.findAllById("customer", id);
                    else if (t==2) shop.findAllById("pet", id);
                    else if (t==3) shop.findAllById("sale", id);
                }
                case 10 -> {
                    System.out.print("Nhập ID Pet: "); int pid = sc.nextInt();
                    shop.getPetCareInstructionsAndOrigin(pid);
                }
                case 11 -> {
                    System.out.println("1. Customer 2. Pet 3. Sale");
                    int t = sc.nextInt();
                    if (t==1) shop.showAllID("customer");
                    else if (t==2) shop.showAllID("pet");
                    else if (t==3) shop.showAllID("sale");
                }
                case 12 -> running = false;
            }
        }
    }
}
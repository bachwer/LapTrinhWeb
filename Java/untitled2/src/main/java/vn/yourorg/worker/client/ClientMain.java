package vn.yourorg.worker.client;

import vn.yourorg.worker.common.model.Worker;
import vn.yourorg.worker.common.service.WorkerService;

import java.rmi.Naming;
import java.util.List;
import java.util.Scanner;

public class ClientMain {
    public static void main(String[] args) {
        try {
            WorkerService service = (WorkerService) Naming.lookup("rmi://localhost:1099/WorkerService");
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n===== WORKER MANAGEMENT MENU =====");
                System.out.println("1. Add worker");
                System.out.println("2. Find workers");
                System.out.println("3. Update worker");
                System.out.println("4. Delete worker");
                System.out.println("5. Exit");
                System.out.print("Choose: ");
                int ch = sc.nextInt(); sc.nextLine();

                if (ch == 1) {
                    Worker w = new Worker();
                    System.out.print("Full name: "); w.setFullName(sc.nextLine());
                    System.out.print("Year of birth: "); w.setYob(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Province code: "); w.setProvinceCode(sc.nextLine());
                    System.out.print("Salary: "); w.setSalary(sc.nextDouble());
                    Long id = service.addWorker(w);
                    System.out.println("✅ Added worker ID: " + id);

                } else if (ch == 2) {
                    List<Worker> list = service.findWorkers(null, null, null, null, null);
                    list.forEach(System.out::println);

                } else if (ch == 3) {
                    System.out.print("Enter worker ID to update: ");
                    long id = sc.nextLong(); sc.nextLine();
                    Worker w = new Worker();
                    w.setId(id);
                    System.out.print("New full name: "); w.setFullName(sc.nextLine());
                    System.out.print("New yob: "); w.setYob(sc.nextInt()); sc.nextLine();
                    System.out.print("New province code: "); w.setProvinceCode(sc.nextLine());
                    System.out.print("New salary: "); w.setSalary(sc.nextDouble());
                    System.out.println(service.updateWorker(w) ? "✅ Updated" : "❌ Not found");

                } else if (ch == 4) {
                    System.out.print("Enter worker ID to delete: ");
                    long id = sc.nextLong();
                    System.out.println(service.deleteWorker(id) ? "✅ Deleted" : "❌ Not found");

                } else break;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



//# 1️⃣ Mở terminal tại thư mục dự án
//cd /Users/macbook/Documents/Java/untitled2
//
//# 2️⃣ Chạy server trước
//mvn exec:java -Dexec.mainClass="vn.yourorg.worker.server.ServerMain"
//
//        # (để terminal này mở nguyên)
//
//        # 3️⃣ Mở terminal mới
//cd /Users/macbook/Documents/Java/untitled2
//
//# 4️⃣ Chạy client
//mvn exec:java -Dexec.mainClass="vn.yourorg.worker.client.ClientMain"
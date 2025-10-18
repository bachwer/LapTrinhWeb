package vn.yourorg.worker.server;

import vn.yourorg.worker.common.service.WorkerService;
import vn.yourorg.worker.server.service.impl.WorkerServiceImpl;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class ServerMain {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            System.out.println("✅ RMI Registry created on port 1099");

            WorkerService service = new WorkerServiceImpl();
            Naming.rebind("rmi://localhost:1099/WorkerService", service);
            System.out.println("✅ RMI Server started at rmi://localhost:1099/WorkerService");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
package service;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class ServeurRMI {

    public static void main(String[] args) {
        try {
            // Start RMI Registry
            LocateRegistry.createRegistry(1100);

            // Create remote object
            BanqueServiceImpl objDistant = new BanqueServiceImpl();

            // Bind object
            Naming.rebind("rmi://localhost:1100/BK", objDistant);

            System.out.println("SERVER IS RUNNING...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

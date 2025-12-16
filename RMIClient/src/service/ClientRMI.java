package service;

import java.rmi.Naming;

public class ClientRMI {

    public static void main(String[] args) {
        try {
            // Get remote object
            EBanqueRemote stub =
                    (EBanqueRemote) Naming.lookup("rmi://localhost:1100/BK");

            // Call remote methods
            System.out.println("Result = " + stub.conversion(1000));
            System.out.println("Server Date = " + stub.GetServeurDate());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

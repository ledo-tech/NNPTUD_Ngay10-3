
package RMIATM;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            ATMImpl atm = new ATMImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("ATMService", atm);
            System.out.println("Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


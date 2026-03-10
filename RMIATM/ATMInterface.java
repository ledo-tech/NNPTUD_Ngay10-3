
package RMIATM;
import java.rmi.*;
import java.util.List;

public interface ATMInterface extends Remote {

    boolean addUser(String name, String id, String password, double balance, double interest) throws RemoteException;
    boolean login(String name, String password) throws RemoteException;
    boolean deposit(String name, String password, double amount) throws RemoteException;
    boolean withdraw(String name, String password, double amount) throws RemoteException;
    double checkBalance(String name, String password) throws RemoteException;
    List<String> getTransactions(String name, String password) throws RemoteException;
    
}

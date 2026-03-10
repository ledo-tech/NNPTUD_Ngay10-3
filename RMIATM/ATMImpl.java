package RMIATM;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.List;
import models.User;

public class ATMImpl extends UnicastRemoteObject implements ATMInterface {
    private UserDAO userDAO = new UserDAO();

    public ATMImpl() throws RemoteException {
        super();
    }

    @Override
    public boolean addUser(String name, String id, String password, double balance, double interest) throws RemoteException {
        User user = new User(name, id, password, balance, interest);
        return userDAO.addUser(user);
    }

    @Override
    public boolean login(String name, String password) throws RemoteException {
        return userDAO.findUser(name, password) != null;
    }

    @Override
    public boolean deposit(String name, String password, double amount) throws RemoteException {
        User u = userDAO.findUser(name, password);
        if (u == null) return false;
        double newBalance = u.getBalance() + amount;
        u.addTransaction("Gửi tiền: +" + amount);
        return userDAO.updateBalance(u.getId(), newBalance);
    }

    @Override
    public boolean withdraw(String name, String password, double amount) throws RemoteException {
        User u = userDAO.findUser(name, password);
        if (u == null || u.getBalance() < amount) return false;
        double newBalance = u.getBalance() - amount;
        u.addTransaction("Rút tiền: -" + amount);
        return userDAO.updateBalance(u.getId(), newBalance);
    }

    @Override
    public double checkBalance(String name, String password) throws RemoteException {
        User u = userDAO.findUser(name, password);
        return (u != null) ? u.getBalance() : -1;
    }

    @Override
    public List<String> getTransactions(String name, String password) throws RemoteException {
        User u = userDAO.findUser(name, password);
        return (u != null) ? u.getTransactions() : null;
    }
}

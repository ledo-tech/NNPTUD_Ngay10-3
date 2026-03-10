package RMIATM;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            ATMInterface atm = (ATMInterface) registry.lookup("ATMService");

            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.println("\n===== ATM Client =====");
                System.out.println("1. Dang ky tai khoan");
                System.out.println("2. Dang nhap");
                System.out.println("3. Thoat");
                System.out.print("Chon: ");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Ten: ");
                    String name = sc.nextLine();
                    System.out.print("CMND/CCCD: ");
                    String id = sc.nextLine();
                    System.out.print("Mat khau: ");
                    String pass = sc.nextLine();
                    atm.addUser(name, id, pass, 0, 0.03);
                    System.out.println("Dang ky thanh cong!");
                } 
                else if (choice == 2) {
                    System.out.print("Ten: ");
                    String name = sc.nextLine();
                    System.out.print("Mat khau: ");
                    String pass = sc.nextLine();

                    if (atm.login(name, pass)) {
                        System.out.println("Dang nhap thanh cong!");

                        while (true) {
                            System.out.println("\n--- Menu giao dich ---");
                            System.out.println("1. Gui tien");
                            System.out.println("2. Rut tien");
                            System.out.println("3. Xem so du");
                            System.out.println("4. Xem lich su giao dich");
                            System.out.println("5. Dang xuat");
                            System.out.print("Chon: ");
                            int ch = sc.nextInt();
                            sc.nextLine();

                            switch (ch) {
                                case 1 -> {
                                    System.out.print("So tien gui: ");
                                    double amt = sc.nextDouble();
                                    sc.nextLine();
                                    if (atm.deposit(name, pass, amt))
                                        System.out.println("Gui tien thanh cong!");
                                    else
                                        System.out.println("Loi gui tien!");
                                }
                                case 2 -> {
                                    System.out.print("So tien rut: ");
                                    double amt = sc.nextDouble();
                                    sc.nextLine();
                                    if (atm.withdraw(name, pass, amt))
                                        System.out.println("Rut tien thanh cong!");
                                    else
                                        System.out.println("Khong du tien!");
                                }
                                case 3 -> {
                                    double bal = atm.checkBalance(name, pass);
                                    System.out.println("So du hien tai: " + bal);
                                }
                                case 4 -> {
                                    var list = atm.getTransactions(name, pass);
                                    if (list != null && !list.isEmpty()) {
                                        System.out.println("Lich su giao dich:");
                                        list.forEach(System.out::println);
                                    } else {
                                        System.out.println("Khong co giao dich nao!");
                                    }
                                }
                                case 5 -> {
                                    System.out.println("Dang xuat...");
                                    break;
                                }
                                default -> System.out.println("Lua chon khong hop le!");
                            }

                            if (ch == 5) break;
                        }
                    } else {
                        System.out.println("Sai ten hoac mat khau!");
                    }
                } 
                else if (choice == 3) {
                    System.out.println("Tam biet!");
                    break;
                } 
                else {
                    System.out.println("Lua chon khong hop le!");
                }
            }

            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

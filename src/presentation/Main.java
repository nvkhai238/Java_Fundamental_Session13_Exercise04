package presentation;

import business.OrderManager;
import model.Order;
import java.util.Scanner;

public class Main {
    public static void main(String[] argument) {
        OrderManager manager = new OrderManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("******************* MENU QUAN LY DIEM DANH *******************");
            System.out.println("1. Them don hang");
            System.out.println("2. Sua don hang");
            System.out.println("3. Xoa don hang");
            System.out.println("4. Hien thi danh sach don hang");
            System.out.println("5. Thoat");
            System.out.print("Lua chon cua ban: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhap id don hang :\n");
                    int idAdd = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhap ten khach hang:\n");
                    String nameAdd = sc.nextLine();

                    manager.add(new Order(idAdd, nameAdd));
                    System.out.println("Don hang da duoc them thanh cong.\n");
                    break;

                case 2:
                    manager.display();
                    System.out.print("Nhap id don hang can sua:\n");
                    int idUpdate = Integer.parseInt(sc.nextLine());

                    if (manager.exists(idUpdate)) {
                        System.out.print("Nhap ten moi khach hang:\n");
                        String nameUpdate = sc.nextLine();
                        manager.update(idUpdate, new Order(idUpdate, nameUpdate));
                        System.out.println("Don hang da duoc sua thanh cong.\n");
                    } else {
                        System.out.println("Khong tim thay don hang.\n");
                    }
                    break;

                case 3:
                    manager.display();
                    System.out.print("Nhap id don hang can xoa:\n");
                    int idDelete = Integer.parseInt(sc.nextLine());

                    if (manager.exists(idDelete)) {
                        manager.delete(idDelete);
                        System.out.println("Da xoa thanh cong don hang !\n");
                    } else {
                        System.out.println("Khong tim thay don hang.\n");
                    }
                    break;

                case 4:
                    manager.display();
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Tam biet!");
                    return;

                default:
                    System.out.println("Lua chon khong hop le.\n");
            }
        }
    }
}
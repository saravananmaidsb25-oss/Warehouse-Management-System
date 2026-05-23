package WareHouse;
import java.util.*;

public class Main {

	public static void main(String[] args) {
		WarehouseAVL t = new WarehouseAVL();
		Scanner s = new Scanner(System.in);
		int ch;
		do {
			System.out.println("\n------ WAREHOUSE MENU-----");
			System.out.println("1. Add Item");
			System.out.println("2. Display All Items");
			System.out.println("3. Search Item");
			System.out.println("4. Update Item");
			System.out.println("5. Delete Item");
			System.out.println("6. Low Stock Alert");
			System.out.println("7. Total Inventory Value");
			System.out.println("8. Count of Total Items");
			System.out.println("9. Exit");
			System.out.println("Enter your choice: ");
			ch=s.nextInt();
			switch(ch) {
			case 1:
				System.out.println("Enter the Number of items to be add: ");
				int n=s.nextInt();
				for(int i=0;i<n;i++) {
					
				System.out.print("Enter ID: ");
                int id = s.nextInt();
                s.nextLine();

                System.out.print("Enter Name: ");
                String name = s.nextLine();

                System.out.print("Enter Price: ");
                double price = s.nextDouble();

                System.out.print("Enter Quantity: ");
                int qty = s.nextInt();

                t.root = t.insert(t.root,id,name,price,qty);
				}
                System.out.println("Item Added!");
                
                break;
			case 2:
				System.out.println("Items in Warehouse..");
				t.inorder(t.root);
				break;
			case 3:
				System.out.println("Enter the ID to search: ");
				int sid=s.nextInt();
				Node found = t.search(t.root, sid);
				if(found!=null) {
					System.out.println("Item founded....");
					System.out.println("ID: " + t.root.id);
					System.out.println("Name: " + t.root.name);
					System.out.println("Price: " + t.root.price);
					System.out.println("Quantity: " + t.root.quantity);
				}
				else {
					System.out.println("Item Not Found.....");
				}
				break;
			case 4:
				System.out.print("Enter ID to update: ");
                int uid = s.nextInt();
                s.nextLine();

                System.out.print("Enter New Name: ");
                String Name = s.nextLine();

                System.out.print("Enter New Price: ");
                double Price = s.nextDouble();

                System.out.print("Enter New Quantity: ");
                int Qty = s.nextInt();
                
                t.updateItem(uid,Name,Price,Qty);
                break;
			case 5:
				 System.out.print("Enter ID to delete: ");
                 int did = s.nextInt();

                 t.root = t.delete(t.root,did);
                 System.out.println("Item Deleted!");
                 break;
			case 6:
				System.out.println("Enter limit: ");
				int l=s.nextInt();
				t.lowStockAlert(t.root, l);
				break;
			case 7:
				System.out.print("Total Inventory Value: " + t.totalValue(t.root));
				break;
			case 8:
				System.out.println("Total Items in Warehouse: " + t.totalItems(t.root));
				break;
			case 9:
				System.out.println("Exiting........");
				break;
			default:
				System.out.println("Invalid choice!......");
			}
		}while(ch!=9);		
	}
}

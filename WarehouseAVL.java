package WareHouse;

class Node {
	int id,quantity,height;
	String name;
	double price;
	Node left,right;
	Node(int id,String name, double price, int quantity){
		this.id=id;
		this.name=name;
		this.price=price;
		this.quantity=quantity;
		this.height=1;
	}
}
public class WarehouseAVL {
	Node root;
	int height(Node n) {
		if(n==null) {
			return 0;
		}
		return n.height;
	}
	int Balance(Node n) {
		if(n==null) {
			return 0;
		}
		return height(n.left)-height(n.right);
	}
	Node rightRotate(Node y) {
		Node x=y.left;
		Node t2=x.right;
		x.right=y;
		y.left=t2;
		y.height=1+Math.max(height(y.left),height(y.right));
		x.height=1+Math.max(height(x.left),height(x.right));
		return x;
	}
	Node leftRotate(Node x) {
		Node y=x.right;
		Node t2=y.left;
		y.left=x;
		x.right=t2;
		x.height=1+Math.max(height(x.left),height(x.right));
		y.height=1+Math.max(height(y.left),height(y.right));
		return y;
	}
	Node insert(Node root, int id, String name, double price, int qty) {
		if(root==null) {
			return new Node(id,name,price,qty);
		}
		
		if(id<root.id) {
			root.left=insert(root.left,id,name,price,qty);
		}
		else if(id>root.id) {
			root.right=insert(root.right,id,name,price,qty);
		}
		else {
			return root;
		}
		root.height=1+Math.max(height(root.left),height(root.right));
		int bal=Balance(root);
		if(bal>1 && id<root.left.id) {
			return rightRotate(root);
		}
		if(bal<-1 && id>root.right.id) {
			return leftRotate(root);
		}
		if(bal>1 && id>root.right.id) {
			root.left=leftRotate(root.right);
			return rightRotate(root);
		}
		if(bal<-1 && id<root.left.id) {
			root.right=rightRotate(root.right);
			return leftRotate(root);
		}
		return root;
	}
	Node search(Node root,int key) {
		if(root==null || root.id==key) {
			return root;
		}
		
		if(key<root.id){
			return search(root.left,key);
		}
		else {
			return search(root.right,key);
		}
	}
	void updateItem(int id,String name,double price,int qty) {
		Node item = search(root,id);
		if(item!=null) {
			item.name=name;
			item.price=price;
			item.quantity=qty;
			System.out.println("Item Updated....");
		}
		else {
			System.out.println("Item Not Found...");
		}
	}
	Node minValueNode(Node node) {
		Node temp = node;
		while(temp.left!=null) {
			temp=temp.left;
		}
		return temp;
	}
	Node delete(Node root,int id) {
		if(root==null) {
			return root;
		}
		
		if(id<root.id) {
			root.left=delete(root.left,id);
		}
		else if(id>root.id) {
			root.right=delete(root.right,id);
		}
		else {
			if((root.left==null) || (root.right==null)) {
				Node temp;
				if(root.left!=null) {
					temp=root.left;
				}
				else {
					temp=root.right;
				}
				
				if(temp==null) {
					root=null;
				}
				else {
					root=temp;
				}
			}
			else {
				Node temp=minValueNode(root.right);
				root.id=temp.id;
				root.right=delete(root.right,temp.id);
			}
		}
		if(root==null) {
			return root;
		}
		
		root.height=Math.max(height(root.left),height(root.right))+1;
		int bal = Balance(root);
		
		if(bal>1 && Balance(root.left) >=0) {
			return rightRotate(root);
		}
		if(bal>1 && Balance(root.left)<0) {
			root.left=leftRotate(root.left);
			return rightRotate(root);
		}
		if(bal<-1 && Balance(root.right)<=0) {
			return leftRotate(root);
		}
		if(bal<-1 && Balance(root.right)>0) {
			root.right=rightRotate(root.right);
			return leftRotate(root);
		}
		return root;
	}
	double totalValue(Node root) {
		if(root==null) {
			return 0;
		}
		double tot=root.price*root.quantity;
		double left_tot=totalValue(root.left);
		double right_tot=totalValue(root.right);
		return tot+left_tot+right_tot;
	}
	int totalItems(Node root) {
		if(root==null) {
			return 0;
		}
		return 1+totalItems(root.left)+totalItems(root.right);
	}
	void lowStockAlert(Node root, int lim) {
		if(root==null) {
			return;
		}
		lowStockAlert(root.left,lim);
		if(root.quantity<lim) {
			System.out.println("ID: " + root.id);
			System.out.println("Name: " + root.name);
			System.out.println("Price: " + root.price);
			System.out.println("Quantity: " + root.quantity);
		}
		else {
			System.out.println("Not Found.......");
		}
		lowStockAlert(root.right,lim);
	}
	void  inorder(Node root) {
		if(root!=null) {
			inorder(root.left);
			System.out.println("ID: " + root.id);
			System.out.println("Name: " + root.name);
			System.out.println("Price: " + root.price);
			System.out.println("Quantity: " + root.quantity);
			System.out.println();
			inorder(root.right);
		}
	}
	
}

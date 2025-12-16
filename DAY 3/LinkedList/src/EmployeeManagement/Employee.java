package EmployeeManagement;

import java.util.Scanner;

public class Employee {

	class Enode {
		int id;
		String name;
		double salary;
		Enode next;

		Enode(int id, String name, double salary) {
			this.id = id;
			this.name = name;
			this.salary = salary;
			this.next = null;
		}

		void print_enode() {
			System.out.println("ID: " + id + " Name: " + name + " Salary: " + salary);
		}
	}

	Enode root;

	void addEmployee(int id, String name, double salary) {
		Enode m = new Enode(id, name, salary);

		if (root == null) {
			root = m;
		} else {
			Enode t = root;
			while (t.next != null) {
				t = t.next;
			}
			t.next = m;
		}
	}

	void displayEmployees() {
		if (root == null) {
			System.out.println("List Empty");
		} else {
			Enode t = root;
			while (t != null) {
				t.print_enode();
				t = t.next;
			}
		}
	}

	boolean searchEmployee(int id) {
		if (root == null) {
			System.out.println("List Empty");
		} else {
			Enode t = root;
			while (t != null) {
				if (t.id == id) {
					System.out.println("Employee Found:");
					t.print_enode();
					return true;
				}
				t = t.next;
			}
		}
		System.out.println("Employee Not Found");
		return false;
	}

	void updateEmployee(int id, String newName, double newSalary) {
		if (root == null) {
			System.out.println("List Empty");
		} else {
			Enode t = root;
			while (t != null) {
				if (t.id == id) {
					t.name = newName;
					t.salary = newSalary;
					System.out.println("Updated Employee Details:");
					t.print_enode();
					return;
				}
				t = t.next;
			}
			System.out.println("Employee Not Found");
		}
	}

	void deleteEmployee(int id) {
		if (root == null) {
			System.out.println("List Empty");
		} else {
			Enode t = root, t2 = null;

			while (t != null) {
				if (t.id == id) {
					if (t == root) {
						root = root.next;
					} else {
						t2.next = t.next;
					}
					System.out.println("Employee Deleted: Id: " + t.id + " Name:  " + t.name + " Salary: " + t.salary);
					return;
				}

				t2 = t;
				t = t.next;
			}

			System.out.println("EmpId: " + id + " not found");
		}
    
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Employee list = new Employee();
		int ch;

		do {
			System.out.println("\n\n===== LINKED LIST OPS =====");
			System.out.println("1. Add Employee");
			System.out.println("2. Display All");
			System.out.println("3. Search Employee");
			System.out.println("4. Update Employee");
			System.out.println("5. Delete Employee");
			System.out.println("0. Exit");
			System.out.print("Enter choice: ");
			ch = sc.nextInt();

			switch (ch) {

			case 1:
				System.out.print("Enter ID : ");
				int id = sc.nextInt();
				System.out.print("Enter Name : ");
				String name = sc.next();
				System.out.print("Enter Salary : ");
				double salary = sc.nextDouble();
				list.addEmployee(id, name, salary);
				break;

			case 2:
				list.displayEmployees();
				break;

			case 3:
				System.out.print("Enter Id: ");
				int Empid = sc.nextInt();
				list.searchEmployee(Empid);
				break;

			case 4:
				System.out.print("Enter ID : ");
				int Id = sc.nextInt();
				System.out.print("Enter Name : ");
				String NewName = sc.next();
				System.out.print("Enter Salary : ");
				double NewSalary = sc.nextDouble();
				list.updateEmployee(Id, NewName, NewSalary);
				break;

			case 5:
				System.out.print("Enter ID : ");
				int EmployeeId = sc.nextInt();
				list.deleteEmployee(EmployeeId);
				break;

			case 0:
				System.out.println("Mission terminated. Exiting...");
				break;

			default:
				System.out.println("Invalid choice.");
			}

		} while (ch != 0);

		sc.close();
	}

	
}

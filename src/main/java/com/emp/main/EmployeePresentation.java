package com.emp.main;


import java.util.Date;
import java.util.List;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

import com.emp.entity.Employee;
import com.emp.dao.EmpolyeeDAO;

public class EmployeePresentation {

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		 EmpolyeeDAO dao = new EmpolyeeDAO();
		 System.out.println("=======Welcome to Employee Management=======");
		 while(true) {
			 System.out.println("1.insert \n 2.Read \n 3.Update \n 4.Delete \n 5.Exit");
			 System.out.println("select a number: ");
			 int input = sc.nextInt();

			 switch(input){
			 	case 1:
			 		System.out.println("Enter id: ");
			 		int id =sc.nextInt();
			 		sc.nextLine();
			 		System.out.println("Enter Name: ");
			 		String name = sc.nextLine();
			 		System.out.println("Enter salary: ");
			 		int sal = sc.nextInt();
			 		sc.nextLine();
			 		System.out.println("Enter Location: ");
			 		String loc = sc.nextLine();
			 		System.out.println("Enter Department: ");
			 		String dept = sc.nextLine();
			 		System.out.println("Enter Age: ");
			 		int age = sc.nextInt();
			 		sc.nextLine();
			 		System.out.println("Enter Date of join(dd/MM/yyyy): ");
			 		String inputDate =sc.nextLine();
			 		Date doj = null;
			 		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			 		doj=sdf.parse(inputDate);
			 		boolean isInserted = dao.insertEmpData(new Employee(id, name, sal, loc, dept, age,doj));
			 		if(isInserted) {
			 			System.out.println("Employee record is inserted successfully into the db");
			 		}
			 		break;
			 	case 2:
			 		List<Employee> employees = dao.readAllEmployees();
			 		for(Employee e:employees) {
			 			System.out.println(e.getId()+" :: "+e.getName()+" :: "+e.getSalary()+" :: "+e.getLoc()+" :: "+e.getDept()+" :: "+e.getAge()+" :: "+e.getDateOfJoin());
			 		}
			 		break;
			 	case 3:
			 		System.out.println("Enter id: ");
			 		int id1 = sc.nextInt();
			 		sc.nextLine();
			 		System.out.println("Enter Name: ");
			 		String name1 = sc.next();
			 		System.out.println("Enter Salary: ");
			 		int sal1 = sc.nextInt();
			 		System.out.println("Enter Location: ");
			 		String loc1 = sc.next();
			 		System.out.println("Enter Department: ");
			 		String dept1 = sc.next();
			 		System.out.println("Enter Age: ");
			 		int age1 = sc.nextInt();
			 		System.out.println("Enter Date of join(dd/MM/yyyy): ");
			 		String inputDate1 =sc.next();
			 		sc.nextLine();
			 		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
			 		Date doj1=sdf1.parse(inputDate1);
			 		dao.updateEmployee(new Employee(id1, name1, sal1, loc1, dept1, age1, doj1));
			 		System.out.println("Employee record is updated successfully into the db");
			 		
			 		
			 		break;
			 	case 4:
			 		System.out.println("Enter Employee id: ");
			 		int empId = sc.nextInt();
			 		dao.deleteEmployee(empId);
			 		System.out.println("Data updated Successfully");
			 		break;
			 	case 5:
			 		System.out.println("Thank u visit again");
			 		sc.close();
			 		System.exit(0);
			 		break;
				 
			 }
		 }
	}

	
}



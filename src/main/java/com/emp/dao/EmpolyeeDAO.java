package com.emp.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.emp.entity.*;
import com.emp.util.*;

public class EmpolyeeDAO {
	//method to insert data
	public boolean insertEmpData(Employee emp) throws ClassNotFoundException, SQLException {
		try {
			Connection connection = DBUtil.establishConnection();
			String insertQuery = "insert into Employee values(?,?,?,?,?,?,?)";
			PreparedStatement statement = connection.prepareStatement(insertQuery);
			statement.setInt(1, emp.getId());
			statement.setString(2,emp.getName());
			statement.setInt(3, emp.getSalary());
			statement.setString(4, emp.getLoc());
			statement.setString(5, emp.getDept());
			statement.setInt(6, emp.getAge());
			java.sql.Date sqlDate = new java.sql.Date(emp.getDateOfJoin().getTime());
			statement.setDate(7, sqlDate);
			statement.executeUpdate();
			statement.close();
			connection.close();
			return true;
		}
		catch(SQLIntegrityConstraintViolationException e) {
			System.out.println("Employee id already exists!");
			return false;
		}
					
		}
			
	
	//method to read data
	public List<Employee> readAllEmployees() throws ClassNotFoundException, SQLException{
		List<Employee> list = new ArrayList<Employee>();
		Connection establishConnection = DBUtil.establishConnection();
		String readQuery = "select * from Employee";
		Statement st =establishConnection.createStatement();
		ResultSet executeQuery = st.executeQuery(readQuery);
		
		while(executeQuery.next()) {
			int id = executeQuery.getInt(1);
			String name = executeQuery.getString(2);
			int salary = executeQuery.getInt(3);
			String loc = executeQuery.getString(4);
			String dept = executeQuery.getString(5);
			int age = executeQuery.getInt(6);
			Date doj = executeQuery.getDate(7);
			Employee employee = new Employee(id,name,salary,loc,dept,age,doj);
			list.add(employee);
		}
		return list;
		
	}
	
	public void updateEmployee(Employee e) throws ClassNotFoundException, SQLException{
		Connection connection = DBUtil.establishConnection();
		String updateQuery="update Employee set name=?,salary=?,loc=?,dept=?,age=?,DateOfJOin=? where id=?";
		PreparedStatement statement = connection.prepareStatement(updateQuery);
		statement.setString(1, e.getName());
		statement.setInt(2, e.getSalary());
		statement.setString(3, e.getLoc());
		statement.setString(4, e.getDept());
		statement.setInt(5, e.getAge());
		java.sql.Date sqlDate = new java.sql.Date(e.getDateOfJoin().getTime());
		statement.setDate(6, sqlDate);
		statement.setInt(7, e.getId());
		statement.executeUpdate();
		statement.close();
		connection.close();
		}
	
	public void deleteEmployee(int id) throws ClassNotFoundException, SQLException{
		Connection connection = DBUtil.establishConnection();
		String deleteQuery = "delete from employee where id = ?";
		PreparedStatement statement = connection.prepareStatement(deleteQuery);
		statement.setInt(1, id);
		statement.executeUpdate();
		statement.close();
		connection.close();
	}
}

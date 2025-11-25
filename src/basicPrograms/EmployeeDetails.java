package basicPrograms;

import com.sun.jdi.connect.Connector;

import java.util.Scanner;

public class EmployeeDetails {
    static String empName;
    static int empId;
    static int empSalary;

        public static void main(String args []){
             Scanner scanner = new Scanner(System.in);
             System.out.println("enter employee name");
             empName = scanner.next();
             System.out.println("enter employee id ");
             empId = scanner.nextInt();
             System.out.println("enter employee salry ");
             empSalary = scanner.nextInt();
             EmployeeDetails employeeDetails = new EmployeeDetails();
             String getEmpName = employeeDetails.getEmpName(empName);
             String getEmpid =  employeeDetails.getEmpId(empId);
             String getSalary = employeeDetails.getEmpSalary(empSalary);
             System.out.println(getEmpName);
             System.out.println(getEmpid);
             System.out.println(getSalary);
    }
     public String getEmpName(String empName) {
        return empName;
    }
    public String getEmpId(int empId){
            return String.valueOf(empId);
    }
    public String getEmpSalary(int empSalary){
            return String.valueOf(empSalary);
    }

}


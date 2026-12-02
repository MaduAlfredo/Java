package D.Interfaces.zComparable;

import D.Interfaces.zComparable.Entities.Employee;
import D.Interfaces.zComparable.Services.ContractReader;

import java.util.List;

public class Main {
    static void main(String[] args) {

        List<Employee> employees = new ContractReader().loadContractList();

        for (Employee employee : employees) {
            System.out.println("Name: "+employee.getName()+"\nSalary: "+employee.getSalary()+"\n");
        }

    }

}

package D.Interfaces.zComparable.Services;

import D.Interfaces.zComparable.Entities.Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ContractReader {

        private String file = "C:\\Users\\maria\\IdeaProjects\\javaStudy\\src\\exercise\\Resources\\Employees.csv";

        public List <Employee> loadContractList() {
            List<Employee> employeeList = new ArrayList<>();

            String line;

            try (BufferedReader bf = new BufferedReader(new FileReader(file))){
                while ((line = bf.readLine()) != null){
                    String[] fields = line.split(",");
                    employeeList.add(new Employee(fields[0],Double.parseDouble(fields[1])));
                }
                Collections.sort(employeeList);
            }
            catch (IOException e){
                System.out.println("Error: "+e.getMessage());
            }

            return employeeList;
}}


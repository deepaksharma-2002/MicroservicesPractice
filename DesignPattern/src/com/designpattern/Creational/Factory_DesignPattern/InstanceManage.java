package com.designpattern.Creational.Factory_DesignPattern;

public class InstanceManage {
    public static void main(String[] args) {
        System.out.println("This is working");

        Employee employee = EmployeeFactory.getEmployee("ANDROID-DEVELOPER");
        System.out.println(employee.salary());
    }
}

interface Employee {
    int salary();
}

class AndroidDeveloper implements Employee {
    @Override
    public int salary() {
        System.out.println("Android Developer salary is processed");
        return 45000;
    }
}

class SoftwareDeveloper implements Employee {
    @Override
    public int salary() {
        System.out.println("Software Developer salary is processed");
        return 75000;
    }
}

class EmployeeFactory {
    public static Employee getEmployee(String empType) {
        if (empType.equalsIgnoreCase("ANDROID-DEVELOPER")) {
            return new AndroidDeveloper();
        } else if (empType.equalsIgnoreCase("SOFTWARE-DEVELOPER")) {
            return new SoftwareDeveloper();
        }
        throw new IllegalArgumentException("Invalid Employee Type");
    }
}

package com.designpattern.Creational.Abstract_Factory_DesignPattern;

public class Abstract_Design_Principle {

    public static void main(String[] args) {

        Employee e1 = EmployeeFactory.getEmployee(new AndroideDeveloperFactory());
        System.out.println(e1.name());
        System.out.println(e1.salery());

        Employee e2 = EmployeeFactory.getEmployee(new WebDeveloperFactory());
        System.out.println(e2.name());
        System.out.println(e2.salery());
    }
}

/* ================= EMPLOYEE INTERFACE ================= */
interface Employee {
    int salery();
    String name();
}

/* ================= ANDROID DEVELOPER ================= */
class AndroideDeveloper implements Employee {

    @Override
    public int salery() {
        return 50000;
    }

    @Override
    public String name() {
        return "Android Developer";
    }
}

/* ================= WEB DEVELOPER ================= */
class WebDeveloper implements Employee {

    @Override
    public int salery() {
        return 40000;
    }

    @Override
    public String name() {
        return "Web Developer";
    }
}

/* ================= ABSTRACT FACTORY ================= */
abstract class EmployeeAbstractFactory {
    public abstract Employee createEmployee();
}

/* ================= ANDROID FACTORY ================= */
class AndroideDeveloperFactory extends EmployeeAbstractFactory {

    @Override
    public Employee createEmployee() {
        return new AndroideDeveloper();
    }
}

/* ================= WEB FACTORY ================= */
class WebDeveloperFactory extends EmployeeAbstractFactory {

    @Override
    public Employee createEmployee() {
        return new WebDeveloper();
    }
}

/* ================= FACTORY CREATOR ================= */
class EmployeeFactory {

    public static Employee getEmployee(EmployeeAbstractFactory factory) {
        return factory.createEmployee();
    }
}

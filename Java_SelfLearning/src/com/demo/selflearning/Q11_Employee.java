package com.demo.selflearning;

class Q11_Employee implements Comparable<Q11_Employee> {

    private int id;
    private String name;
    private double salary;

    public Q11_Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public int compareTo(Q11_Employee e) {
        return this.id - e.id;
    }

    @Override
    public String toString() {
        return "Q11_Employee [ID=" + id +
                ", Name=" + name +
                ", Salary=" + salary + "]";
    }
}

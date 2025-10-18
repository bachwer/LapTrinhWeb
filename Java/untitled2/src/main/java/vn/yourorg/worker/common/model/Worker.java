package vn.yourorg.worker.common.model;

import java.io.Serializable;

public class Worker implements Serializable {
    private Long id;
    private String fullName;
    private int yob;
    private String provinceCode;
    private double salary;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public int getYob() { return yob; }
    public void setYob(int yob) { this.yob = yob; }
    public String getProvinceCode() { return provinceCode; }
    public void setProvinceCode(String provinceCode) { this.provinceCode = provinceCode; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return "Worker{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", yob=" + yob +
                ", provinceCode='" + provinceCode + '\'' +
                ", salary=" + salary +
                '}';
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.employee;

import java.time.LocalDate;

public class EmployeeDetails {
    private final LocalDate birthday;
    private String address;
    private String phone;
    private String sss;
    private String tin;
    private String philHealth;
    private String pagIbig;

    public EmployeeDetails(LocalDate birthday,
                           String address,
                           String phone,
                           String sss,
                           String tin,
                           String philHealth,
                           String pagIbig) {
        this.birthday = birthday;
        this.address = address;
        this.phone = phone;
        this.sss = sss;
        this.tin = tin;
        this.philHealth = philHealth;
        this.pagIbig = pagIbig;
    }

    public LocalDate getBirthday() { return birthday; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getSss() { return sss; }
    public void setSss(String sss) { this.sss = sss; }

    public String getTin() { return tin; }
    public void setTin(String tin) { this.tin = tin; }

    public String getPhilHealth() { return philHealth; }
    public void setPhilHealth(String philHealth) { this.philHealth = philHealth; }

    public String getPagIbig() { return pagIbig; }
    public void setPagIbig(String pagIbig) { this.pagIbig = pagIbig; }
}

package com.zsj.demo18spring3.entity;

public class Tiger {
    private Integer tigerId;
    private String tigerName;
    private Integer tigerAge;
    private Double tigerSalary;

    @Override
    public String toString() {
        return "Tiger{" +
                "tigerId=" + tigerId +
                ", tigerName='" + tigerName + '\'' +
                ", tigerAge=" + tigerAge +
                ", tigerSalary=" + tigerSalary +
                '}';
    }

    public Integer getTigerId() {
        return tigerId;
    }

    public void setTigerId(Integer tigerId) {
        this.tigerId = tigerId;
    }

    public String getTigerName() {
        return tigerName;
    }

    public void setTigerName(String tigerName) {
        this.tigerName = tigerName;
    }

    public Integer getTigerAge() {
        return tigerAge;
    }

    public void setTigerAge(Integer tigerAge) {
        this.tigerAge = tigerAge;
    }

    public Double getTigerSalary() {
        return tigerSalary;
    }

    public void setTigerSalary(Double tigerSalary) {
        this.tigerSalary = tigerSalary;
    }

    public Tiger(Integer tigerId, String tigerName, Integer tigerAge, Double tigerSalary) {
        this.tigerId = tigerId;
        this.tigerName = tigerName;
        this.tigerAge = tigerAge;
        this.tigerSalary = tigerSalary;
    }

    public Tiger() {
    }
}

package org.spring.springprojectloan;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
@Entity
public class Loantransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int loanid;
    private String applicantname;
    private String loantype;
    private String monthlyincome;
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private LocalDate applicantdate;
    private String status;
    private double loanamount;
    private double interestrate;

    public Loantransaction() {

    }

    public Loantransaction(String applicantname, String loantype, String monthlyincome, LocalDate applicantdate, String status, double loanamount, double interestrate) {
        this.applicantname = applicantname;
        this.loantype = loantype;
        this.monthlyincome = monthlyincome;
        this.applicantdate = applicantdate;
        this.status = status;
        this.loanamount = loanamount;
        this.interestrate = interestrate;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "loanid=" + loanid +
                ", applicantname='" + applicantname + '\'' +
                ", loantype='" + loantype + '\'' +
                ", monthlyincome='" + monthlyincome + '\'' +
                ", applicantdate=" + applicantdate +
                ", status='" + status + '\'' +
                ", loanamount=" + loanamount +
                ", interestrate=" + interestrate +
                '}';
    }

    public int getLoanid() {
        return loanid;
    }

    public void setLoanid(int loanid) {
        this.loanid = loanid;
    }

    public String getApplicantname() {
        return applicantname;
    }

    public void setApplicantname(String applicantname) {
        this.applicantname = applicantname;
    }

    public String getLoantype() {
        return loantype;
    }

    public void setLoantype(String loantype) {
        this.loantype = loantype;
    }

    public String getMonthlyincome() {
        return monthlyincome;
    }

    public void setMonthlyincome(String monthlyincome) {
        this.monthlyincome = monthlyincome;
    }

    public LocalDate getApplicantdate() {
        return applicantdate;
    }

    public void setApplicantdate(LocalDate applicantdate) {
        this.applicantdate = applicantdate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getLoanamount() {
        return loanamount;
    }

    public void setLoanamount(double loanamount) {
        this.loanamount = loanamount;
    }

    public double getInterestrate() {
        return interestrate;
    }

    public void setInterestrate(double interestrate) {
        this.interestrate = interestrate;
    }
}

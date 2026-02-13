package com.company;

/**
 * Created by Sheyda on 06/08/2024.
 */
    public class Student {

    private String Name, FamName, Gender, Major;
    private double GPA;
    private int passedUnits, failedUnits;
    private Date Bday, GraduationDate, AdmissionDate;

    //2 constructors
    public Student() {

        Name = null;
        FamName = null;
        Gender = null;
        Major = null;
        GPA = 0;
        passedUnits = 0;
        failedUnits = 0;
        Bday = null;
        GraduationDate = null;
        AdmissionDate = null;
    }

    public Student(String a, String b, String c, String d, Date bd, Date GrD, Date AdD) {

        setName(a);
        setFamName(b);
        setGender(c);
        setMajor(d);
        setBday(bd);
        setGraduationDate(GrD);
        setAdmissionDate(AdD);
    }

    public Student(double gpa, int p, int f, double g) {

        this();
        setGPA(gpa);
        setPassedUnits(p);
        setFailedUnits(f);
    }

    //print
    public void print() {

        System.out.println(Name);
        System.out.println(FamName);
        System.out.println(Gender);
        System.out.println(Major);
        System.out.println(GPA);
        System.out.println(passedUnits);
        System.out.println(failedUnits);
        System.out.println(Bday);
        System.out.println(GraduationDate);
        System.out.println(AdmissionDate);
    }

    //getter & setter
    public void setName(String x) {

        Name = x;
    }

    public void setFamName(String x) {

        FamName = x;
    }

    public void setGender(String x) {

        Gender = x;
    }

    public void setMajor(String x) {

        Major = x;
    }

    public void setGPA(double x) {

        if (x < 0 || x > 20)
            GPA = 0;
        else
            GPA = x;
    }

    public void setPassedUnits(int x) {

        if (x < 0)
            passedUnits = 0;
        else
            passedUnits = x;
    }

    public void setFailedUnits(int x) {

        if (x < 0)
            failedUnits = 0;
        else
            failedUnits = x;
    }

    public void setBday(Date bd) {

        if (bd.getYear() < 0 || bd.getMonth() < 1 || bd.getMonth() > 12 || bd.getDay() < 1 || bd.getDay() > 30)
            Bday = null;
        else
            Bday = bd;
    }

    public void setGraduationDate(Date Gr) {

        if (Gr.getYear() < 0 || Gr.getMonth() < 1 || Gr.getMonth() > 12 || Gr.getDay() < 1 || Gr.getDay() > 30)
            Bday = null;
        else
            Bday = Gr;
    }

    public void setAdmissionDate(Date Ad) {

        if (Ad.getYear() < 0 || Ad.getMonth() < 1 || Ad.getMonth() > 12 || Ad.getDay() < 1 || Ad.getDay() > 30)
            Bday = null;
        else
            Bday = Ad;
    }

    public String getName() {

        return Name;
    }

    public String getFamName() {

        return FamName;
    }

    public String getGender() {

        return Gender;
    }

    public String getMajor() {

        return Major;
    }

    public double getGPA() {

        return GPA;
    }

    public int getPassedUnits() {

        return passedUnits;
    }

    public int getFailedUnits() {

        return failedUnits;
    }

    public Date getBday() {

        return Bday;
    }

    public Date getGraduationDate() {

        return GraduationDate;
    }

    public Date getAdmissionDate() {

        return AdmissionDate;
    }

    //2 additional functions
    public boolean whichGender(String g) {

        if (g == "girl")
            return true;
        else
            return false;
    }

    public int completedUnits(){

        return passedUnits + failedUnits;
    }

}
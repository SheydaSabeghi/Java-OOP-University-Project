//Sheyda Sabeghi
// برنامه نویسی پیشرفته - کد شنبه ساعت 2 الی 6
// کارگاه برنامه نویسی پیشرفته - کد یکشنبه ساعت 2 الی 4

package com.company;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //date
        Date current = new Date(2024, 6, 5);
        System.out.println(current.getYear() + "/" + current.getMonth() + "/" + current.getDay());

        Date bday = new Date();
        bday.setYear(sc.nextInt());
        bday.setMonth(sc.nextInt());
        bday.setDay(sc.nextInt());

        bday.whichMonth(bday);

        current.howOld(bday);

        final int y, m, d;
        y = sc.nextInt();
        m = sc.nextInt();
        d = sc.nextInt();
        Date d1 = new Date(y, m, d);
        d1.print();

        boolean X = d1.isSameMonth(current);
        if (X)
            System.out.println("The intended month is the same as month of this event");
        else
            System.out.println("Not");

        //rectangle
        final int a = sc.nextInt();
        final int b = sc.nextInt();
        Rectangle R1 = new Rectangle(a, b);
        System.out.println(R1.area());
        R1.print();

        Rectangle R2 = new Rectangle(2, 5);
        System.out.println(R2.getWidth() * 2);

        Sting newColor = sc.nextLine();
        R2.changecolor(newColor);
        R2.getColor();

        if (R1.getHeight() > R2.getHeight())
            System.out.println(" R2's height < R1's height ");
        else
            System.out.println(" R2's height > R1's height ");

        if (R1.pre() == R2.area())
            System.out.println(" equl ");
        else
            System.out.println(" NOT equl ");

        //foodpackage
        int n1 = sc.nextInt();
        Foodpackage[] f1 = new Foodpackage[n1];
        Date[] pro1, exp1;
        int[] yP1, mP1, dP1; // Production year, month, day.
        int[] yE1, mE1, dE1; // Expiration year, month, day.

        for (int i = 0; i < n1; i++) {
            f1[i].setName(sc.nextLine());
            f1[i].setBrand(sc.nextLine());
            f1[i].setFlavor(sc.nextLine());
            f1[i].setSize(sc.nextLine());
            f1[i].setWeight(sc.nextFloat());
            f1[i].setPrice(sc.nextFloat());
            f1[i].setProteinAmount(sc.nextFloat());
            f1[i].setFatAmount(sc.nextFloat());
            yP1[i] = sc.nextInt();
            mP1[i] = sc.nextInt();
            dP1[i] = sc.nextInt();
            yE1[i] = sc.nextInt();
            mE1[i] = sc.nextInt();
            dE1[i] = sc.nextInt();
            pro1[i] = new Date(yP1[i], mP1[i], dP1[i]);
            exp1[i] = new Date(yE1[i], mE1[i], dE1[i]);
        }

        int largeSizeAmount = 0;
        for (int i = 0; i < n1; i++) {
            f1[i].print();
            if (f1[i].getSize() == "Large")
                largeSizeAmount++;
        }

        System.out.println("There is/are " + largeAmount + "large size product/s in this food package.");

        Foodpackage f2 = new Foodpackage();
        Date pro2, exp2;
        int yP2, mP2, dP2;
        int yE2, mE2, dE2;
        f2.setName(sc.nextLine());
        f2.setBrand(sc.nextLine());
        f2.setFlavor(sc.nextLine());
        f2.setSize(sc.nextLine());
        f2.setWeight(sc.nextFloat());
        f2.setPrice(sc.nextFloat());
        f2.setProteinAmount(sc.nextFloat());
        f2.setFatAmount(sc.nextFloat());
        yP2 = sc.nextInt();
        mP2 = sc.nextInt();
        dP2 = sc.nextInt();
        yE2 = sc.nextInt();
        mE2 = sc.nextInt();
        dE2 = sc.nextInt();
        pro2 = new Date(yP2, mP2, dP2);
        exp2 = new Date(yE2, mE2, dE2);

        if (f2.getProteinAmount() == f2.getFatAmount())
            System.out.println("the amount of protein and fat in this product are equal");
        else if (f2.getProteinAmount() > f2.getFatAmount())
            System.out.println("protein amount and fat amount are NOT equal: protein > fat");
        else if (f2.getProteinAmount() < f2.getFatAmount())
            System.out.println("protein amount and fat amount are NOT equal: protein < fat");

        f2.ExpiredProduct(current);

        if (f2.totalNutritionalValue() > 100)
            System.out.println("a very healthy product");
        else if (f2.totalNutritionalValue() >= 20 && f2.totalNutritionalValue() < 100)
            System.out.println("a healthy product");
        else
            System.out.println("NOT a healthy product");

        Foodpackage f3 = new Foodpackage();
        Date Exp3 = new Date(2012 , 8 , 12);
        Date Pro3 = new Date(2010 , 6 , 6);

        DurationOfUse(Pro3, Exp3);

        //Student
        Student S1 = new Student();
        //String nS1, fS1, gS1, mS1;
        //double GPAS1;
        //int puS1, fuS1;
        //Date BdS1, GrDS1, AdDS1;

        S1.setName(sc.nextLine());
        S1.setFamName(sc.nextLine());
        S1.setGender(sc.nextLine());
        S1.setMajor(sc.nextLine());
        S1.setGPA(sc.nextDouble());
        S1.setPassedUnits(sc.nextInt());
        S1.setFailedUnits(sc.nextInt());

        Date Bday1, GraduationDate1, AdmissionDate1;
        int yBD1, mBD1, dBD1; //Birthday year, month, day;
        int yG1, mG1, dG1; //Graduation year, month, day;
        int yA1, mA1, dA1; //Admission year, month, day;
        yBD1 = sc.nextInt();
        mBD1 = sc.nextInt();
        dBD1 = sc.nextInt();
        yG1 = sc.nextInt();
        mG1 = sc.nextInt();
        dG1 = sc.nextInt();
        yA1 = sc.nextInt();
        mA1 = sc.nextInt();
        dA1 = sc.nextInt();
        Bday1 = new Date(yBD1,mBD1,dBD1);
        GraduationDate1 = new Date(yG1,mG1,dG1);
        AdmissionDate1 = new Date(yA1,mA1,dA1);

        S1.print();
        int Y = S1.completedUnits();
        System.out.println("This student has completed " + Y + " units.");

        Student S2 = new Student();
        S2.setName(sc.nextLine());
        S2.setFamName(sc.nextLine());
        S2.setGender(sc.nextLine());
        String g = sc.nextLine();
        S2.setMajor(sc.nextLine());
        S2.setGPA(sc.nextDouble());
        S2.setPassedUnits(sc.nextInt());
        S2.setFailedUnits(sc.nextInt());

        Date Bday2, GraduationDate2, AdmissionDate2;
        int yBD2, mBD2, dBD2; //Birthday year, month, day;
        int yG2, mG2, dG2; //Graduation year, month, day;
        int yA2, mA2, dA2; //Admission year, month, day;
        yBD2 = sc.nextInt();
        mBD2 = sc.nextInt();
        dBD2 = sc.nextInt();
        yG2 = sc.nextInt();
        mG2 = sc.nextInt();
        dG2 = sc.nextInt();
        yA2 = sc.nextInt();
        mA2 = sc.nextInt();
        dA2 = sc.nextInt();
        Bday2 = new Date(yBD2,mBD2,dBD2);
        GraduationDate2 = new Date(yG2,mG2,dG2);
        AdmissionDate2 = new Date(yA2,mA2,dA2);

        if(S2.whichGender(g))
            System.out.println("Female student");
        else if(S2.whichGender(g))
            System.out.println("Male student");

    }

    public static void DurationOfUse(Date first, Date second){

        int Y = second.getYear() - first.getYear();
        int M = second.getMonth() - first.getMonth();
        int D = second.getDay() - first.getDay();
        if(M < 0){
            Y--;
            M+=12;
        }
        if(D < 0){
            M--;
            D+=30;
        }
        System.out.println(Y + " years and " + M + " months and " + D + " days.");

        System.out.println(Date.getNum());

    }
}

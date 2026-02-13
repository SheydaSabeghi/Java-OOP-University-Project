package com.company;

public class Date {
    public static int num = 0;
    private int Year, Month, Day;

    //2 constructors
    public Date(){

        num++;
        Year=2000;
        Month=1;
        Day=1;
    }

    public Date(int y, int m, int d){

        num++;
        setYear(y);
        setMonth(m);
        setDay(d);
    }

    //functions related to static
    public static int getNum(){

        return num;
    }

    //print
    public void print(){

        System.out.println(Year + "/" + Month + "/" + Day);
    }

    //getter & setter
    public void setYear(int y){

        if(y < 0)
            Year = 2000;
        else
            Year = y;
    }

    public void setMonth(int m){

        if (m < 1 || m > 12)
            Month = 1;
        else
            Month = m;
    }

    public void setDay(int d){

        if(d < 1 || d > 30)
            Day = 1;
        else
            Day = d;
    }

    public int getYear(){

        return Year;
    }

    public int getMonth(){

        return Month;
    }

    public int getDay() {

        return Day;
    }

    //2 additional functions
    public boolean isSameMonth(Date d){
        if(this.Month == d.getMonth())
            return true;
        else
            return false;
    }

    public void whichMonth(Date d) {
        switch (d.getMonth()){
            case '1':
                System.out.println("Jan");
                break;
            case '2':
                System.out.println("Feb");
                break;
            case '3':
                System.out.println("Mar");
                break;
            case '4':
                System.out.println("Apr");
                break;
            case '5':
                System.out.println("May");
                break;
            case '6':
                System.out.println("Jun");
                break;
            case '7':
                System.out.println("Jul");
                break;
            case '8':
                System.out.println("Aug");
                break;
            case '9':
                System.out.println("Sep");
                break;
            case '10':
                System.out.println("Oct");
                break;
            case '11':
                System.out.println("Nov");
                break;
            case '12':
                System.out.println("Dec");
                break;
        }
    }

   public void howOld(Date bday){

        int ageY = this.Year - bday.getYear();
        int ageM = this.Month - bday.getMonth();
        int ageD = this.Day - bday.getDay();

        if(ageD < 0) {
            ageM-- ;
            ageD += 30; //assuming each month has 30 days;
            //or [30 - (-ageD)]✅ or [30 + ageD]✅ //as we know here ageD is a negative num;
            //eg. : current date: 1403/3/25 - birthday date: 1384/1/28 -> 19 years | 2 month | (-3) days!!! => 1 month | (-3) + 30 = 27 days ✅;
        //}

        if(ageM < 0) {
            ageY--;
            ageM += 12;
        }

        System.out.println("this person's age is: " + ageY + " years, " + ageM + " months and " + ageD + " days.");
    }

}

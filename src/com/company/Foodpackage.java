package com.company;

public class Foodpackage{
    private String Name, Brand, Flavor, Size;
    private float Weight, Price, proteinAmount, fatAmount;
    private Date pro, exp;

    //2 constructors
    public Foodpackage(){

        Name=null;
        Brand=null;
        Flavor=null;
        Size=null;
        Weight=0;
        Price=0;
        proteinAmount=0;
        fatAmount=0;
        pro=null;
        exp=null;
    }

    public Foodpackage(String a,String b,String c,String j, float d, float e, Date f, Date g, float h, float i){

        Name=a;
        Brand=b;
        Flavor=c;
        Size=j;
        Weight=d;
        Price=e;
        proteinAmount=h;
        fatAmount=i;
        setPro(f);
        setExp(g);
    }

    //print
    public void print(){

        System.out.println(Name);
        System.out.println(Brand);
        System.out.println(Flavor);
        System.out.println(Size);
        System.out.println(Weight);
        System.out.println(Price);
        System.out.println(proteinAmount);
        System.out.println(fatAmount);
        pro.print();
        exp.print();
    }

    //getter & setter
    public void setName(String x){

        Name = x;
    }

    public void setBrand(String x){

        Brand = x;
    }

    public void setFlavor(String x){

        Flavor = x;
    }

    public void setSize(String x){

        Size = x;
    }

    public void setWeight(float x){

        if(x <= 0)
            Weight = 0;
        else
            Weight = x;
    }

    public void setPrice(float x){

        if(x <= 0)
            Price = 0;
        else
            Price = x;
    }

    public void setProteinAmount(float x){

        if(x < 0)
            proteinAmount = 0;
        else
            proteinAmount = x;
    }

    public void setFatAmount(float x){

        if(x < 0)
            fatAmount = 0;
        else
            fatAmount = x;
    }

    public void setPro(Date pro){

        if(pro.getYear() < 0 || pro.getMonth() < 1 || pro.getMonth() > 12 || pro.getDay() < 1 || pro.getDay() > 30)
            this.pro = null;
        else
            this.pro = pro;
    }

    public void setExp(Date exp){

        if(exp.getYear() < 0 || exp.getMonth() < 1 || exp.getMonth() > 12 || exp.getDay() < 1 || exp.getDay() > 30)
            this.exp = null;
        else
            this.exp = exp;
    }

    public String getName(){

        return Name;
    }

    public String getBrand(){

        return Brand;
    }

    public String getFlavor(){

        return Flavor;
    }

    public String getSize(){

        return Size;
    }

    public float getWeight(){

        return Weight;
    }

    public float getPrice(){

        return Price;
    }

    public float getProteinAmount(){

        return proteinAmount;
    }

    public float getFatAmount(){

        return fatAmount;
    }

    public Date getPro(){

        return pro;
    }

    public Date getExp(){

        return exp;
    }

    //2 additional functions
    public void ExpiredProduct(Date current){

        if(current.getYear() > exp.getYear() || current.getYear() == exp.getYear() && current.getMonth() > exp.getMonth() || current.getYear() == exp.getYear() && current.getMonth() == exp.getMonth() && current.getDay() > exp.getDay() )
            System.out.println("this product is Expired");
        else
            System.out.println("this product is Not expired");
    }

    public float totalNutritionalValue(){

        return getProteinAmount() + getFatAmount();
    }


}
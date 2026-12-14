// implement virtual method sample using custom requirement


import java.util.*;
import java.io.*;

class busticket{

public void buytickets(){
System.out.println("Purchase ticket only by conductor");
}

public void modeofpay(){
System.out.println("only cash");
}
}

class smartbus extends busticket{
public void buytickets(){
System.out.println("buy ticket by conductor or self by in smartbus app");
}

public void modeofpay(){
System.out.println("both cash and online pay are aceptable");
}

}

class demo{
public static void main(String[] args){
busticket obj = new smartbus();
obj.buytickets();
obj.modeofpay();


}

}


// implement abstract method sample using custom requirement

import java.util.*;
import java.io.*;

abstract class interview{

abstract void dresscode();

abstract void haircut();

abstract void neededdocx();

}

class company1 extends interview{
public void dresscode(){
System.out.println("dress code only formal");
}

public void haircut(){
System.out.println("haircut formal");
}

public void neededdocx(){
System.out.println("documents: 10,12 marksheet and resume");
}

public void salary() {
        System.out.println("5 LPA");
    }

}

class company2 extends interview{
public void dresscode(){
System.out.println("dress code formal or casual");
}

public void haircut(){
System.out.println("haircut Smart Casual");
}

public void neededdocx(){
System.out.println("documents: only resume");
}

}



class demo{
public static void main(String[] args){
company1 obj1 = new company1();   // Normal object creation using child class reference
interview obj2 = new company2();  // Runtime polymorphism using parent class reference and child class object

System.out.println("company1:");

obj1.dresscode();
obj1.haircut();
obj1.neededdocx();
obj1.salary();

System.out.println("------------------------");

System.out.println("company2:");
obj2.dresscode();
obj2.haircut();
obj2.neededdocx();


}

}

package Zabgu;

import java.util.LinkedList;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;

public class Main {

    public static double inc(double x, double dx){
        return x + dx;}

    public static double inc(double x){
        return x + 1.0;}


    public static void print_figures( Figure[] figures ){
        for (int i =0; i< figures.length; i++)
            System.out.println(  figures[i].toString() );
    }

    public static void print_figures( ArrayList<Figure> figures ){
        for (int i =0; i< figures.size(); i++)
            System.out.println(  figures.get(i).toString() );
    }

    public static void print_figures( ArrayList<Figure> figures ){
        for (Figure f : figures)
            System.out.println( f.toString() );
    }

    public static void print_figures( LinkedList<Figure> figures ){
        for (Figure f : figures)
            System.out.println( f.toString() );
    }



    public static void print_figures( List<Figure> figures ){
        for (Figure f : figures)
            System.out.println( f.toString() );
    }




    public static void main(String[] args) {

//        double a = inc(a, 100);
//        a = inc(a);

//        Figure f1 = new Figure(10.000000001, 20, "red");
//        Figure f2 = new Figure(10.000000001, 20, "red");
//        Figure f3 = new Figure(10.000000001, 20, "red");

        // f1 и f2 и f3 равны

        // Figure f4 = f3;
        // f4 и f3 идентичны ( ссылки f3 и f4 одинаковы )


        // System.out.println( f1.equals( f2 ) );
//        System.out.println( f1.equals( f2 ) );
//
//        f.move(100, 200);
//        System.out.println( f );
//
//      String s = "...";
        Random rnd = new Random();
        Random r2 = null;
        Random r3;


        Figure f = new Circle();
               f = new Square();

        Circle circles[] = new Circle[10];
        Square squares[] = new Square[10];

        Figure figures[] = new Figure[20];

        for (int i = 0; i < circles.length; i++){
            if ( rnd.nextBoolean() == true )
                figures[i] = new Circle(rnd.nextDouble(0.01, 100));
            else
                figures[i] = new Square(rnd.nextDouble(0.01, 100));
        }

        double S = 0.0;


        // Динамический полиморфизм
        for (int i = 0; i < circles.length; i++) {
            S+=figures[i].area();
            // автоматические определяется нужная реализация метода area
            // из Circle или из Area

            // Ошибка: метод setRadius есть только в Circle
            // figures[i].setRadius(7.0);
        }

        System.out.printf("S = %.2f", S);

//        for (int i = 0; i < circles.length; i++) {
//            circles[i] = new Circle( rnd.nextDouble(0.01, 100) );
//        }
//
//        for (int i = 0; i < squares.length; i++) {
//            squares[i] = new Square( rnd.nextDouble(0.01, 100) );
//        }



//        for (int i = 0; i < circles.length; i++) {
//            S += circles[i].area();     }
//
//        for (int i = 0; i < squares.length; i++) {
//            S += squares[i].area();
//        }




//
//        c1.move(11231, 123123);
//        System.out.println( c1.toString() );
//        System.out.println( c1.getRadius() );
//
//        s1.move(122, 544);
//        System.out.println( s1.toString() );


    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("Домашнее задание. Циклы");

        System.out.println("Задача 1");
        for (int i=1; i<10; i++){
            System.out.println(i);
        }

        System.out.println("Задача 2");
        for (int j=10; j>1; j--){
            System.out.println(j);
        }

        System.out.println("Задача 3");
        for (int k=0; k<17; k=k+2){
            System.out.println(k);
        }

        System.out.println("Задача 4");
        for (int a=10; a>-10; a--){
            System.out.println(a);
        }

        System.out.println("Задача 5");
        for (int year=1904; year<2096; year=year+4){
            System.out.println(year+ "год является високосным");
        }

        System.out.println("Задача 6");
        for (int b=7; b<99; b=b+7){
            System.out.println(b);
        }

        System.out.println("Задача 7");
        for (int c=1; c<513; c=c*2){
            System.out.println(c);
        }

        System.out.println("Задача 8");
        int money=29000;
        int total=money;
        for (int month=1; month<13; month++){
            System.out.println("Месяц "+month+", сумма накоплений равна "+total+" рублей");
            total=total+money;
        }

        System.out.println("Задача 9");
        int salary = 29000;
        int total2 = 0;
        for (int i = 1; i < 13; i++) {
            total2 = total2 + total2/100;
            total2 = total2 + salary;
            System.out.println("Месяц " + i + " Итого " + total2);
        }

        System.out.println("Задача 10");
        int f = 0;
        for (int d = 1; d < 11; d++){
            f = d * 2;
            System.out.println(f);
        }
    }
}
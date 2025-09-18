package org.example;

import java.sql.SQLOutput;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Students> studentsList = List.of(
                new Students(1, "Андрей", 16, 5),
                new Students(2, "Олег", 20, 4),
                new Students(3, "Мария", 21, 3),
                new Students(4, "Вячеслав", 19, 5)
        );
        List<Students> filterMore18 = studentsList.stream()
                .filter(students -> students.getAge() > 18)
                .collect(Collectors.toList());
        System.out.println("Список студентов старше 18 лет:");
        filterMore18.stream().map(students -> students.getName() + " " + students.getAge()).forEach(System.out::println);

        List<Students> sortedStudent = studentsList.stream()
                .sorted(Comparator.comparing(Students::getGrade).reversed())
                .collect(Collectors.toList());
        System.out.println("Сортировка студентов по оценкам в порядке убывания:");
        sortedStudent.forEach(i -> System.out.println((i.getName() + " оценка " + i.getGrade())));
        System.out.println("Средняя оценка:" + studentsList.stream().map(Students::getGrade).collect(Collectors.averagingInt(a -> a)));



/*
        Scanner in = new Scanner(System.in);
        double m = 0;
        double n = 0;
        int a = 0;
        int b = 0;
        System.out.println( "Введите a:");
        a = in.nextInt();
        System.out.println( "Введите b:");
        b = in.nextInt();

        if ( a >= b ) {
            n = Math.cbrt(a-b);
        }
        if ( a < b ) {
            n =  Math.pow(a,2) + ((a - b) / Math.sin(Math.toRadians(a - b)));
        }
        if (n < b) {
            m = ((n + a) / -b ) + Math.sqrt(Math.pow(Math.sin(Math.toRadians(a)),2) -Math.cos(Math.toRadians(n)));
        }
        if (n == b) {
            m = Math.pow(b,2) - Math.tan(Math.toRadians(n * a));
        }
        if (n > b) {
            m = Math.pow(b,3) + n * Math.pow(a,2);
        }
        System.out.println( "m = " + m);
        System.out.println( "n = " + n);
*/
    }
}


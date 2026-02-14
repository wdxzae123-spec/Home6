//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    System.out.println("Задание 1");
    for (int i = 1; i <= 10; i++) {
        System.out.println("Значение " + i);
    }
    System.out.println("Задание 2");
    for (int i1 = 10; i1 > 0; i1--) {
        System.out.println("Значение " + i1);
    }
    System.out.println("Задание 3");
    for (int i2 = 0; i2 < 18; i2 = i2 + 2) {
        System.out.println("Чётные числа= " + i2);
    }
    System.out.println("Задание 4");
    for (int i3 = 10; i3 >= -10; i3--) {
        System.out.println("Число " + i3);
    }
    System.out.println("Задание 5");
    for (int i4 = 1904; i4 <= 2096; i4 = i4 + 4) {
        System.out.println(i4 + " год является високосным");
    }
    System.out.println("Задание 6");
    for (int i5 = 7; i5 <= 98; i5 = i5 + 7) {
        System.out.println(i5);
    }
    System.out.println("Задание 7");
    for (int i6 = 1; i6 <= 512; i6 = i6 * 2) {
        System.out.println(i6);
    }
    System.out.println("Задание 8");
    int solary = 29000;
    int total = 0;
    for (int i6 = 0; i6 <= 12; i6++) {
        total = total + solary;
        System.out.println("Месяц " + i6 + " сумма накомплений равна " + total + " рублей");
    }
    System.out.println("Задача 9");
    System.out.println("Задание 8");
    int solary1 = 29000;
    int total1 = 0;
    for (int i7 = 0; i7 <= 12; i7++) {
        total1= total1+ total1/100;
        total1 = total1 + solary1;
        System.out.println("Месяц " + i7 + " сумма накомплений равна " + total1 + " рублей");
    }
    System.out.println("Задача 10");
    for (int i7 = 1; i7 <= 10;  i7++) {
        System.out.println("2*"+i7+"="+(i7*2));
    }
}

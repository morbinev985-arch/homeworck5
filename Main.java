//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        int clientOS = 0;
        System.out.println("Установите версию приложения для iOS по ссылке");
        if (clientOS == 1) ;
        System.out.println("Установите версию приложения для Android по ссылке");

        System.out.println("Задача 2");

        int clientDeviceYear = 2014;
        if (clientDeviceYear >= 2015 && clientOS == 0) ;
        System.out.println("Установите версию приложения для iOS по ссылке");
        if (clientDeviceYear >= 2015 && clientOS == 1) ;
        System.out.println("Установите версию приложения для Android по ссылке");
        if (clientDeviceYear < 2015 && clientOS == 0) ;
        System.out.println("Установите облегчённую версию приложения для iOS по ссылке");
        if (clientDeviceYear < 2015 && clientOS == 1) ;
        System.out.println("Установите облегчённую версию приложения для Android по ссылке");

        System.out.println("Задача 3");

                int year = 2021;
                if (year > 1584)
                    if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
                        System.out.println(year + " год является високосным");
                    else
                        System.out.println(year + " год не является високосным");

                else
                    System.out.println("Год должен быть больше 1584");

        System.out.println("Задача 4");

        int deliveryDistance = 95;
        if (deliveryDistance <= 20) ;
        System.out.println("Доставка сутки");
        if (deliveryDistance > 20 && deliveryDistance <= 60) ;
        System.out.println("Доставка 2 суток");
        if (deliveryDistance > 60 && deliveryDistance <= 100) ;
        System.out.println("Доставка 3 суток");
        if (deliveryDistance > 100) ;
        System.out.println("Доставки нет");

        System.out.println("Задача 5");

                int monthNumber = 12;
                if (monthNumber > 12) {
                    System.out.println("Ошибка: номер месяца не может быть больше 12");
                    return;
                }
                switch (monthNumber) {
                    case 12:
                    case 1:
                    case 2:
                        System.out.println("Зима");
                        break;
                    case 3:
                    case 4:
                    case 5:
                        System.out.println("Весна");
                        break;
                    case 6:
                    case 7:
                    case 8:
                        System.out.println("Лето");
                        break;
                    case 9:
                    case 10:
                    case 11:
                        System.out.println("Осень");
                        break;
                    default:
                        System.out.println("Неверный номер месяца");
                        System.out.println("end");
                }
            }
        }





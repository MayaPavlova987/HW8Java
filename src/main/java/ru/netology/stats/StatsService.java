
package ru.netology.stats;

public class StatsService {

    public long totalSale(long[] sales) {
        long total = 0;
        for (int i = 0; i < sales.length; i++) {
            total += sales[i];
        }
        return total;

    }

    public long averageSale(long[] sales) {
        long total = 0;
        for (int i = 0; i < sales.length; i++) {
            total += sales[i]; //считаем сумму всех продаж
        }
        long average = total / 12; //вычисляем среднее за месяц
        return average;
        // public long averageSale(long[]sales){
        // return totalSale(sales)/12; вызываем сумму продаж и сразу делим на 12 получая среднее(второй способ)     }
    }

    public int monthMaxSales(long[] sales) { //numberOfMonthMaxSales
        int monthMaxSales = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[monthMaxSales]) {
                monthMaxSales = i;
            }
        }
        return monthMaxSales + 1;
    }

    public int monthMinSales(long[] sales) {
        int monthMinSales = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[monthMinSales]) {
                monthMinSales = i;
            }
        }
        return monthMinSales + 1;
    }

    public int monthBelowAverage(long[] sales) {
        int counter = 0; //заводим счетчик
        long average = averageSale(sales); // вычисляем среднюю сродажу, берем ее из предыдущей
        for (long sale : sales) { // пишем условия (если очередная продажа < средней, увеличиваем счетчик на 1)
            if (sale < average) {
                counter++;
            }
        }
        return counter;
    }

    public int monthHigherAverage(long[] sales) {
        int counter = 0;
        long average = averageSale(sales);
        for (long sale : sales) {
            if (sale > average) {
                counter++;
            }
        }
        return counter;

    }
}




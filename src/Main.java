void main() {

    System.out.println("\n--Task 1--");

    int firstFriday = 1;

    for (int i = 1; i <= 31; i++) {
        if (i == firstFriday || (i - firstFriday) % 7 == 0) {
            System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
        }
    }

    System.out.println("\n--Task 2--");

    int runnerDistance = 0;

    System.out.println("\n--Task 2.1--");

    runnerDistance = 0;

    do {
        runnerDistance += 500;
        System.out.println("Держитесь! Осталось " + (42195 - runnerDistance) + " метров");
    } while (runnerDistance < 42195);

    System.out.println("\n--Task 2.2--");

    runnerDistance = 0;

    for (; runnerDistance <= 42195; ) {
        runnerDistance += 500;
        System.out.println("Держитесь! Осталось " + (42195 - runnerDistance) + " метров");
    }

    System.out.println("\n--Task 3--");

    System.out.println("\n--Task 3.1--");

    int budget = 1450;
    int day = 1;

    while (budget >= 100) {
        if (day % 5 == 0) {
            day++;
            continue;
        }
        day++;
        budget -= 100;
    }
    System.out.println("Автомобиль можно оставить на " + day + " дней");

    System.out.println("\n--Task 3.2--");

    budget = 1450;
    day = 1;

    for (; budget >= 100; ) {
        if (day % 5 == 0) {
            day++;
            continue;
        }
        day++;
        budget -= 100;
    }
    System.out.println("Автомобиль можно оставить на " + day + " дней");

    System.out.println("\n--Task 4--");

    short month = 0;
    int total = 0;

    while (true) {
        month++;
        total += 15000;

        if (month % 6 == 0) {
            total *= 1.07f;
        }

        System.out.println(month + "-й месяц. Накопленная сумма равна " + total);

        if (total >= 12000000) {
            break;
        }
    }

    System.out.println("\n--Task 5--");

    byte charge = 20;
    byte minute = 0;
    byte overheats = 0;

    while (charge < 100) {
        if (overheats > 3) {
            System.out.println("\nЗарядка прекращена. Текущий заряд: " + charge + "%");
            break;
        } else {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("\nПерегрев!");
                minute += 2;
                continue;
            }
            charge += 2;
        }
    }
    System.out.println("Время зарядки смартфона: " + minute + " минут");
}
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public final class Main {
    public static void main(String[] args) {
        try {
            WeatherCondition initial = args.length == 0 ? WeatherCondition.CLEAR
                    : WeatherCondition.valueOf(args[0].toUpperCase(Locale.ROOT));
            Random random = args.length < 2 ? new Random() : new Random(Long.parseLong(args[1]));
            double capacity = args.length < 3 ? 1200 : Double.parseDouble(args[2]);
            run(initial, random, capacity);
        } catch (IllegalArgumentException ex) {
            System.out.println("Проверьте параметры: CLEAR|SNOW|STORM [целое зерно] [грузоподъёмность в кг > 0].");
        }
    }

    private static void run(WeatherCondition initial, Random random, double capacity) {
        Base camp = new Base("Главная база", new Coordinates(-79, 160));
        Base bay = new Base("Мак-Мердо", new Coordinates(-77.85, 166.67));
        Base field = new Base("Лагерь Лейка", new Coordinates(-80, 153));
        double distance = camp.coordinates().distanceTo(bay.coordinates());
        Weather weather = new Weather(initial, random);
        Radio headquarters = new Radio("Штаб", true, 1200);
        Radio cockpit = new Radio("Борт №5", true, 1200);
        Commander commander = new Commander("Начальник экспедиции", camp, headquarters);
        Researcher douglas = new Researcher("Дуглас", camp, true);
        Researcher thorfinnsen = new Researcher("Торфинсен", camp, true);
        Researcher lake = new Researcher("Лейк", field, false);
        Pilot pilot = new Pilot("Шерман", bay, weather);
        Sailor first = new Sailor("Гунарсонн", bay);
        Sailor second = new Sailor("Ларсен", bay);
        Aircraft plane = new Aircraft("Транспортный №5", bay, capacity, true);
        List<ExpeditionMember> team = new ArrayList<>(List.of(commander, douglas, thorfinnsen, pilot, first, second));

        System.out.println("18:00. На главной базе.");
        double lakeDistance = camp.coordinates().distanceTo(field.coordinates());
        if (!headquarters.tuneTo(lake.radio(), lakeDistance)) commander.assessSituation();
        commander.call(douglas.radio(), 0, "Предлагаю начать поиски.");
        commander.call(thorfinnsen.radio(), 0, "Нам нужен пятый самолёт.");
        commander.organizeRescue();
        if (!commander.rescueOrdered()) return;
        commander.call(cockpit, distance, "Шерман, вылетайте к нам с обоими матросами.");
        commander.call(lake.radio(), lakeDistance, "Лейк, приём!");
        plane.refuel(800);
        pilot.prepareAircraft(plane);
        for (ExpeditionMember member : List.of(pilot, first, second)) plane.board(member);

        System.out.println("19:30. Сводка в заливе Мак-Мердо: " + weather + ".");
        int delay = 0;
        while (true) {
            try {
                pilot.fly(plane, camp);
                break;
            } catch (FlightNotPossibleException ex) {
                System.out.println(ex.getMessage());
                if (weather.isSafeForFlight() || delay == 2) {
                    System.out.println("Группа остаётся в Мак-Мердо до следующего решения штаба.");
                    return;
                }
                delay++;
                weather.changeCondition();
                System.out.println("Через час новая сводка: " + weather + ".");
            }
        }
        // По мере приближения к базе дальность связи достаточна.
        if (cockpit.tuneTo(headquarters, distance)) {
            cockpit.transmit("Курс держим, полёт проходит спокойно.");
            cockpit.transmit("Вижу огни базы, захожу на посадку.");
        }
        System.out.printf("%02d:00. Посадка.%n", delay);
        plane.land();
        System.out.println("На совещании решено лететь за Лейком всей группой, с санями и собаками.");
        for (ExpeditionMember member : team) member.performDuty();
        if (!tryLoad(first, plane, new Cargo("сани", 120))) return;
        if (!tryLoad(second, plane, new Cargo("снаряжение", 250 + random.nextInt(51)))) return;
        System.out.printf("%02d:00. Группа ложится отдыхать.%n", 2 + delay);
        for (ExpeditionMember member : team) member.rest(4);
        System.out.printf("%02d:00. Сборы продолжаются.%n", 6 + delay);
        if (!tryLoad(second, plane, new Cargo("упряжка собак", 210))) return;
        System.out.println("Груз закреплён. Поисковая группа закончила сборы.");
    }

    private static boolean tryLoad(Sailor sailor, Aircraft plane, Cargo cargo) {
        try {
            sailor.loadCargo(plane, cargo);
            return true;
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage() + ". На земле остаётся груз: " + cargo
                    + ". На борту: " + plane.loadWeight() + " кг. Группа пересматривает список.");
            return false;
        }
    }
}

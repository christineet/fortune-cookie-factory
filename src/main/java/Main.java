import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> goodPredictions = Arrays.asList(
                "Вас ждёт успех!",
                "Любовь уже рядом",
                "Деньги скоро придут"
        );

        List<String> badPredictions = Arrays.asList(
                "Будьте осторожны",
                "Не доверяйте сегодня",
                "Сегодня будет дождь"
        );

        // Создаём фабрику для хороших предсказаний
        OvercomplicatedCookieFactory factory =
                new OvercomplicatedCookieFactory(goodPredictions, badPredictions, true);

        // Печём печеньки
        System.out.println(factory.bakeFortuneCookie());
        System.out.println(factory.bakeFortuneCookie());
        System.out.println(factory.bakeFortuneCookie());

        System.out.println("Всего испечено: " + factory.getCookiesCreated());
    }
}

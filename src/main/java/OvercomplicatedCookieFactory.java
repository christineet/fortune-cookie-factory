import java.util.List;
import java.util.Random;

public class OvercomplicatedCookieFactory {
    private int cookiesCreated = 0;
    private final List<String> positiveTexts;
    private final List<String> negativeTexts;
    private final boolean isPositive;
    // Класс Random используется, чтобы возвращать случайное предсказание из списка.
    private final Random rnd = new Random();

    public OvercomplicatedCookieFactory(
            List<String> positiveTexts,
            List<String> negativeTexts,
            boolean isPositive
    ) {
        this.positiveTexts = positiveTexts;
        this.negativeTexts = negativeTexts;
        this.isPositive = isPositive;
    }

    // Печём печеньку!
    public String bakeFortuneCookie() {
        StringBuilder cookieBuilder = new StringBuilder();

        // Увеличиваем счётчик печенек:
        this.incrementNumberOfCookiesCreated();

        // Возвращаем хорошее или плохое предсказание:
        if (isPositive) {
            // Выбираем случайное хорошее предсказание
            String prediction = getRandomPrediction(positiveTexts);
            cookieBuilder.append("Предсказание: ").append(prediction);
        } else {
            // Выбираем случайное плохое предсказание
            String prediction = getRandomPrediction(negativeTexts);
            cookieBuilder.append("Предсказание: ").append(prediction);
        }

        // Добавляем информацию о номере печеньки
        cookieBuilder.append("\nПеченька №").append(cookiesCreated);

        return cookieBuilder.toString();
    }

    // Метод для получения случайного предсказания из списка
    private String getRandomPrediction(List<String> predictions) {
        if (predictions == null || predictions.isEmpty()) {
            return "Нет предсказаний.";
        }
        int index = rnd.nextInt(predictions.size());
        return predictions.get(index);
    }

    // Приватный метод для увеличения счётчика
    private void incrementNumberOfCookiesCreated() {
        cookiesCreated++;
    }

    // Геттер для количества созданных печенек
    public int getCookiesCreated() {
        return cookiesCreated;
    }

    // Метод для сброса счётчика (если нужно)
    public void resetCounter() {
        cookiesCreated = 0;
    }
}

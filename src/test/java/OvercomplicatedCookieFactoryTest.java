import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Collections;

public class OvercomplicatedCookieFactoryTest {
    private OvercomplicatedCookieFactory cookieFactory;

    @BeforeEach
    public void beforeEach() {
        cookieFactory = new OvercomplicatedCookieFactory(
                Collections.singletonList("Вам повезёт!"),
                Collections.singletonList("Сегодня будет дождь."),
                true
        );
    }

    @Test
    public void shouldReturnPositiveCookie() {
        // Сначала проверяем счетчик = 0
        Assertions.assertEquals(0, cookieFactory.getCookiesCreated());

        String cookieText = cookieFactory.bakeFortuneCookie();

        // Проверяем полный формат
        Assertions.assertEquals("Предсказание: Вам повезёт!\nПеченька №1", cookieText);

        // Проверяем счетчик после создания
        Assertions.assertEquals(1, cookieFactory.getCookiesCreated());
    }

    @Test
    public void shouldIncreaseCounterByOneAfterCookieBaked() {
        // Проверяем несколько вызовов
        Assertions.assertEquals(0, cookieFactory.getCookiesCreated());

        cookieFactory.bakeFortuneCookie();
        Assertions.assertEquals(1, cookieFactory.getCookiesCreated());

        cookieFactory.bakeFortuneCookie();
        Assertions.assertEquals(2, cookieFactory.getCookiesCreated());

        cookieFactory.bakeFortuneCookie();
        Assertions.assertEquals(3, cookieFactory.getCookiesCreated());
    }

    @Test
    public void shouldReturnNegativeCookieWhenFactoryIsNegative() {
        // Создаем отдельную фабрику для негативных предсказаний
        OvercomplicatedCookieFactory negativeFactory = new OvercomplicatedCookieFactory(
                Collections.singletonList("Вам повезёт!"),
                Collections.singletonList("Сегодня будет дождь."),
                false
        );

        String cookieText = negativeFactory.bakeFortuneCookie();
        Assertions.assertTrue(cookieText.contains("Сегодня будет дождь."));
    }
}

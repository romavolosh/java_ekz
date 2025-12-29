public class WeatherMonitoringSystem {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=".repeat(70));
        System.out.println("🌤️  СИСТЕМА МОНІТОРИНГУ ПОГОДИ");
        System.out.println("=".repeat(70));
        System.out.println();

        WeatherData weatherData = new WeatherData();

        CurrentWeatherDisplay currentDisplay = new CurrentWeatherDisplay("Дисплей 1: Поточна погода");
        WeatherStatsDisplay statsDisplay = new WeatherStatsDisplay("Дисплей 2: Статистика");

        weatherData.addObserver(currentDisplay);
        weatherData.addObserver(statsDisplay);

        System.out.println("\n✅ Дисплеї підписані на оновлення");
        System.out.println();

        System.out.println("--- ТЕСТ 1: Надходження нових погодних даних ---");
        weatherData.setWeatherData(15.5f, 60.0f, 760.0f);
        Thread.sleep(1000);

        System.out.println("\n--- ТЕСТ 2: Новий цикл оновлення погоди ---");
        weatherData.setWeatherData(18.0f, 55.0f, 762.0f);
        Thread.sleep(1000);

        System.out.println("\n--- ТЕСТ 3: Змінення температури ---");
        weatherData.setWeatherData(20.5f, 50.0f, 761.0f);
        Thread.sleep(1000);

        System.out.println("\n--- ТЕСТ 4: Тестування Proxy кешування ---");
        WeatherDataProxy proxy = new WeatherDataProxy(weatherData);
        System.out.println("✅ Proxy створено та підписано");
        
        System.out.println("\n📍 Отримання даних з кешу Proxy:");
        System.out.println("   Температура: " + String.format("%.1f", proxy.getTemperature()) + "°C");
        System.out.println("   Вологість: " + String.format("%.1f", proxy.getHumidity()) + "%");
        System.out.println("   Тиск: " + String.format("%.1f", proxy.getPressure()) + " мм рт.ст.");

        System.out.println("\n⏳ Чекаю 6 секунд для перевірки істечення кешу...");
        Thread.sleep(6000);
        
        System.out.println("\n📍 Спроба отримати дані, коли кеш застарілий:");
        System.out.println("   Температура: " + String.format("%.1f", proxy.getTemperature()) + "°C");

        System.out.println("\n--- ТЕСТ 5: Видалення спостерігача ---");
        weatherData.removeObserver(currentDisplay);
        System.out.println("📍 Дисплей 1 видалено");
        
        System.out.println("\n📊 Новий цикл оновлення (без Дисплею 1):");
        weatherData.setWeatherData(22.0f, 45.0f, 763.0f);

        System.out.println("\n" + "=".repeat(70));
        System.out.println("✅ Тестування завершено!");
        System.out.println("=".repeat(70));
    }
}

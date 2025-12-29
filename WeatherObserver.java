public interface WeatherObserver {
    /**
     * Метод, який викликається при оновленні погодних даних
     * 
     * @param temperature температура в градусах Цельсія
     * @param humidity вологість у відсотках
     * @param pressure тиск у мм рт. ст.
     */
    void update(float temperature, float humidity, float pressure);
}

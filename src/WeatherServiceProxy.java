public class WeatherServiceProxy implements WeatherService {
    private final WeatherService realService;
    private String cachedData;
    private boolean cacheValid;

    public WeatherServiceProxy(WeatherService realService) {
        this.realService = realService;
        this.cachedData = null;
        this.cacheValid = false;
    }

    @Override
    public String getWeatherData() {
        System.out.println("Запит на погодні дані");

        if (cacheValid && cachedData != null) {
            System.out.println("Повернення актуальних даних з кешу");
            return cachedData;
        }

        System.out.println("Кеш неактуальний");
        cachedData = realService.getWeatherData();

        System.out.println("Оновлення кешу");
        cacheValid = true;

        return cachedData;
    }

    public void invalidateCache() {
        System.out.println("Перевірка актуальності кешу");
        cacheValid = false;
    }
}

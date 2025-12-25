public class WeatherClient implements WeatherObserver {
    private final String name;

    public WeatherClient(String name) {
        this.name = name;
    }

    @Override
    public void update(String weatherData) {
        System.out.println("[WeatherClient: " + name + "] Отримав update: " + weatherData);
    }
}

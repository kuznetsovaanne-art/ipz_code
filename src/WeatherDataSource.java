public class WeatherDataSource implements WeatherService{
    @Override
    public String getWeatherData() {
        System.out.println("Отримання погодних даних з джерела");
        return "Rainy";
    }
}

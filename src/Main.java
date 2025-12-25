public class Main {
    public static void main(String[] args) {
        System.out.println("Система моніторингу погоди.");

        WeatherStation station = new WeatherStation();

        WeatherObserver client1 = new WeatherClient("Клієнт 1");
        WeatherObserver client2 = new WeatherClient("Клієнт 2");

        station.attach(client1);
        station.attach(client2);

        WeatherService dataSource = new WeatherDataSource();
        WeatherServiceProxy proxy = new WeatherServiceProxy(dataSource);

        System.out.println("Дані отримані через Proxy");
        String dataFromProxy = proxy.getWeatherData();

        System.out.println("Передача даних у WeatherStation і виклик сповіщення");
        station.setWeatherData(dataFromProxy);

        System.out.println("Демонстрація повторного запиту через Proxy");
        proxy.getWeatherData();

        System.out.println("Подання запит на актуалізацію кешу");
        proxy.invalidateCache();
        proxy.getWeatherData();

    }
}
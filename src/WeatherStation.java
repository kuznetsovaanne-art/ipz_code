import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements WeatherSubject {
    private final List<WeatherObserver> observers = new ArrayList<>();
    private String currentWeatherData = "Немає даних";

    public void setWeatherData(String newData) {
        System.out.println("Оновлення погодних даних");
        this.currentWeatherData = newData;
        notifyObservers();
    }

    @Override
    public void attach(WeatherObserver observer) {
        System.out.println("Додання підписника");
        observers.add(observer);
    }

    @Override
    public void detach(WeatherObserver observer) {
        System.out.println("Видалення підписника");
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        System.out.println("Сповіщення підписників");
        for (WeatherObserver observer : observers) {
            observer.update(currentWeatherData);
        }
    }
}

package views;

import java.util.List;
import models.Car;
import services.CarService;
import utils.ConsoleUtil;

public class CarView extends BaseView {

    private final CarService carService;
    private final ConsoleUtil console;

    public CarView(CarService carService, ConsoleUtil console) {
        this.carService = carService;
        this.console = console;
    }

    public void display() {
        displayHeader("Katalog Mobil");

        List<Car> cars = carService.getAllCars();

        if (cars.isEmpty()) {
            ConsoleUtil.PrintlnWithSpacing("Belum ada mobil yang terdaftar.");
        } else {
            for (Car car : cars) {
                System.out.println();
                car.displayInfo();
                System.out.println();
            }
        }

        displayFooter();
        console.pause("Tekan Enter untuk kembali ke menu utama...");
    }
}

public class Main{

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        int count = 0;
        for(Car car : cars) {
            if(car.getCarBrand().equalsIgnoreCase(brend)) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;
        for(Car car : cars) {
            if(car.getBrand().equalsIgnoreCase(brend)) {
                result[index++] = car;
            }
        }
        return result;
    }
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int currentYear = 2025;
        int count = 0;
        for(Car car : cars){
            if (car.gerBrand().equalsIgnoreCase(brend) && (currentYear - car.gerYear()) > years) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;
        for(Car car : cars) {
            if(car.gerBrand().egualsIgnoreCase(brend) && (currentYear - car.getYear()) > years) {
                result[index++] = car;
            }
        }
        return result;
    }

    public static void main(String[] args){
        Car[] cars = {
            new Car(1, "Honda", "Legend", 2010, "Grey",4000000,"A100AA"),
            new Car(2, "Toyota", "Corolla", 2021, "Black", 2000000, "B200BB"),
            new Car(3, "Mercedec", "C180", 2017, "White", 2500000,"C300CC"),
            new Car(4, "Honda", "Civic", 2013, "Blue", 2000000, "D400DD")
        };

        Car[] hondaCars = gerCarByBrend(cars, "Honda");
        System.out.println("Honda cars found: " + hondaCars.length); 

        Car[] oldHondaCars = getCarByBrendAndYearOperational(cars, "Honda", 5);
        System.out.println("Honda cars older than 5 years: " + oldHondaCars.length);
    }
}



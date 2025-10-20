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

    public static void main(String[] args){
        Car[] cars = {
            new Car(1, "Honda", "Legend", 2020, "Grey",4000000,"A100AA"),
            new Car(2, "Toyota", "Corolla", 2021, "Black", 2000000, "B200BB"),
            new Car(3, "Mercedec", "C180", 2017, "White", 2500000,"C300CC")
        };

        Car[] hondaCars = gerCarByBrend(cars, "Honda");
        System.out.println("Honda cars found: " + hondaCars.length); 
    }
}



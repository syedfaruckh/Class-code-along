/**
 * Keeps track of mileage and fuel data for vehicles as they drive. We will identify
 * flaws and shortcomings in this approach and rewrite it in an object-oriented way.
 * @author 
 * @version 1.0
 * @since 2025-09
 */

 public class VehicleDriver {

    public static void main(String [] args) {

        Vehicle vehicle1 = new Vehicle("Honda", "CRV", 2016, 5430.5, 14.5, 15.3, 28.5);

        System.out.printf("%d %s %s: Total Mileage: %.1f, Fuel: %.1f/%.1f, MPG: %.1f\n",
                        vehicle1.getYear(),
                        vehicle1.getMake(),
                        vehicle1.getModel(),
                        vehicle1.getMileage(),
                        vehicle1.getCurrentFuel(),
                        vehicle1.getFuelCapacity(),
                        vehicle1.getFuelEfficiency()
                        );

            // data for vehicle 2
        Vehicle vehicle2 = new Vehicle("Bugatti", "Chiron Super Sport", 
                                        2024, 200.5, 3.0, 26.4, 8.0);

         System.out.printf("%d %s %s: Total Mileage: %.1f, Fuel: %.1f/%.1f, MPG: %.1f\n",
                        vehicle2.getYear(),
                        vehicle2.getMake(),
                        vehicle2.getModel(),
                        vehicle2.getMileage(),
                        vehicle2.getCurrentFuel(),
                        vehicle2.getFuelCapacity(),
                        vehicle2.getFuelEfficiency()
                        );
                        
        /* 
            // drive vehicle 1 150 miles
            // check that I have enough gas
        double fuelNeeded = 150 / vehicle1FuelEfficiency;
            // if I need more gas than I have, just travel as far as I can
        if (fuelNeeded > vehicle1CurrentFuel) {
            vehicle1TotalMileage += vehicle1CurrentFuel / vehicle1FuelEfficiency;
            vehicle1CurrentFuel = 0.0;
        }
            // otherwise travel that much
        else {
            vehicle1TotalMileage += 150;
            vehicle1CurrentFuel -= fuelNeeded;
        }

            // print out
        System.out.println("Driving 150 miles with vehicle 1");
        System.out.printf("%d %s %s: Total Mileage: %.1f, Fuel: %.1f/%.1f, MPG: %.1f\n",
                        vehicle1Year,
                        vehicle1Make,
                        vehicle1Model,
                        vehicle1TotalMileage,
                        vehicle1CurrentFuel,
                        vehicle1FuelCapacity,
                        vehicle1FuelEfficiency
                        );


        // Drive 25 miles with vehicle 2 - should probably check if I have enough fuel. 
        fuelNeeded = 25 / vehicle2FuelEfficiency;
        vehicle2TotalMileage += 25;
        vehicle2CurrentFuel -= fuelNeeded;

        System.out.println("Driving 25 miles with vehicle 2");
         System.out.printf("%d %s %s: Total Mileage: %.1f, Fuel: %.1f/%.1f, MPG: %.1f\n",
                        vehicle2Year,
                        vehicle2Make,
                        vehicle2Model,
                        vehicle2TotalMileage,
                        vehicle2CurrentFuel,
                        vehicle2FuelCapacity,
                        vehicle2FuelEfficiency
                        );            
    */
    }
 }
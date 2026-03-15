public class Main 
{
    public static void main(String[] args) 
    {
        Vehicle Cretaprototype = new Creta("knight", "Diesel", 1400000);

        Vehicle suvPrototype = new Suv("XUV 700", "Petrol", 2000000);

        System.out.println("--- Creta Section ---");
        System.out.println("\n\nOriginal Creta:");
        Cretaprototype.showDetails();

        Vehicle clonedCreta = Cretaprototype.clone();

        clonedCreta.price = 2200000;

        System.out.println("\n\nCloned & Modified Creta:");
        clonedCreta.showDetails();

        System.out.println("\n\n--- SUV Section ---");
        System.out.println("Original SUV:");
        suvPrototype.showDetails();

        
        Vehicle clonedSuv = suvPrototype.clone();
        clonedSuv.price = 2500000; 

        System.out.println("\nCloned SUV (Modified Price):");
        clonedSuv.showDetails();
    }
}
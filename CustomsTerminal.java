class CustomsTerminal {

    public static void inspectCargo(CargoBay<? extends Cargo> bay) {
        System.out.println("Досмотр грузов:");
        for (int i = 0; i < bay.getSize(); i++) {
            Cargo cargo = bay.get(i);
            System.out.println("  - " + cargo.getName());
        }
    }

    public static void loadHumanitarianApples(CargoBay<? super Fruit> bay) {
        bay.add(new Fruit("Яблоко", 0.2, "зеленое"));
        bay.add(new Fruit("Яблоко", 0.15, "красное"));
        bay.add(new Fruit("Яблоко", 0.23, "зеленое"));
        System.out.println("Загружено 3 партии  яблок");
    }

    public static void transferCargo(CargoBay<?> source, CargoBay<?> destination) {
        int transferredCount = 0;

        for (int i = 0; i < source.getSize(); i++) {
            Object item = source.get(i);
            destination.add(item);
            transferredCount++;
        }

        System.out.println("Перегружено " + transferredCount + " единиц груза");
    }
}

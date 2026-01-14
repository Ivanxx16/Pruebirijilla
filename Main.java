public class Main {
    public static void main(String[] args) {
        // Crea un paquete
        Package<String> p = new Package<>("ENV001", "Laptop", PackageType.FRAGILE, 5);
        System.out.println("Paquete: " + p);

        RouteManager<Package<String>> ruta = new RouteManager<>();
        ruta.add(p);
        System.out.println("Actual: " + ruta.getCurrent());

        HashTable<String, Package<String>> inv = new HashTable<>(10);
        inv.put("ENV001", p);
        System.out.println("Hash: " + inv.get("ENV001"));

        System.out.println("OK");
    }
}
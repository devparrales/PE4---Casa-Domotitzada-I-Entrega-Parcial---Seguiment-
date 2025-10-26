import java.util.Scanner;

public class casadomotitzada {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean llumEncesa = false;
        boolean persianaPujada = false;
        boolean roombaEncesa = false;
        boolean temperaturaActiva = false;
        boolean exit = false;

        while (!exit) {
            mostrarMenuPrincipal();
            int opcio = scanner.nextInt();

            switch (opcio) {
                case 1:
                    llumEncesa = controlLlums(scanner, llumEncesa);
                    break;
                case 2:
                    persianaPujada = controlPersianes(scanner, persianaPujada);
                    break;
                case 3:
                    roombaEncesa = controlRoomba(scanner, roombaEncesa);
                    break;
                case 4:
                    temperaturaActiva = controlTemperatura(scanner, temperaturaActiva);
                    break;
                case 5:
                    System.out.println("Sortint del programa...");
                    exit = true;
                    break;
                default:
                    System.out.println("Opció no vàlida, torna-ho a provar.");
            }

            if (!exit) mostrarEstatGeneral(llumEncesa, persianaPujada, roombaEncesa, temperaturaActiva);
        }

        scanner.close();
    }


    public static void mostrarMenuPrincipal() {
        System.out.println("Benvingut al sistema domòtic");
        System.out.println("1. Control llums");
        System.out.println("2. Control persianes");
        System.out.println("3. Controlar Roomba");
        System.out.println("4. Controlar temperatura");
        System.out.println("5. Sortir");
        System.out.print("Escull una opció: ");
    }

    public static boolean controlLlums(Scanner scanner, boolean llumEncesa) {
        System.out.println("Control de Llums");
        System.out.println("1. Comprovar estat");
        System.out.println("2. Apagar o encendre");
        System.out.println("3. Control lluminositat");
        System.out.print("Escull una opció: ");
        int opcio = scanner.nextInt();

        switch (opcio) {
            case 1:
                if (llumEncesa)
                    System.out.println("La llum està encesa.");
                else
                    System.out.println("La llum està apagada.");
                break;
            case 2:
                llumEncesa = !llumEncesa;
                if (llumEncesa)
                    System.out.println("Has encès la llum.");
                else
                    System.out.println("Has apagat la llum.");
                break;
            case 3:
                System.out.println("Posa la lluminositat que tu vulguis.");
                break;
            default:
                System.out.println("Opció no vàlida al menú de llums.");
        }
        return llumEncesa;
    }

    public static boolean controlPersianes(Scanner scanner, boolean persianaPujada) {
        System.out.println("Control de Persianes");
        persianaPujada = !persianaPujada;
        if (persianaPujada)
            System.out.println("Has pujat la persiana.");
        else
            System.out.println("Has baixat la persiana.");
        return persianaPujada;
    }

    public static boolean controlRoomba(Scanner scanner, boolean roombaEncesa) {
        System.out.println("Control de la Roomba");
        roombaEncesa = !roombaEncesa;
        if (roombaEncesa)
            System.out.println("La Roomba està encesa i netejant.");
        else
            System.out.println("La Roomba s'ha apagat.");
        return roombaEncesa;
    }

    public static boolean controlTemperatura(Scanner scanner, boolean temperaturaActiva) {
        System.out.println("Control de Temperatura");
        temperaturaActiva = !temperaturaActiva;
        if (temperaturaActiva)
            System.out.println("El control de temperatura està activat.");
        else
            System.out.println("El control de temperatura està desactivat.");
        return temperaturaActiva;
    }

    public static void mostrarEstatGeneral(boolean llum, boolean persiana, boolean roomba, boolean temperatura) {
        System.out.println("\n--- Estat general de la casa ---");
        System.out.println("Llum: " + (llum ? "Encesa" : "Apagada"));
        System.out.println("Persiana: " + (persiana ? "Pujada" : "Baixada"));
        System.out.println("Roomba: " + (roomba ? "Encesa" : "Apagada"));
        System.out.println("Temperatura: " + (temperatura ? "Activada" : "Desactivada"));
    }
}
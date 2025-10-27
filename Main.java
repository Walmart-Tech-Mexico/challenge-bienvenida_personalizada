import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del cliente: ");
        String nombreCliente = scanner.nextLine();

        System.out.print("Ingrese el tipo de cliente (nuevo, frecuente, premium): ");
        String tipoCliente = scanner.nextLine();

        String mensajeBienvenida = "";

        if (tipoCliente == "nuevo") {
            mensajeBienvenida = "¡Bienvenido " + nombreCliente + "! Gracias por unirte a nosotros.\nNuestro equipo está a tu disposición para lo que necesites.";
        } else if (tipoCliente == "frecuente") {
            mensajeBienvenida = "¡Hola de nuevo " + nombreCliente + "!\nNos encanta verte por aquí otra vez.\n¿Sabías que ya llevas 5 compras con nosotros?";
        } else if (tipoCliente == "premium") {
            mensajeBienvenida = "Estimado " + nombreCliente + ", bienvenido como cliente Premium.\nTienes acceso a:\n- Envío prioritario gratis\n- Descuentos exclusivos\n- Soporte 24/7";
        } else {
            mensajeBienvenida = "Tipo de cliente no reconocido.";
        }

        System.out.println(mensajeBienvenida);
        scanner.close();
    }
}
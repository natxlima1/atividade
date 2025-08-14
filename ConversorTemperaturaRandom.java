import java.util.Random;

public class ConversorTemperaturaRandom {
    public static void main(String[] args) {
        Random random = new Random();

        // Gera uma temperatura aleatória em Celsius entre -30.0°C e 45.0°C
        double celsius = -30 + random.nextDouble() * 75; // (-30 até +45)
        celsius = Math.round(celsius * 100.0) / 100.0; // Arredondar para 2 casas decimais

        // Conversões
        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        // Saída formatada
        System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);
    }
}

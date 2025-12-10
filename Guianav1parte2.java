/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.guianav1parte2;

/**
 *
 * @author Daten
 */
public class Guianav1parte2 {

    public static void main(String[] args) {
       String input = JOptionPane.showInputDialog("Digite a temperatura em Celsius (°C):");
       double celsius = Double.parseDouble(input);
       // Conversões
       double fahrenheit = (celsius * 9 / 5) + 32;
       double kelvin = celsius + 273.15;

       // Montagem da mensagem de saída
       StringBuilder resultado = new StringBuilder();
       resultado.append("Práticas\n\n");
       resultado.append(String.format("Temperatura em Celsius: %.2f °C\n", celsius));
       resultado.append(String.format("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit));
       resultado.append(String.format("Temperatura em Kelvin: %.2f K", kelvin));

       // Exibição do resultado
       JOptionPane.showMessageDialog(null, resultado.toString(), "Conversão de Temperatura",
     JOptionPane.INFORMATION_MESSAGE);
    }
}

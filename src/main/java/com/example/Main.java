package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Cuenta> cuentas = new ArrayList<>();

        boolean pinCorrecto = false;
        final int CONSULTAR = 1;
        final int DEPOSITAR = 2;
        final int RETIRAR = 3;
        final int SALIR = 4;


        cuentas.add(new Cuenta(1001, 1234, 100000));
        cuentas.add(new Cuenta(1002, 4321, 50000));
        cuentas.add(new Cuenta(1003, 1111, 75000));

        System.out.println("Cajero automatico");

        do {
            System.out.print("Ingrese número de cuenta: ");
            int numeroCuenta = sc.nextInt();

            System.out.print("Ingrese PIN: ");
            int pin = sc.nextInt();

            Cuenta cuentaActual = buscarCuenta(cuentas, numeroCuenta, pin);

            if (cuentaActual == null) {
                System.out.println("Cuenta o PIN incorrectos.");
            } else {

                int opcion;

                do {
                    System.out.println("===== MENÚ =====");
                    System.out.println("1. Consultar saldo");
                    System.out.println("2. Depositar dinero");
                    System.out.println("3. Retirar dinero");
                    System.out.println("4. Salir");
                    System.out.print("Seleccione una opción: ");
                    opcion = sc.nextInt();

                    switch (opcion) {
                        case CONSULTAR:
                            System.out.println("Su saldo actual es: " + cuentaActual.getSaldo());
                            break;

                        case DEPOSITAR:
                            System.out.println("-------------------------------------------");
                            System.out.print("Cuanto quieres depositar? ");
                            double deposito = sc.nextDouble();
                            cuentaActual.depositar(deposito);
                            break;

                        case RETIRAR:
                            System.out.println("-------------------------------------------");
                            System.out.print("Cuanto quieres retirar? ");
                            double retiro = sc.nextDouble();
                            cuentaActual.retirar(retiro);
                            break;
                    
                        case SALIR:
                            System.out.println("-------------------------------------------");
                            System.out.println("Saliendo...");
                            System.out.println("-------------------------------------------");
                            break;
                    
                        default:
                            System.out.println("-------------------------------------------");
                            System.out.println("Opcion invalida.");
                            break;
                    }

                } while (opcion != 4);
                boolean continuar = false;
                while (!continuar) {
                    System.out.println("-------------------------------------------");
                    System.out.println("Desea ingresar con otra cuenta?");
                    System.out.println("1. SI.");
                    System.out.println("2. NO.");
                    System.out.print("Que desea hacer? ");
                    opcion = sc.nextInt();

                    if (opcion == 2) {
                        continuar = true;
                        pinCorrecto = true;
                        System.out.println("-------------------------------------------");
                        System.out.println("Saliendo...");
                        System.out.println("-------------------------------------------");
                    } else {
                        continuar = true;
                    }
                }
            }
        } while (!pinCorrecto);
        

    }

    public static Cuenta buscarCuenta(
        ArrayList<Cuenta> cuentas,
        int numeroCuenta,
        int pin) {

        for (Cuenta c : cuentas) {
            if (c.getNumeroCuenta() == numeroCuenta && c.getPin() == pin) {
                return c;
            }
        }
        return null;
    }
}
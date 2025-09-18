package br.com.fecaf.controller;

import br.com.fecaf.model.Circulo;
import br.com.fecaf.model.Retangulo;
import br.com.fecaf.model.Triangulo;

import java.util.Scanner;

public class Menu {

    Scanner scanner = new Scanner(System.in);
    Retangulo retangulo = new Retangulo();
    Circulo circulo = new Circulo();
    Triangulo triangulo = new Triangulo();

    public void executarMenu() {
        boolean exit = false;

        while (!exit) {
            System.out.println("/******************************/");
            System.out.println("/* Menu Principal      */");
            System.out.println("/******************************/");
            System.out.println("/* 1 - Retângulo              */");
            System.out.println("/* 2 - Círculo                */");
            System.out.println("/* 3 - Triângulo              */");
            System.out.println("/* 4 - Sair                   */");
            System.out.println("/******************************/");

            System.out.print("Informe uma opçao: ");
            int userOption = scanner.nextInt();
            scanner.nextLine(); 

            switch (userOption) {
                case 1: menuRetangulo(); break;
                case 2: menuCirculo(); break;
                case 3: menuTriangulo(); break;
                case 4:
                    System.out.println("Saindo do programa...");
                    exit = true;
                    break;
                default:
                    System.out.println("opçao inválida. Por favor, tente novamente.");
            }
        }
    }

    private void menuRetangulo() {
        // (O código do menu do retângulo permanece o mesmo)
        boolean back = false;
        while (!back) {
            System.out.println("\n/*****************************/");
            System.out.println("/****** Menu Retângulo   ****/");
            System.out.println("/*****************************/");
            System.out.println("1 - Cadastrar Retângulo");
            System.out.println("2 - Calcular Area");
            System.out.println("3 - Calcular Perimetro");
            System.out.println("4 - Exibir Informaçoes");
            System.out.println("5 - Validar se é um Quadrado");
            System.out.println("6 - Voltar ao Menu Principal");
            System.out.println("/*****************************/");
            System.out.print("Informe uma opçao: ");
            int option = scanner.nextInt();
            scanner.nextLine();
            switch (option) {
                case 1: retangulo.cadastrarRetangulo(); break;
                case 2: retangulo.calcularArea(); break;
                case 3: retangulo.calcularPerimetro(); break;
                case 4: retangulo.exibirInformacoes(); break;
                case 5: retangulo.validarQuadrado(); break;
                case 6: back = true; break;
                default: System.out.println("opçao inválida.");
            }
        }
    }

    private void menuCirculo() {
        // (O código do menu do círculo permanece o mesmo)
        boolean back = false;
        while (!back) {
            System.out.println("\n/****************************/");
            System.out.println("/* Menu Círculo       */");
            System.out.println("/****************************/");
            System.out.println("1 - Cadastrar Círculo");
            System.out.println("2 - Calcular Area");
            System.out.println("3 - Calcular Perimetro");
            System.out.println("4 - Exibir Informaçoes");
            System.out.println("5 - Voltar ao Menu Principal");
            System.out.println("/****************************/");
            System.out.print("Informe uma opçao: ");
            int option = scanner.nextInt();
            scanner.nextLine();
            switch (option) {
                case 1: circulo.cadastrarCirculo(); break;
                case 2: circulo.calcularArea(); break;
                case 3: circulo.calcularPerimetro(); break;
                case 4: circulo.exibirInformacoes(); break;
                case 5: back = true; break;
                default: System.out.println("opçao inválida.");
            }
        }
    }

    private void menuTriangulo() {
        boolean back = false;
        while (!back) {
            System.out.println("\n/*****************************/");
            System.out.println("/****** Menu Triângulo   ****/");
            System.out.println("/*****************************/");
            System.out.println("1 - Cadastrar Triângulo");
            System.out.println("2 - Verificar Validade");
            System.out.println("3 - Verificar Tipo (Equilátero, Isósceles, etc.)");
            System.out.println("4 - Calcular Area");
            System.out.println("5 - Calcular Perímetro");
            System.out.println("6 - Exibir Informaçoes");
            System.out.println("7 - Voltar ao Menu Principal");
            System.out.println("/*****************************/");

            System.out.print("Informe uma opçao: ");
            int option = scanner.nextInt();
            scanner.nextLine(); 

            switch (option) {
                case 1: triangulo.cadastrarTriangulo(); break;
                case 2: triangulo.verificarValidade(); break;
                case 3: triangulo.verificarTipo(); break;
                case 4: triangulo.calcularArea(); break;
                case 5: triangulo.calcularPerimetro(); break;
                case 6: triangulo.exibirInformacoes(); break;
                case 7: back = true; break;
                default: System.out.println("opçao inválida.");
            }
        }
    }
}
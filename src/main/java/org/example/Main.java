package org.example;
public class Main {
    public static void main(String[] args) {
        //deseamos contruir un programa por consola
        //que permita gestionar un oedido
        // de una plataforma como rappi

        //un pedido tiene;
        //id
        //feha
        // lista de productos
        // dirrecion de envios
        // nombre del cliente de envio
        // nombre del restaurante

        //necesita construir un menu
        //1. crear pedido
        //2. ver pedido
        //3. eliminar pedido
        //4. salir

        //entrada del problema
        Scanner leerDato=new Scanner(System.in);
        Integer controldelsiclo=100;

        while(controldelsiclo != 4){
            System.out.println("apreciado usuario digita una opcion");
            controldelsiclo=leerDato.nextInt;

            if(controldelsiclo==1) {
                System.out.println("estoy registrando un pedido");
                else if (controldelsiclo == 2) {
                    System.out.println("estoy consultando un pedido");
                } else if (controldelsiclo == 3) {
                    System.out.println("estamos eliminando un pedido");
                } else if(controldelsiclo ==4) {
                }else{
                    System.out.println("revise");
                }

            }
        }



        }
    }
package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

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

        ArrayList<Object>pedidos=new ArrayList<>();

        while(controldelsiclo != 4){

            /*creando un arreglo en java
            ArrayList<Object>pedidos=new ArrayList<>();
            ArrayList<Integer>numeros=new ArrayList<>();
            ArrayList<String>nombres=new ArrayList<>();
            ArrayList<Double>promedios=new ArrayList<>();

            //creando un diccionario en java
            HashMap<String,Object> persona=new HashMap<>();
            HashMap<String,Object> pelicula=new HashMap<>();

            //llenando un arreglo
            numeros.add(20);
            numeros.add(100);
            //numeros.add(leerDato.nextInt());
            nombres.add("isaias");

            //llenado un diccionario o objeto
            persona.put("nombre", "isaias");
            persona.put("edad",18);
            persona.put("telefono","3043106649");
            persona.put("hinchadelDIM", false);

            //mostrando los daatos de un arreglo
            System.out.println(numeros);

            //mostrando los arreglos de un diccionario
            System.out.println(persona);*/

            System.out.println("apreciado usuario digita una opcion");
            controldelsiclo=leerDato.nextInt();

            if(controldelsiclo==1) {
                System.out.println("estoy registrando un pedido");
                HashMap<System,Object> pedido=new HashMap<>();

                //llenado el diccionario
                pedido.put("id",1);
                pedido.put("fecha",2025/08/04);

                //llenado el arraylist
                pedidos.add(pedido);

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
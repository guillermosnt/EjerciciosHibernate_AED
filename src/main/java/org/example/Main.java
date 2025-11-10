package org.example;

import org.example.clase.Anime;
import org.example.dao.AnimeDAO;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner es = new Scanner(System.in);

        AnimeDAO adao = new AnimeDAO();

        int opcion = 1;

        do {
            System.out.println("\n| M  E   N   U |");
            System.out.println("[1️⃣] | Mostrar animes según dos notas");
            System.out.println("[2️⃣] | Mostrar animes que contengan la palabra 'Romance'");
            System.out.println("[3️⃣] | Animes con menos nota de la media");
            System.out.println("[4️⃣] | Sacar información del anime más viejo y nuevo");
            System.out.println("[5️⃣] | Animes que han hecho cada estudio");
            System.out.println("[6️⃣] | Salir");
            System.out.print("Escribe aqui: ");
            opcion = es.nextInt();

            switch (opcion) {

                //Mostrar animes según dos notas introducidas...

                case 1:
                    System.out.println("⚠️ LISTADO DE ANIMES ALMACENADOS ⚠️");
                    ArrayList<Anime> listado = adao.listar();
                    for (Anime a : listado) {
                        System.out.println("Title: " + a.getTitle() + " | " + "Score: " + a.getScore());
                    }

                    System.out.println("\n[1️⃣] Introduce un numero decimal: ");
                    double primer_numero = es.nextDouble();
                    System.out.println("[2️⃣] Introduce un segundo decimal: ");
                    double segundo_numero = es.nextDouble();

                    ArrayList<Anime> listaNotas = adao.listarPorNota(primer_numero, segundo_numero);
                    listaNotas.forEach(System.out::println);
                    break;

                //Devolver animes que tenga de categoría "Romance"

                case 2:
                    ArrayList<Anime> listaAnimesRomance = adao.listarAnimeRomance();

                    for (Anime a : listaAnimesRomance) {
                        System.out.println("Anime: " + a.getTitle() + " | " + "Categoría: " + a.getGenres());
                    }
                    break;

                // Anime con menos nota que la media

                case 3:
                    ArrayList<Anime> listaAnimesMenorMedia = adao.animesMenosNotaMedia();
                    listaAnimesMenorMedia.forEach(System.out::println);
                    break;

                //Sacar información del anime más viejo y nuevo
                //PENDIENTE

                case 4:
                    ArrayList<Anime> listaAnimeViejoNuevo = adao.animeViejoyNuevo();
                    listaAnimeViejoNuevo.forEach(System.out::println);
                    break;

                //Cuantos animes han hecho cada estudio

                case 5:
                    ArrayList<Anime> listaAnimesEstudio = adao.AnimesEstudio();
                    listaAnimesEstudio.forEach(System.out::println);
                    break;

                case 6:
                    System.out.println("👌 NOS FUIMO!");
                    break;

            }
        } while (opcion != 1);
    }
}
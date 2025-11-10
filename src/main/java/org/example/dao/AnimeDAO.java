package org.example.dao;

import org.example.clase.Anime;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;

public class AnimeDAO {

    private static final SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

    public void guardar(Anime anime) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(anime);
            session.getTransaction().commit();
        }
    }

    public ArrayList<Anime> listar() {
        try (Session session = sessionFactory.openSession()) {
            return (ArrayList<Anime>) session.createQuery("FROM Anime ", Anime.class).list();
            // nselect * from anime_data where score mayor que 90
        }
    }

    public ArrayList<Anime> listarPorNota(double min, double max) {
        Session session = sessionFactory.openSession();
        return (ArrayList<Anime>) session.createQuery("FROM Anime anime WHERE anime.score BETWEEN :min AND :max", Anime.class).setParameter("min", min).setParameter("max", max).list();
    }

    public ArrayList<Anime> listarAnimeRomance() {
        Session session = sessionFactory.openSession();
        return (ArrayList<Anime>) session.createQuery("FROM Anime anime WHERE anime.genres LIKE '%Romance%'", Anime.class).list();
    }

    //¡¡¡IMPORTANTE PARA NO LIARSE!!!!
    //Como hay que usar HQL, hay que usar valores con ':', por lo tanto
    //la media hay que indicarla con :media y luego indicarle que esa media
    //es la variable media creada con el Double. Es como ayudarle a que sepa
    //qué valor tiene que coger para poder sacar el resultado de lo que estoy buscando.
    //Por eso se lo indico con el setParameter.

    public ArrayList<Anime> animesMenosNotaMedia() {
        Session session = sessionFactory.openSession();
        Double media = session.createQuery("SELECT AVG(anime.score) FROM Anime anime", Double.class).getSingleResult();
        return (ArrayList<Anime>) session.createQuery("FROM Anime anime WHERE anime.score < :media", Anime.class).setParameter("media", media).list();
    }

    public ArrayList<Anime> animeViejoyNuevo() {
        Session session = sessionFactory.openSession();
        Double anioMinimo = session.createQuery("SELECT MIN(anime.year) FROM Anime anime", Double.class).getSingleResult();
        Double anioMaximo = session.createQuery("SELECT MAX(anime.year) FROM Anime anime", Double.class).getSingleResult();
        return null;
    }

    public ArrayList<Anime> AnimesEstudio() {
        Session session = sessionFactory.openSession();
        return (ArrayList<Anime>) session.createQuery("SELECT anime.studios, COUNT(anime), MAX(anime.score) FROM Anime anime GROUP BY anime.studios", Anime.class).list();
    }
}

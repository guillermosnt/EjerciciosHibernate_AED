package org.example.clase;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "anime_data")
public class Anime {

    @Id
    @Column(name = "title", nullable = false, unique = true)
    private String title;

    @Column(name = "score", nullable = false)
    private Double score;

    @Column(name = "genres", nullable = false)
    private String genres;

    @Column(name = "episodes", nullable = false)
    private Double episodes;

    @Column(name = "synopsis", nullable = false)
    private String synopsis;

    @Column(name = "popularity", nullable = false)
    private Integer popularity;

    @Column(name = "members", nullable = false)
    private Integer members;

    @Column(name = "studios", nullable = false)
    private String studios;

    @Column(name = "year", nullable = false)
    private Double year;


    public Anime() {
    }

    public Anime(String title, double score, String genres, double episodes, String synopsis, int popularity, int members, String studios, Double year) {
        this.title = title;
        this.score = score;
        this.genres = genres;
        this.episodes = episodes;
        this.synopsis = synopsis;
        this.popularity = popularity;
        this.members = members;
        this.studios = studios;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getGenres() {
        return genres;
    }

    public void setGenres(String genres) {
        this.genres = genres;
    }

    public double getEpisodes() {
        return episodes;
    }

    public void setEpisodes(double episodes) {
        this.episodes = episodes;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public int getPopularity() {
        return popularity;
    }

    public void setPopularity(int popularity) {
        this.popularity = popularity;
    }

    public int getMembers() {
        return members;
    }

    public void setMembers(int members) {
        this.members = members;
    }

    public String getStudios() {
        return studios;
    }

    public void setStudios(String studios) {
        this.studios = studios;
    }

    public Double getYear() {
        return year;
    }

    public void setYear(Double year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "ANIME -> |" +
                "title='" + title + '\'' +
                ", score=" + score +
                ", genres='" + genres + '\'' +
                ", episodes=" + episodes +
                ", popularity=" + popularity +
                ", members=" + members +
                ", studios='" + studios + '\'' +
                ", year=" + year +
                '|';
    }
}

package Entity;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "characters") // model the database characters table
public class Character {

    // Attributes
    @Id
    private String name;

    @Version
    private Integer version;

    @CreationTimestamp
    private Date creationTime;

    @UpdateTimestamp
    private Date updateTime;

    private String anime;
    private String mood;
    private String importance;

    public Character() {

    }

    public Character(String name, String anime, String mood, String importance) {
        this.name = name;
        this.anime = anime;
        this.mood = mood;
        this.importance = importance;
    }

    // Getters and setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getAnime() {
        return anime;
    }
    public void setAnime(String anime) {
        this.anime = anime;
    }

    public String getMood() {
        return mood;
    }
    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getImportance() {
        return importance;
    }
    public void setImportance(String importance) {
        this.importance = importance;
    }
}

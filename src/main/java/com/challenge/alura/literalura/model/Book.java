package com.challenge.alura.literalura.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(
        name = "book",
        uniqueConstraints = @UniqueConstraint(columnNames = {"title", "language"})
)
public class Book {
    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    private String title;
    @Getter
    @Setter
    private String language;
    private int downloadCount;
    @Getter
    @Setter
    private String downloadUrl;

    @Getter
    @Setter
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "book_author",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private List<Author> authors;

    public Integer getDownloadCount() { return downloadCount; }
    public void setDownloadCount(Integer downloadCount) { this.downloadCount = downloadCount; }

    @Override
    public String toString() {
        StringBuilder authorsStr = new StringBuilder("[");
        if (authors != null) {
            for (Author a : authors) {
                authorsStr.append(a.toString()).append(",");
            }
            if (!authors.isEmpty()) {
                authorsStr.setLength(authorsStr.length() - 1);
            }
        }
        authorsStr.append("]");
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", language='" + language + '\'' +
                ", downloadCount=" + downloadCount +
                ", downloadUrl='" + downloadUrl + '\'' +
                ", authors=" + authorsStr +
                '}';
    }
}
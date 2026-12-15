package org.example.inventoryservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@ToString
@Entity
@Table(name = "article")
public class Article {


    /**
     * UUID = unique generated id for article (PK)
     * articleNumber = article number set by users
     * articleName = The name of the article
     * articleQuantity = How many of this article is in stock (number of items , should this be connected to an unit entity?)
     * articlePrice = The price that the company purchases the item for.
     * minQuantity = lowest number before system flags low
     * maxQuantity = highest number before system flags excess stock
     * itemCategory = which category the item belongs to (FK)
     * storageLocationId = where the item is stored on location (FK)
     * creationDate = when the item was first added to storage
     * modificationDate = when the item was modified
     */

    @Id
    @NotNull
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull
    @Positive
    @Column(name = "article_number", nullable = false, unique = true)
    private String articleNumber;

    @NotBlank
    @Size(max = 255)
    @Column(name = "article_name", nullable = false,  unique = true)
    private String articleName;

    @PositiveOrZero
    @Column(name = "article_quantity")
    private Integer articleQuantity;

    @Column(name = "article_price")
    private BigDecimal articlePrice;

    @PositiveOrZero
    @Column(name = "min_quantity")
    private Integer minQuantity;

    @PositiveOrZero
    @Column(name = "max_quantity")
    private Integer maxQuantity;

    @Size(max = 255)
    @Column(name = "item_category")
    private String itemCategory;

    @Positive
    @Column(name = "storage_location_id")
    private String storageLocationId;

    @Column(name = "creation_date",  nullable = false, updatable = false)
    private LocalDateTime creationDate;

    @Column(name = "modification_date")
    private LocalDateTime modificationDate;

    @PrePersist
    private void onCreate() {
        this.creationDate = LocalDateTime.now();
    }

    @PreUpdate
    private void onUpdate() {
        this.modificationDate = LocalDateTime.now();
    }


}

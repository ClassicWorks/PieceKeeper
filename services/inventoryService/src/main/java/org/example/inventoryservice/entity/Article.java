package org.example.inventoryservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table
public class Article {


    /**
     * UUID = unique generated id for article (PK)
     * articleNumber = article number set by users
     * articleName = The name of the article
     * articleQuantity = How many of this article is in stock (number of items , should this be connected to an unit entity?)
     * articlePrice = latest price of article
     * minQuantity = lowest number before system flags low
     * maxQuantity = highest number before system flags excess stock
     * itemCategory = which category the item belongs to (FK)
     * storageLocationId = where the item is stored on location (FK)
     * creationDate = when the item was first added to storage
     * modificationDate = when the item was modified
     */

    @Id
    @NotNull
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotNull
    @Column(nullable = false, unique = true)
    private Long articleNumber;

    @Column(nullable = false,  unique = true)
    private String articleName;

    private Long articleQuantity;

    private BigDecimal articlePrice;

    private Long minQuantity;

    private Long maxQuantity;

    private String itemCategory;

    private Long storageLocationId;

    private LocalDateTime creationDate;
    private LocalDateTime modificationDate;



}

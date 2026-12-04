package com.sandwich.helper.models.categories;

public enum Categories {
    //                        "Продукты",
    //                        "Лекарства",
    //                        "Технология",
    //                        "Помощь",
    //                        "Сопровождение",
    //                        "Другое"

    PRODUCTS("Продукты", 1),
    MEDICINES("Лекарства", 2),
    TECHNOLOGIES("Технологии", 3),
    HELP("Помощь", 4),
    SUPPORT("Сопровождение", 5),
    OTHER("Другое", 6);
    private String name;
    private int id;

    Categories(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}

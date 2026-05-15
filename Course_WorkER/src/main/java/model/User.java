package model;


public class User extends Person {
    private int id;

    // Конструктор
    public User(int id, String name) {
        super(name); // вызываем конструктор родителя
        this.id = id;
    }

    // Пустой конструктор
    public User() {
    }

    // Getter и Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Переопределение метода
    @Override
    public String toString() {
        return "User { id=" + id + ", name='" + name + "' }";
    }
}

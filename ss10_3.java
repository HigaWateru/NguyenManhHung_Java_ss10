abstract class Animal {
    protected String name;
    public Animal(String name) {
        this.name = name;
    }
    public void showName() {
        System.out.println("Tên loài: " + name);
    }
}
interface Swimable {
    void swim();
}
interface Flyable {
    void fly();
}
class Duck extends Animal implements Swimable, Flyable {
    public Duck(String name) {
        super(name);
    }

    @Override
    public void swim() {
        System.out.println(name + " đang bơi trên mặt nước");
    }
    @Override
    public void fly() {
        System.out.println(name + " đang bay trên dời");
    }
}
class Fish extends Animal implements Swimable {
    public Fish(String name){
        super(name);
    }
    @Override
    public void swim() {
        System.out.println(name + " đang bơi dưới nước");
    }
}
public class ss10_3 {
    public static void main(String[] args) {
        Duck duck = new Duck("Vịt dời");
        Fish fish = new Fish("Cá chuồn chuồn");
        duck.showName();
        duck.swim();
    }
}
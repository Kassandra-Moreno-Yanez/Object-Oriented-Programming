package exam2;

public class Foo<T, S> {
    // Generic class with two type parameters T and S
    T obj1;
    S obj2;

    public Foo(T obj1, S obj2) {
        this.obj1 = obj1;
        this.obj2 = obj2;
    }

    // Getters and setters
    public T getObj1() {
        return obj1;
    }
    public void setObj1(T obj1) {
        this.obj1 = obj1;
    }
    public S getObj2() {
        return obj2;
    }
    public void setObj2(S obj2) {
        this.obj2 = obj2;
    }

    // Override toString method
    public String toString() {
        return obj1 + ", " + obj2;
    }


}

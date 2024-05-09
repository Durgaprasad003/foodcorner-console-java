class base {
    int x;
    base() {
        // Default value for x
        x = 0;
    }
    base(int x_) {
        x = x_;
    }
}
class derive extends base {
    int y;
    derive(int x_, int _y) {
        // Call the base class constructor with the parameter
        super(x_);
        y = _y;
    }
    public void display() {
        System.out.println(x + "" + y);
    }
}

public class constr1 {
    public static void main(String[] args) {
        derive obj=new derive(5,5);
        obj.display();
    }
}


//multiple inheritance is not possible due to if parent1 and parent2 class have same method than child class confuse to call which methodll
class Rectangle {
    private double lenght, width;

    Rectangle(double l, double w){
        lenght = l; 
        width = w;
    };
    Rectangle(){};

    double area(){
        return lenght * width;
    }
}

class Box extends Rectangle{
    private double height;

    Box(double l, double w, double h){
        super(l, w);
        height = h;
    }

    double volume(){
        return area() * height;
    } 
} 

class boxDemo{
    public static void main(){
        Box box1 = new Box(2, 2, 2);
        Box box2 = new Box(2, 2, 5);
        double vol1 = box1.volume();
        double vol2 = box2.volume();
        System.out.println("Volume1: " + vol1);
        System.out.println("Volume2: " + vol2);
    } 
}
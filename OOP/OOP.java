package OOP;

public class OOP { // tạo class
    int x = 5;
    int y = 6;
    int z = 7;
    int a = 8;
    int b = 9;
    public void fullThrottle() {
        System.out.println("Xe đang chạy hết tốc!");
    }
    // Create a fullThrottle() method
    public void speed(int maxSpeed) {
        System.out.println("Max speed is: " + maxSpeed);
    }
    // Create a speed() method
    public static void main(String[] args) {
        OOP myObj = new OOP();
        OOP myObj1 = new OOP();
        OOP myObj2 = new OOP();
        OOP myObj3 = new OOP();
        OOP myObj4 = new OOP();
        OOP myObj5 = new OOP();
        OOP myObj6 = new OOP();
        myObj6.x = 25; // will generate an error: cannot assign a value to a final variable
        System.out.println(myObj.x);// x là biến ta tạo ở class
        System.out.println(myObj1.x);// x là biến ta tạo ở class
        System.out.println(myObj2.x);// x là biến ta tạo ở class
        System.out.println(myObj3.x);// x là biến ta tạo ở class
        System.out.println(myObj4.x);// x là biến ta tạo ở class
        System.out.println(myObj5.x);// x là biến ta tạo ở class
        System.out.println(myObj.y);// y là biến ta tạo ở class
        System.out.println(myObj.z);// z là biến ta tạo ở class
        System.out.println(myObj.a);// a là biến ta tạo ở class
        System.out.println(myObj6.x);
        System.out.println(myObj.b);// b là biến ta tạo ở class
        OOP car = new OOP();// tạo obj car
        car.fullThrottle();// gọi fullThrottle() method
        car.speed(600);// gọi speed() method
    }
}

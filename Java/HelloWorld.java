package Java;
import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World with java 1");
        System.out.println("I'm Learn Java now");
        System.out.println("Java's so goo d but I like Javascript ");
        System.out.println("Java's so difficul");
        System.out.println("HTML and Css which web delopver");
        System.out.println(2 * 3 + 6 - 10 / 2); // điều này ta thấy được là với số ta không cần ngoặc còn chữ thì cần ""
        int age = 19;
        String name = "Lâm Gia Huy";
        System.out.println("Tui tên là : " + name + "  Hiện tại tui :" + age); // ta thấy được dấu cộng để nối các chuỗi
                                                                               // lại với nhau
        // Cứ mỗi lần ta thêm " " (text cứng) hay string hay vân vân thì ta thêm + giữa
        // các chuỗi
        String firstname = "Lâm";
        String middlename = "Gia";
        String lastname = "Huy";
        int x = 1;
        int y = 2;
        System.out.println(x + y);
        System.out.println(firstname + " " + middlename + " " + lastname);// "" chứa test cứng
        // Student
        String ten = "Lâm Gia Huy";
        int MSSV = 2410720;
        int tuoi = 19;
        float studenfee = 15.5f;
        String studentgrade = "Computer Science";
        System.out.println("Tên học sinh : " + ten);
        System.out.println("Mã số sinh viên : " + MSSV);
        System.out.println("Tuổi của khứa này : " + tuoi);
        System.out.println("học phí : " + studenfee);
        System.out.println("Ngành học : " + studentgrade);
        // chu vi HCN
        int dai = 15;
        int rong = 18;
        int cvhcn = (dai + rong) * 2;
        int dientich = dai * rong;
        System.out.println("Chu vi hình chữ nhật là: " + cvhcn);
        System.out.println("Diện tích hình chữ nhật là : " + dientich);
        // kiểu dữ liệu
        int myint = 15; // kiểu số nguyên
        float myfloat = 15.5f;// kiểu số thực
        /*
         * float Ee = 154e467f;// e với float và E với double là dấu , động với lỹ thừa
         * của 10
         */
        double mydouble = 15.5d;// kiểu số thực
        boolean myBool = true;// giá trị đúng hoặc sai
        char mychar = 'c';// kiểu ký tự
        String mtstring = "String";// kiểu chuỗi
        // Boolean
        Boolean JerryIT = true;
        Boolean Levi = false;
        System.out.println(JerryIT);// outputs is true
        System.out.println(Levi);// outputs is false
        // Char and string
        char mychar1 = 'C';
        String mystring = "LGH";// Kiểu dữ liệu này Stringđược sử dụng để lưu trữ một chuỗi ký tự (văn bản). Giá
                                // trị chuỗi phải được đặt trong dấu ngoặc kép:
        // restaurant
        String food = "Ramen";
        int SoLuong = 2;
        float cost = 15.5f;
        float Sum = cost * SoLuong;
        char Valuemoney = '$';
        System.out.println("Nay tui đi nhà hàng ăn ramen, Tui ăn " + SoLuong + " Tô,và chi phí tui phải trả là: " + Sum+ Valuemoney);
        // Ép kiểu java
        /*Ép kiểu đúc mở rộng */
        int nguyen = 9;
        double thuc = nguyen;
        System.out.println(nguyen); // truyền một lại có giá trị nhỏ sang loại có giá trị lớn hơn
        System.out.println(thuc);
        /*Ép kiểu đúc thu hẹp */
        double THUC = 9.49d;
        int NGUYEN = (int)THUC;
        System.out.println(THUC);
        System.out.println(NGUYEN);
        // Ví dụ về Game;
        int maxScore = 500;
        int playerSCore = 379;
        float percentage = (float)maxScore/playerSCore*100.0f;// Java tính theo từ trái sang mà / * có cùng độ ưu tiên
        System.out.println("Player's percentage is : "+percentage);
        // toán tử 
        int sum1 = 100 + 50;
        int sum2 = sum1 +250;
        int sum3 = sum2 + 350;
        int sum4 = sum3 + 450;
        System.out.println(sum1+" "+sum2+" "+sum3+" "+sum4);
        // String
        String helu = "Hello";
        String text = "0au0sgduddgfuwgfsdbfvsadbwodhbgevuergfsdfyusgfsbdfysgdfns";
        System.out.println("Độ dài chuỗi là : "+text.length());// length để tính độ dài chuỗi
        System.out.println("Text Hoa: "+text.toUpperCase());// viết hoa
        System.out.println("Text thường: "+text.toLowerCase());// viết thường
        System.out.println("Vị trí đầu tiên chữ f đứng là: "+text.indexOf("f"));
        System.out.println("Vị trí cuối cùng số 0 đứng là: "+text.lastIndexOf("0"));
        // Nối chuỗi " + " và CONCAT()
        String mon = "Kaiju no 8";
        String peo = "Hibino Kafka";
        System.out.println(peo + " fight with " + mon);
        System.out.println(peo+" fight with ".concat(mon)); //.concat(string) giống như + 
        String hm = "Human beings have two genders: \"male\" and \"female\"";// \"text\" = "text"
        String nam = "male";
        String nu = "female";
        System.out.println(hm);
        System.out.println("Human beings have two genders: "+nam+" and ".concat(nu));
        String helo = "Hello!\nXin chào thế giới mới!";
        String helo1 = "hi\rWorld";
        String helo2 = "Hello!\txin chào";
        String helo3 = "Hello!\bxin chào";
        String helo4 = "Hello!\fxin chào";
        System.out.println(helo); // /n xuống dòng
        System.out.println(helo1);// /r thay hi thành World
        System.out.println(helo2);// tab
        System.out.println(helo3);// backspace
        System.out.println(helo4);// sang trang giống giống n
        int agez = 25;
        int voteage = 18;
        System.out.println(agez >= voteage);//return true là đúng nha   
        if(age >= voteage)
         {
             System.out.println("Old enough to vote");
         }
        else
            {
                 System.out.println("Old not enough to vote");
             } 
    
    // Boolean if else
    boolean lighton = false;
    if(lighton)
    {
        System.out.println("This Light is on");
    }
    System.out.println("This line's always run");
    boolean den = true;
    if (den) {
        System.out.println("This light is on");
    } else {
        System.out.println("This light is off");
    }
    //if else
    int status = 2;//tình trạng máy tính 1 = hư ; 2 = binh thường ;3 = banh mẹ máy rồi
    if (status == 1) {
        System.out.println("Đem đi sửa gấp");
    } else if(status == 2){
        System.out.println("Chơi LOL thoi,máy mạnh quá");
    }
    else{
        System.out.println("Đậu mé banh rồi sửa mẹ dị nữa");
    }
    int time = 20;
    String kq = (time < 18)? "Good Morning":"Good Evening";
    System.out.println(kq); 
     int day = 6;
  switch(day){
    case 1:
    System.out.println("Monday");
    break;
  case 2:
    System.out.println("Tuesday");
    break;
  case 3:
    System.out.println("Wednesday");
    break;
  case 4:
    System.out.println("Thursday");
    break;
  case 5:
    System.out.println("Friday");
    break;
  case 6:
    System.out.println("Saturday");
    break;
  case 7:
    System.out.println("Sunday");
    break;  
    }
     int i = 0;// start i = 0 ; i < 5
  while(i < 5)
  {
    System.out.println(i);
    i++;
  }
  System.out.println("Ăn đi nè con tró");
    int count = 5;
  while(count > 0)
  {
    System.out.println(count);
    count--;
  }
      System.out.println("mày đã hết thời gian biện hộ vui lòng cút!");
    }
}

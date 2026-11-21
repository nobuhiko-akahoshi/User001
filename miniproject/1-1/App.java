package miniproject.task1_1;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("温度変換方法を選択してください。");
        int choice = scanner.nextInt();

        if (choice == 1) {
            // 摂氏→華氏変換 
            System.out.println("摂氏(℃)を入力してください。");
            double celsius = scanner.nextDouble();
            double fahrenheit  = (celsius*9/5)+32;
            System.out.println(fahrenheit + "°F");
        } else if (choice == 2) {
            // 華氏→摂氏変換
            System.out.println("華氏(°F)を入力してください。")
            double fahrenheit = scanner.netxDouble();
            double celsius = (fahrenheit-32)*5/9;
            System.out.println(celsius + "℃");
        }
        scaner.close();
    }
}

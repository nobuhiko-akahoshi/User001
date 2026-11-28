package miniproject.task1_1;
import java.util.Scanner;

/**
 * 摂氏(℃)と華氏(°F)の相互温度変換を行うアプリケーションクラス
 */
public class App {
    /**
     * 標準入力から変換モードと温度を受け取り、変換結果を出力
     * 
     * @param args コマンドライン引数
     */
    public static void main(String[] args) {
        // 標準入力(キーボードなど)から値を読み込むScannerを作成
        Scanner scanner = new Scanner(System.in);
        // ユーザーに変換モード(1:摂氏→華氏,2:華氏→摂氏)の選択を促す
        System.out.println("温度変換方法を選択してください。");
        int choice = scanner.nextInt();

        if (choice == 1) {
            // 摂氏→華氏の変換処理 
            System.out.println("摂氏(℃)を入力してください。");
            // 入力された摂氏温度を取得
            double celsius = scanner.nextDouble();
            // 華氏へ変換
            double fahrenheit  = (celsius * 9 / 5 ) + 32;
            System.out.println(fahrenheit + "°F");
        } else if (choice == 2) {
            // 華氏→摂氏の変換処理
            System.out.println("華氏(°F)を入力してください。");
            // 入力された華氏温度を取得
            double fahrenheit = scanner.nextDouble();
            // 摂氏へ変換
            double celsius = (fahrenheit - 32 ) * 5 / 9;
            System.out.println(celsius + "℃");
        } // choiceが1でも2でもない場合は、何もせず終了
        // 使用が終わったScannerを閉じてリソースを解放
        scanner.close();
    }   
}
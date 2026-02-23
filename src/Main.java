import java.util.Scanner;
import util.*;
import service.*;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        int key = KeyGeneratorUtil.generateKey(password);

        SecureEncryptor encryptor = new SecureEncryptor(key);

        System.out.print("Enter message: ");
        String message = sc.nextLine();

        String encrypted = encryptor.encrypt(message);
        System.out.println("Encrypted: " + encrypted);

        System.out.print("Enter password to decrypt: ");
        String password2 = sc.nextLine();

        int key2 = KeyGeneratorUtil.generateKey(password2);

        SecureEncryptor decryptor = new SecureEncryptor(key2);

        String decrypted = decryptor.decrypt(encrypted);
        System.out.println("Decrypted: " + decrypted);

        sc.close();
    }
}
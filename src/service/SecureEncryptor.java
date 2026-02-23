package service;
public class SecureEncryptor {

    private final int key;

    public SecureEncryptor(int key) {
        this.key = key;
    }

    public String encrypt(String text) {

        StringBuilder result = new StringBuilder();

        for (char ch : text.toCharArray()) {

            if (Character.isUpperCase(ch)) {
                char encrypted = (char) ((ch - 'A' + key) % 26 + 'A');
                result.append(encrypted);

            } else if (Character.isLowerCase(ch)) {
                char encrypted = (char) ((ch - 'a' + key) % 26 + 'a');
                result.append(encrypted);

            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    public String decrypt(String text) {

        StringBuilder result = new StringBuilder();

        for (char ch : text.toCharArray()) {

            if (Character.isUpperCase(ch)) {
                char decrypted = (char) ((ch - 'A' - key + 26) % 26 + 'A');
                result.append(decrypted);

            } else if (Character.isLowerCase(ch)) {
                char decrypted = (char) ((ch - 'a' - key + 26) % 26 + 'a');
                result.append(decrypted);

            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
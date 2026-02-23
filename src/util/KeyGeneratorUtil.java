package util;
public class KeyGeneratorUtil {
    public static int generateKey(String password) throws Exception {
    String hash = HashUtil.sha256(password);
    int key=0;
    for(char ch: hash.toCharArray()){
        key+=ch;
    }
    return key%26;
    }
    }
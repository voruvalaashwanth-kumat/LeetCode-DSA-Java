import java.util.*;

class Encrypter {

    HashMap<Character, String> encryptionMap;
    HashMap<String, Integer> encryptedDictionary;

    public Encrypter(char[] keys, String[] values, String[] dictionary) {

        encryptionMap = new HashMap<>();
        encryptedDictionary = new HashMap<>();

        // Store character to encrypted value mapping
        for (int i = 0; i < keys.length; i++) {
            encryptionMap.put(keys[i], values[i]);
        }

        // Encrypt every dictionary word and count it
        for (String word : dictionary) {

            String encrypted = encrypt(word);

            if (!encrypted.equals("")) {
                encryptedDictionary.put(
                    encrypted,
                    encryptedDictionary.getOrDefault(encrypted, 0) + 1
                );
            }
        }
    }

    public String encrypt(String word1) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < word1.length(); i++) {

            char ch = word1.charAt(i);

            if (!encryptionMap.containsKey(ch)) {
                return "";
            }

            result.append(encryptionMap.get(ch));
        }

        return result.toString();
    }

    public int decrypt(String word2) {

        return encryptedDictionary.getOrDefault(word2, 0);
    }
}
/**
 * Your Encrypter object will be instantiated and called as such:
 * Encrypter obj = new Encrypter(keys, values, dictionary);
 * String param_1 = obj.encrypt(word1);
 * int param_2 = obj.decrypt(word2);
 */

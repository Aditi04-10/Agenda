package Dec19;

public class TwoStringArraysEquivalent {
    public static boolean arrayStringsAreEqual(String[] word1, String[] word2){
    StringBuilder s1 = new StringBuilder();
    StringBuilder s2 = new StringBuilder();

    // Concatenate word1
        for (int i = 0; i < word1.length; i++) {
        s1.append(word1[i]);
    }

    // Concatenate word2
        for (int i = 0; i < word2.length; i++) {
        s2.append(word2[i]);
    }

    // Compare both strings
        return s1.toString().equals(s2.toString());
}

static void main() {

    String[] word1 = {"ab", "c"};
    String[] word2 = {"a", "bc"};

    boolean result = arrayStringsAreEqual(word1, word2);

    System.out.println(result);
}
}

import java.util.*;

public class PlagiarismDetector {

    public static Set<String> generateNgrams(String text, int n) {

        String[] words = text.split(" ");
        Set<String> ngrams = new HashSet<>();

        for (int i = 0; i <= words.length - n; i++) {
            String gram = "";
            for (int j = 0; j < n; j++) {
                gram += words[i + j] + " ";
            }
            ngrams.add(gram.trim());
        }

        return ngrams;
    }

    public static double similarity(String doc1, String doc2) {

        Set<String> set1 = generateNgrams(doc1, 3);
        Set<String> set2 = generateNgrams(doc2, 3);

        set1.retainAll(set2);

        return set1.size();
    }

    public static void main(String[] args) {

        String doc1 = "this is a simple plagiarism detection system";
        String doc2 = "this is a plagiarism detection example";

        System.out.println("Similarity: " + similarity(doc1, doc2));
    }
}
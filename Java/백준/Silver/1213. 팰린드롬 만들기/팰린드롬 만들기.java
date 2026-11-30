import java.io.*;
import java.util.*;

public class Main {
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    char[] words = br.readLine().toCharArray();
    int[] count = new int[26];
    br.close();

    for (int i = 0; i < words.length; i++) {
      count[words[i] - 'A']++;
    }

    StringBuilder sb = new StringBuilder();
    char middle = 0;
    int window = 0;
    int oddCount = 0;

    for (int j = 0; j < count.length; j++) {
      if (count[j] % 2 == 1) {
        oddCount++;
      }
    }

    if (oddCount > 1) {
      System.out.println("I'm Sorry Hansoo");
      return;
    }

    while (window < 26) {
      if (count[window] % 2 == 1) {
        middle = (char) (window + 'A');
      }
      for (int j = 0; j < count[window] / 2; j++) {
        sb.append((char) (window + 'A'));
      }
      window++;
    }

    String front = sb.toString();
    String back = sb.reverse().toString();
    String result = oddCount == 1 ? front + middle + back : front + back;

    System.out.println(result);
  }
}
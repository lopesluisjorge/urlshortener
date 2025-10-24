package lopesluisjorge.urlshortener.service;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class ShortenedString {

  private static final Random RANDOM = new Random();
  private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
  private static final int BASE = ALPHABET.length();

  public String getnerate(String url) {
    final var generated = String.valueOf(RANDOM.nextInt(10_000));
    var hash = url.concat(generated).hashCode();
    final var shortString = new StringBuilder();

    for (int i = 0; i < 8; i++) {
      int index = Math.abs(hash % BASE);
      shortString.append(ALPHABET.charAt(index));
      hash /= BASE;
    }

    return shortString.toString();
  }

}

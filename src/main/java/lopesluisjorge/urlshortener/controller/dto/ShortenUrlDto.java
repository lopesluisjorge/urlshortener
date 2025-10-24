package lopesluisjorge.urlshortener.controller.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record ShortenUrlDto(
  @NotBlank @URL String url,
  String shorten
) {
}

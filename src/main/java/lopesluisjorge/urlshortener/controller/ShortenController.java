package lopesluisjorge.urlshortener.controller;

import jakarta.validation.Valid;
import lopesluisjorge.urlshortener.controller.dto.CreatedShortenUrlDto;
import lopesluisjorge.urlshortener.controller.dto.ShortenUrlDto;
import lopesluisjorge.urlshortener.domain.ShortenUrl;
import lopesluisjorge.urlshortener.service.ShortenerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("shorten")
public class ShortenController {

  private final ShortenerService shortenerService;

  public ShortenController(ShortenerService shortenerService) {
    this.shortenerService = shortenerService;
  }

  @GetMapping("/{shortened}")
  public ResponseEntity<Object> getShortenUrl(@PathVariable String shortened) {
    final var value = shortenerService.findByShortened(shortened);

    return value
      .map(ShortenUrl::getRedirectUrl)
      .map(URI::create)
      .map(uri -> ResponseEntity.status(HttpStatus.MOVED_PERMANENTLY).location(uri).build())
      .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @PostMapping
  public CreatedShortenUrlDto shorten(@RequestBody @Valid ShortenUrlDto shortenUrl) {
    final var value = shortenerService.shorten(shortenUrl);
    return new CreatedShortenUrlDto(
      value.getRedirectUrl(),
      value.getShortened()
    );
  }

}

package lopesluisjorge.urlshortener.service;

import jakarta.validation.ValidationException;
import lopesluisjorge.urlshortener.controller.dto.ShortenUrlDto;
import lopesluisjorge.urlshortener.domain.ShortenMetadata;
import lopesluisjorge.urlshortener.domain.ShortenUrl;
import lopesluisjorge.urlshortener.repository.ShortenMetadataRepository;
import lopesluisjorge.urlshortener.repository.ShortenUrlRepository;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.Optional;

@Service
public class ShortenerService {

  private final ShortenedString shortenedString;
  private final ShortenUrlRepository shortenUrlRepository;
  private final ShortenMetadataRepository shortenMetadataRepository;

  public ShortenerService(ShortenedString shortenedString,
                          ShortenUrlRepository shortenUrlRepository,
                          ShortenMetadataRepository shortenMetadataRepository) {
    this.shortenedString = shortenedString;
    this.shortenUrlRepository = shortenUrlRepository;
    this.shortenMetadataRepository = shortenMetadataRepository;
  }

  public Optional<ShortenUrl> findByShortened(String shortened) {
    return this.shortenUrlRepository.findByShortened(shortened);
  }

  public ShortenUrl shorten(ShortenUrlDto dto) {
    final String shortenedStringValue;
    if (dto.shorten() != null) {
      final var shortened = this.findByShortened(dto.shorten());
      if (shortened.isPresent()) {
        throw new ValidationException("Invalid custom shortened URL");
      }

      shortenedStringValue = dto.shorten();
    } else {
      shortenedStringValue = shortenedString.getnerate(dto.url());
    }

    final var shortenUrl = new ShortenUrl();
    shortenUrl.setRedirectUrl(dto.url());
    shortenUrl.setShortened(shortenedStringValue);
    shortenUrl.setCreatedAt(System.currentTimeMillis());

    final var metadata = new ShortenMetadata();
    metadata.setAccessCount(0);
    metadata.setShortenUrl(shortenUrl);

    final var saved = this.shortenUrlRepository.save(shortenUrl);

    this.shortenMetadataRepository.save(metadata);

    return saved;
  }

}

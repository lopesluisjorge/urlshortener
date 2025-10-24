package lopesluisjorge.urlshortener.repository;

import lopesluisjorge.urlshortener.domain.ShortenUrl;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShortenUrlRepository extends JpaRepository<ShortenUrl, Long> {

  Optional<ShortenUrl> findByShortened(String shortened);

}

package lopesluisjorge.urlshortener.repository;

import lopesluisjorge.urlshortener.domain.ShortenMetadata;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShortenMetadataRepository extends JpaRepository<ShortenMetadata, Long> {

}

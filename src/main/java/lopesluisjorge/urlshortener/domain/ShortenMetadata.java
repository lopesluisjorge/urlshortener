package lopesluisjorge.urlshortener.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
@Entity
public class ShortenMetadata {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private  Long id;

  @OneToOne
  @JoinColumn(name = "shorten_url_id", nullable = false)
  private ShortenUrl shortenUrl;

  @Column(name = "access_count", nullable = false)
  private Integer accessCount;

  @Column(name = "expires_at", nullable = true)
  private ZonedDateTime expiresAt;

}

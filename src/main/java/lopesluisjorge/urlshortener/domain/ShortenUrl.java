package lopesluisjorge.urlshortener.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ShortenUrl {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private  Long id;

  @Column(name = "redirect_url", nullable = false, length = 250)
  private String redirectUrl;

  @Column(name = "shortened", nullable = false, length = 16)
  private String shortened;

  @Column(name = "created_at", nullable = false)
  private Long createdAt;

  @OneToOne(mappedBy = "shortenUrl", cascade = CascadeType.PERSIST)
  private ShortenMetadata shortenMetadata;

}

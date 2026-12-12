package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.Infrastructure.persistence.jpa.entities;
import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.Infrastructure.persistence.jpa.embeddables.WaterVolumeEmbeddable;
import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.valueobjects.WaterVolume;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
@NoArgsConstructor
@Getter
@Entity
@Table(name = "water_stations")
public class WaterStationPersistenceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;





    @Embedded
    private WaterVolumeEmbeddable waterVolumeEmbeddable;

    @Convert(converter = WaterVolumePersistenceEmbeddable.class)
    @Column(name = "water_volume", nullable = false)
    private WaterVolume waterVolume;
}

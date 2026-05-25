package session10_bai3.ptit_cntt1_it211_session10_bai3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Promotion;

import java.util.Optional;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    Optional<Promotion> findByCode(String code);
}
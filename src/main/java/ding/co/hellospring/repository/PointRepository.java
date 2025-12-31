package ding.co.hellospring.repository;

import ding.co.hellospring.model.Point;
import ding.co.hellospring.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PointRepository extends JpaRepository<Point, Long> {
}

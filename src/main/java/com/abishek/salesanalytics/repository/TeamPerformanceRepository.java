package com.abishek.salesanalytics.repository;
import com.abishek.salesanalytics.entity.TeamPerformance;
import com.abishek.salesanalytics.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TeamPerformanceRepository extends JpaRepository<TeamPerformance,Long>{
    java.util.List<TeamPerformance> findByUser(User user);
}

package cwt.comtech.assessment.service.cpu_monitor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cwt.comtech.assessment.service.cpu_monitor.model.CpuData;

public interface CpuDataRepository extends JpaRepository<CpuData, Long> {
	// Fetches metrics sorted chronologically for clean chart rendering
	List<CpuData> findAllByOrderByTimestampAsc();
}

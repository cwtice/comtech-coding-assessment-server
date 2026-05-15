package cwt.comtech.assessment.service.cpu_monitor.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cwt.comtech.assessment.service.cpu_monitor.model.CpuData;
import cwt.comtech.assessment.service.cpu_monitor.repository.CpuDataRepository;

@RestController
@RequestMapping("/metrics")
@CrossOrigin(origins = "http://localhost:4200") // Matches standard Angular CLI serve URL
public class CpuDataController {

	@Autowired
	private CpuDataRepository repository;

	@GetMapping("/cpu-history")
	public List<CpuData> getCpuHistory() {
		return repository.findAllByOrderByTimestampAsc();
	}
}

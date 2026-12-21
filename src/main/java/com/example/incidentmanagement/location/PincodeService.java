package com.example.incidentmanagement.location;

import com.example.incidentmanagement.exception.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

@Service
public class PincodeService {
	private final RestClient client = RestClient.builder().baseUrl("https://api.postalpincode.in").build();

	@SuppressWarnings("unchecked")
	public Map<String, String> lookup(String pin) {
		if (pin == null || !pin.matches("[0-9]{6}"))
			throw new BadRequestException("Enter a valid 6-digit Indian PIN code");
		try {
			List<Map<String, Object>> result = client.get().uri("/pincode/{pin}", pin).retrieve().body(List.class);
			if (result == null || result.isEmpty()
					|| !"Success".equalsIgnoreCase(String.valueOf(result.get(0).get("Status"))))
				throw new BadRequestException("No location found for this PIN code");
			List<Map<String, Object>> offices = (List<Map<String, Object>>) result.get(0).get("PostOffice");
			if (offices == null || offices.isEmpty())
				throw new BadRequestException("No location found for this PIN code");
			Map<String, Object> office = offices.get(0);
			Map<String, String> data = new LinkedHashMap<>();
			data.put("pinCode", pin);
			data.put("city", String.valueOf(office.get("District")));
			data.put("state", String.valueOf(office.get("State")));
			data.put("country", "India");
			return data;
		} catch (BadRequestException e) {
			throw e;
		} catch (Exception e) {
			throw new BadRequestException("PIN code lookup service is unavailable; enter city and country manually");
		}
	}
}

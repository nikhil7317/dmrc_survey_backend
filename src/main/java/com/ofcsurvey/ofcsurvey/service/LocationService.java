package com.ofcsurvey.ofcsurvey.service;

import com.ofcsurvey.ofcsurvey.model.LocationModel;
import com.ofcsurvey.ofcsurvey.repository.LocationRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;

@Service
public class LocationService {

	@Autowired
	private LocationRepository locationRepository;

	public void saveLocation(String accuracy, String latitude, String longitude, String locality, String city,
			String state, String country, String pincode, String district, boolean isOffline, String direction,
			String deviceType, String deviceNo, String poleNo, String poleDistance, String oheHeight,
			MultipartFile imgFile) throws IOException {

		LocationModel location = new LocationModel();
		location.setAccuracy(accuracy);
		location.setLatitude(latitude);
		location.setLongitude(longitude);
		location.setLocality(locality);
		location.setCity(city);
		location.setState(state);
		location.setCountry(country);
		location.setPincode(pincode);
		location.setDistrict(district);
		location.setOffline(isOffline);
		location.setDirection(direction);
		location.setDeviceType(deviceType);
		location.setDeviceNo(deviceNo);
		location.setPoleNo(poleNo);
		location.setPoleDistance(poleDistance);
		location.setOheHeight(oheHeight);


		if (imgFile != null && !imgFile.isEmpty()) {

			String uniqueId = UUID.randomUUID().toString().replace("-", "").substring(0, 10);
			File directory = new File("assets", uniqueId);
			if (!directory.exists()) {
				directory.mkdirs();
			}


			DecimalFormat df = new DecimalFormat("#.###");
			String latitudeFormatted = df.format(Double.parseDouble(latitude));
			String longitudeFormatted = df.format(Double.parseDouble(longitude));

			String extension = "jpg"; // default
			String originalName = imgFile.getOriginalFilename();
			if (originalName != null && originalName.contains(".")) {
				extension = originalName.substring(originalName.lastIndexOf(".") + 1);
			}

			String safePoleNo = poleNo.replaceAll("[\\\\/:*?\"<>|]", "_");
			String fileName = longitudeFormatted + "_" + latitudeFormatted + "_" + safePoleNo + "_img." + extension;
			Path filePath = Paths.get(directory.getPath(), fileName);


			Files.copy(imgFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);


			location.setImgFile(filePath.toString().replace("\\", "/"));
		}


		locationRepository.save(location);
	}

	public LocationModel getLocationById(Long id) {
		return locationRepository.findById(id).orElse(null);
	}

	public Page<LocationModel> getLocationsData(LocalDate fromDate, LocalDate toDate, String searchQuery, int page,
			int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

		Specification<LocationModel> spec = (root, query, cb) -> {
			List<Predicate> predicates = new ArrayList<>();

			if (fromDate != null && toDate != null) {
				predicates.add(cb.between(root.get("createdAt"), fromDate.atStartOfDay(), toDate.atTime(23, 59, 59)));
			}

			if (searchQuery != null && !searchQuery.isEmpty()) {
				String queryLower = searchQuery.toLowerCase();

				Predicate cityPredicate = cb.like(cb.lower(root.get("city")), "%" + queryLower + "%");
				Predicate statePredicate = cb.like(cb.lower(root.get("state")), "%" + queryLower + "%");
				Predicate countryPredicate = cb.like(cb.lower(root.get("country")), "%" + queryLower + "%");
				Predicate accuracyPredicate = cb.like(cb.lower(root.get("accuracy")), "%" + queryLower + "%");
				Predicate latitudePredicate = cb.like(root.get("latitude").as(String.class), "%" + searchQuery + "%");
				Predicate longitudePredicate = cb.like(root.get("longitude").as(String.class), "%" + searchQuery + "%");
				Predicate pincodePredicate = cb.like(cb.lower(root.get("pincode")), "%" + queryLower + "%");
				Predicate districtPredicate = cb.like(cb.lower(root.get("district")), "%" + queryLower + "%");
				Predicate isOfflinePredicate = cb.like(root.get("isOffline").as(String.class),
						"%" + searchQuery.toLowerCase() + "%");
				Predicate directionPredicate = cb.like(cb.lower(root.get("direction")), "%" + queryLower + "%");
				Predicate deviceTypePredicate = cb.like(cb.lower(root.get("deviceType")), "%" + queryLower + "%");
				Predicate deviceNoPredicate = cb.like(root.get("deviceNo").as(String.class), "%" + searchQuery + "%");
				Predicate poleNoPredicate = cb.like(root.get("poleNo").as(String.class), "%" + searchQuery + "%");
				Predicate poleDistancePredicate = cb.like(root.get("poleDistance").as(String.class),
						"%" + searchQuery + "%");
				Predicate oheHeightPredicate = cb.like(root.get("oheHeight").as(String.class), "%" + searchQuery + "%");

				predicates.add(cb.or(cityPredicate, statePredicate, countryPredicate, accuracyPredicate,
						latitudePredicate, longitudePredicate, pincodePredicate, districtPredicate, isOfflinePredicate,
						directionPredicate, deviceTypePredicate, deviceNoPredicate, poleNoPredicate,
						poleDistancePredicate, oheHeightPredicate));
			}

			return cb.and(predicates.toArray(new Predicate[0]));
		};

		return locationRepository.findAll(spec, pageable);
	}

}
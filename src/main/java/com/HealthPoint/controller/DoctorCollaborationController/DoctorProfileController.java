package com.HealthPoint.controller.DoctorCollaborationController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.HealthPoint.Dto.DoctorCollaborationDao.DoctorProfileDTO;
import com.HealthPoint.service.DoctorCollaborationService.DoctorProfileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/doctor")
@RequiredArgsConstructor
public class DoctorProfileController {

    private final DoctorProfileService service;

    @PostMapping(value = "/doctorProfile", produces = "application/json")
    public ResponseEntity<?> addDoctorProfile(@Valid @RequestBody DoctorProfileDTO doctorDto, BindingResult bindingResult,
            HttpSession session) {
    	String email =null, message_error=null;
    	
    	List<String> errorList = new ArrayList<>();
        // Validation errors
        if (bindingResult.hasErrors()) {
            for (ObjectError error : bindingResult.getAllErrors()) {
                errorList.add(error.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(Map.of("errors", errorList));
        }
    	
    	email= (String)session.getAttribute("email");
    	
    	if(email ==null) {
    		errorList.add("You are not Login, Login First");
    		return ResponseEntity.badRequest().body(Map.of("errors", errorList)); 		
    	}
    	
    	message_error = service.addDoctorProfile(email, doctorDto);
    	
    	if(message_error==null) {
    		return ResponseEntity.ok(Map.of("message", "Successful to create account"));	 
    	}else {
    		errorList.add(message_error);
            return ResponseEntity.badRequest().body(Map.of("errors", errorList));
    	}
    }
}

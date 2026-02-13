package com.allmeen.spring_boot_rest.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Controller;

import java.util.List;

@Data // this annotation removes the needs of getters/setters and it is by lambok which we added to reduce the boilerplate
@NoArgsConstructor //for the default constructor
@AllArgsConstructor // to ensure constructor for all the arguments
@Controller
@Entity
public class JobPost {
    @Id
    private int postId;
    private String postProfile;
    private String postDesc;
    private int reqExperience;
    private List<String> postTechStack;
}

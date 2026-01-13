package Team12.VeterinaryWebServices.api;

import Team12.VeterinaryWebServices.error.response;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@RestController
@RequestMapping("/api/image")
public class image {

    private final String profileImagePath = "VeterinaryWebServices/src/main/resources/static/images/profile/";
    private final String itemImagePath = "VeterinaryWebServices/src/main/resources/static/images/item/";

    @GetMapping("/getProfile")
    public ResponseEntity<?> getProfileImage(@RequestParam("name") String imageName) throws Exception {
        Path path = Paths.get(profileImagePath+imageName);
        Resource resource = new UrlResource(path.toUri());
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(resource);
    }

    @PostMapping("/uploadProfile")
    public ResponseEntity<?> uploadProfileImage(@RequestPart("file") MultipartFile multipartFile) throws Exception{
        Path filepath = Paths.get(profileImagePath,multipartFile.getOriginalFilename());
        Files.copy(multipartFile.getInputStream(), filepath, StandardCopyOption.REPLACE_EXISTING);
        response r = new response("File uploaded!", HttpStatus.OK);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping("/getItem")
    public ResponseEntity<?> getItemImage(@RequestParam("name") String imageName) throws Exception {
        Path path = Paths.get(itemImagePath+imageName);
        Resource resource = new UrlResource(path.toUri());
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(resource);
    }

    @PostMapping("/uploadItem")
    public ResponseEntity<?> uploadItemImage(@RequestPart("file") MultipartFile multipartFile) throws Exception{
        Path filepath = Paths.get(itemImagePath,multipartFile.getOriginalFilename());
        Files.copy(multipartFile.getInputStream(), filepath, StandardCopyOption.REPLACE_EXISTING);
        response r = new response("File uploaded!", HttpStatus.OK);
        return new ResponseEntity<>(r,r.getStatus());
    }
}

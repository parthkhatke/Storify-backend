package storify.cloud.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import storify.cloud.Service.Decryption;
import storify.cloud.Service.Encryption;

@RestController
public class EncryptController {

    @Autowired
    private Encryption encservice;
    @Autowired
    private Decryption decryservice;

    @GetMapping("/encrypt")
    public void encrypt()
    {

    }
}

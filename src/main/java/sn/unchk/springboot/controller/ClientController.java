package sn.unchk.springboot.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import sn.unchk.springboot.DTO.CreateClientDTO;
import sn.unchk.springboot.entity.Client;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.unchk.springboot.services.ClientService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/clients")
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    //POST /api/v1/clients
    public Client createClient(@RequestBody @Valid CreateClientDTO clientDTO)
    {
        return clientService.addClient(clientDTO);
    }

}

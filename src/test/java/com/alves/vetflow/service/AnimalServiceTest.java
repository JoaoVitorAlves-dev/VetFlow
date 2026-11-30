package com.alves.vetflow.service;

import com.alves.vetflow.domain.Animal;
import com.alves.vetflow.domain.Usuario;
import com.alves.vetflow.dto.request.AnimalRequest;
import com.alves.vetflow.dto.response.AnimalResponse;
import com.alves.vetflow.mapper.AnimalMapper;
import com.alves.vetflow.repositories.AnimalRepository;
import com.alves.vetflow.repositories.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AnimalServiceTest {

    @Mock
    private AnimalRepository repository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private Authentication auth;

    @InjectMocks
    private AnimalService service;

    @Test
    void criar() {
        String username = "joao.alves";
        Animal animal = new Animal();
        AnimalRequest request = new AnimalRequest(1L, "cavalo", "labradouro", "quarto de milha", LocalDateTime.now(), 100L);
        Animal entity = new Animal();
        Usuario tutor = new Usuario();

        when(auth.getName()).thenReturn(username);
        when(usuarioRepository.findByUsername(auth.getName())).thenReturn(Optional.of(tutor));
        when(repository.save(entity)).thenReturn(animal);

        AnimalResponse resposta = new AnimalResponse(
                1L, username, "cavalo", "labradouro",
                "quarto de milha", LocalDateTime.now(), 100L
        );

        try (MockedStatic<AnimalMapper> mapperMock = mockStatic(AnimalMapper.class)) {
            mapperMock.when(() -> AnimalMapper.toEntity(request, tutor)).thenReturn(entity);

            when(repository.save(entity)).thenReturn(animal);

            mapperMock.when(() -> AnimalMapper.toDTO(animal)).thenReturn(resposta);

            AnimalResponse resultado = service.criar(request, auth);

            assertEquals(resposta, resultado);

            verify(usuarioRepository).findByUsername(username);
            verify(repository).save(entity);

            mapperMock.verify(() -> AnimalMapper.toEntity(request, tutor));
            mapperMock.verify(() -> AnimalMapper.toDTO(animal));
        }

    }

}

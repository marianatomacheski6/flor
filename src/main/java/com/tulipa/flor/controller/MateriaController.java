package com.tulipa.flor.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.tulipa.flor.dto.MateriaDto;
import com.tulipa.flor.modelo.Materia;
import com.tulipa.flor.modelo.Professor;
import com.tulipa.flor.repository.MateriaRepository;

@RestController
@RequestMapping(value = "/materia")
public class MateriaController {
    

   @Autowired 
    private MateriaRepository materiaRepository;


    @GetMapping( value = "/consultapornome/{nome}" )
    public ResponseEntity <Materia> buscarpornome(@PathVariable String nome ) {
        Materia materiaBanco=  materiaRepository.findByNome(nome);
        return ResponseEntity.ok(materiaBanco);
    }

    @DeleteMapping(value =  "/{id}") //Método de delete do Bd => excluir
    public ResponseEntity<Void> delete( @PathVariable Long id){
        materiaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<Professor> atualizarMateria(@PathVariable Long id, @RequestBody Professor MateriaAtualizada) {
        Materia materia = materiaRepository.findById(id).get(); 

        materia.setNome(MateriaAtualizada.getNome());
    
        materiaRepository.save(materia);

        return ResponseEntity.ok(Materia);
    }

    @PostMapping(value = "/insert")
    public ResponseEntity<?> insert(@RequestBody MateriaDto materiaDto) {

        Materia materia = materiaDto.novaMateria();
        
        materiaRepository.save(materia);

        System.out.println(materia.toString());

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                            .path("/id")
                                            .buildAndExpand(materia.getId())
                                            .toUri();

        return ResponseEntity.created(uri).body(materia);
    }
}

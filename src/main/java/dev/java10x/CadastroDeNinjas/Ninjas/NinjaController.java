package dev.java10x.CadastroDeNinjas.Ninjas;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import dev.java10x.CadastroDeNinjas.Ninjas.NinjaService;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/ninjas")
public class NinjaController {

    private private NinjaService ninjaService;
    public NinjaController(NinjaService ninjaService){
        this.ninjaService = ninjaService;
    }

    @GetMapping("/boasvindas")
    public String boasVindas() {
        return "Essa e minha primeira pagina";
    }

    @GetMapping("/listar")
        public ResponseEntity<List<NinjaDTO>> listarNinjas(){
        List<NinjaDTO> ninjas = ninjaService.listarNinjas();
        return ResponseEntity.ok(ninjas);
        }

    //Mostrar ninja por id (READ)
    @GetMapping("/listarId/{id}")
    public ResponseEntity<NinjaDTO> ListarNinjaId(@PathVariable Long id) {

        NinjaDTO ninja = ninjaService.listarNinjaId(id);

        if(ninja == null){
            return ResponseEntity.notFound().build();
        }else{
            return ResponseEntity.ok(ninja);
        }
    }

    //Alterar dados dos ninjas (UPDATE)
    @PutMapping("/alterar/{id}")
    public ResponseEntity<?> alterarNinjaPorId(@PathVariable Long id, @RequestBody NinjaDTO ninjaAtualizado){
        NinjaDTO ninjaAlterado = ninjaService.atualizarNinja(id, ninjaAtualizado);
        if(ninjaAlterado != null){
            return ResponseEntity.ok(ninjaAlterado);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Ninja com o id: " + id + " nao encontrado!");
        }
    }

    //Deletar Ninjas (DELETE)
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletarNinjaPorId(@PathVariable Long id) {
        if ( ninjaService.listarNinjaId(id) != null ){
            ninjaService.deletarNinjaId(id);
            return ResponseEntity.ok("ninja com o id : " + id + " removido com sucesso!");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ninja: " + id + " nao encontrado!");
        }
    }
}

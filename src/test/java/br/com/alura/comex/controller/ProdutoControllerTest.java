package br.com.alura.comex.controller;

import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.model.Produto;
import br.com.alura.comex.model.dto.CadastroProdutoRequest;
import br.com.alura.comex.model.dto.ListaCategoriaDTO;
import br.com.alura.comex.model.dto.ListaProdutoDTO;
import br.com.alura.comex.service.ProdutoService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureJsonTesters
class ProdutoControllerTest {

    //Faz a simulação dos requests HTTP etc
    @Autowired
    private MockMvc mocker;

    @MockitoBean
    ProdutoService produtoService;

    @Autowired
    private JacksonTester<CadastroProdutoRequest> dadosProdutoRequest;

    @Autowired
    private JacksonTester<ListaProdutoDTO> dadosProdutoResponse;

    @Test
    @DisplayName("Deveria retornar erro 400 quando o body estiver vazio")
    @WithMockUser
    void criar_produto_vazio() throws Exception {

       var response = mocker.perform(post("/api/produtos")
        ).andReturn().getResponse();


       assertThat(response.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST.value());

    }


    @Test
    @DisplayName("Deveria retornar erro 201 quando o produto estiver correto")
    @WithMockUser
    void criar_produto_valido() throws Exception {

        //Exemplo do produto esperado em formato de DTO para simular a inserção via Service
        Produto dadosEsperados = new Produto(
                null,
                "Calça feminina",
                "Calça Jeans Feminina",
                BigDecimal.valueOf(100.0),
                new HashSet<>(Set.of(new Categoria(1L, "Roupas", true, null))),
                BigInteger.valueOf(100L)
        );

        //Exemplo do request enviado ao Controller via JSON baseado no que foi criado
        CadastroProdutoRequest cadatroProduto=  new CadastroProdutoRequest(
                dadosEsperados.getNome(),
                dadosEsperados.getPreco(),
                dadosEsperados.getDescricao(),
                dadosEsperados.getQtd_estoque(),
                Set.of(dadosEsperados.getCategorias().stream().iterator().next().getId())
        );

        when(produtoService.cadastrarProduto(any()))
                .thenReturn(dadosEsperados);

        var response = mocker
                .perform(post("/api/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(dadosProdutoRequest.write(
                                cadatroProduto).getJson())
        ).andReturn().getResponse();

        assertThat(response.getStatus()).isEqualTo(HttpStatus.CREATED.value());

        var jsonEsperado = dadosProdutoResponse.write(new ListaProdutoDTO(dadosEsperados)).getJson();

        assertThat(response.getContentAsString()).isEqualTo(jsonEsperado);

    }

    @Test
    @DisplayName("Deveria retornar erro 400 ao validar dados errados")
    @WithMockUser
    void criar_produto_dadosErrados() throws Exception {


        //Exemplo do request enviado ao Controller via JSON baseado no que foi criado
        CadastroProdutoRequest cadatroProduto=  new CadastroProdutoRequest(
                "teste",
                BigDecimal.valueOf(-100.0),
                null,
                BigInteger.valueOf(1L),
                Set.of(1L)
        );

        var response = mocker
                .perform(post("/api/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(dadosProdutoRequest.write(
                                cadatroProduto).getJson())
                ).andReturn().getResponse();

        assertThat(response.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST.value());

    }


  
}
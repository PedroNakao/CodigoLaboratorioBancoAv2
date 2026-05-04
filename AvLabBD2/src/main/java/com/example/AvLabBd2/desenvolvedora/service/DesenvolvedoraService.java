package com.example.AvLabBd2.desenvolvedora.service;

import com.example.AvLabBd2.desenvolvedora.model.Desenvolvedora;
import com.example.AvLabBd2.desenvolvedora.repository.DesenvolvedoraRepository;
import com.example.AvLabBd2.historicoMensagem.repository.HistoricoRepository;
import com.example.AvLabBd2.mensagem.model.Mensagem;
import com.example.AvLabBd2.mensagem.repository.MensagemRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import javax.sql.DataSource;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DesenvolvedoraService {
    private final DesenvolvedoraRepository desenvolvedoraRepository;
    private final MensagemRepository mensagemRepository;
    private final HistoricoRepository  historicoRepository;

    public void PreencherDesenvolvedoras() throws IOException{
        File arq = ResourceUtils.getFile("classpath:txts/videogames.txt");
        BufferedReader br = new BufferedReader( new InputStreamReader(new FileInputStream(arq), StandardCharsets.UTF_8));
        try{
            String linha;
            while((linha = br.readLine()) != null) {
                if(desenvolvedoraRepository.findByNome(linha).isEmpty()){
                    Desenvolvedora desenvolvedora = new Desenvolvedora();
                    desenvolvedora.setNome(linha);
                    desenvolvedoraRepository.save(desenvolvedora);
                }
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }finally {
            br.close();
        }
    }

    //DesenvolvedoraService
    public void PreencherMicrosoft() throws IOException{
        List<Mensagem> mensagens = new ArrayList<>();
        InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream("txts/curiosidadesMicrosoft.txt");

        BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
        Desenvolvedora desenvolvedora = null;
        try{
            String linha;
            while((linha = br.readLine()) != null){
                if (linha.isBlank()){
                    continue;
                }

                if (linha.contains("#")){
                    String nome = linha.split("#")[1].trim();
                    desenvolvedora = desenvolvedoraRepository.findByNome(nome)
                            .orElseThrow(()-> new RuntimeException("Desenvolvedora não encontrada"));
                }else{
                    Mensagem mensagem = new Mensagem();
                    mensagem.setTexto(linha.trim());
                    mensagem.setTipoMarca(desenvolvedora);
                    mensagens.add(mensagem);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally{
            br.close();
        }
        mensagemRepository.saveAll(mensagens);
    }

    //DesenvolvedoraService
    public String escolheMensagemAleatoria (int desenvolvedoraID) {
        int[] ultimasMensagens = historicoRepository.pegarMensagensRecentes(desenvolvedoraID);
        if (ultimasMensagens.length == 0) {
            return desenvolvedoraRepository.escolhaMensagemAleatoria
                    (desenvolvedoraID, 0, 0, 0);
        }
        if (ultimasMensagens.length == 1) {
            return desenvolvedoraRepository.escolhaMensagemAleatoria
                    (desenvolvedoraID, ultimasMensagens[0], 0, 0);
        }
        if (ultimasMensagens.length  == 2) {
            return desenvolvedoraRepository.escolhaMensagemAleatoria
                    (desenvolvedoraID, ultimasMensagens[0], ultimasMensagens[1], 0);
        }

        return desenvolvedoraRepository.escolhaMensagemAleatoria
                (desenvolvedoraID, ultimasMensagens[0],
                        ultimasMensagens[1],
                        ultimasMensagens[2]);

    }


    public Desenvolvedora buscarPorNome(String nome) {
        return desenvolvedoraRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Desenvolvedora não encontrada: " + nome));
    }

    @Autowired
    private DataSource dataSource;

    @PostConstruct
    public void testBanco() throws Exception {
        System.out.println("BANCO ATUAL = " + dataSource.getConnection().getCatalog());
    }

}

package br.com.wendelsegadilha.pedidos.notificacao.service;

import br.com.wendelsegadilha.pedidos.notificacao.entity.Pedido;
import br.com.wendelsegadilha.pedidos.notificacao.entity.enums.Status;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    public void enviarEmail(Pedido pedido){
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setFrom("pedido-api@service.com");
        simpleMailMessage.setTo(pedido.getEmailNotificacao());
        simpleMailMessage.setSubject("Pedido Feito");
        simpleMailMessage.setText(this.gerarMensagem(pedido));
        javaMailSender.send(simpleMailMessage);
    }

    private String gerarMensagem(Pedido pedido) {
        UUID pedidoId = pedido.getId();
        String cliente = pedido.getCliente();
        Status status = pedido.getStatus();
        Double valor = pedido.getValorTotal();
        return String.format("Ola %s seu pedido de nº %s, foi realizado com sucesso!! \nvalor total: %s \nStatus: %s  ", cliente, pedidoId, valor, status );
    }
}

package br.edu.unasp.comanda.service;

import br.edu.unasp.comanda.dto.ItemPedidoRequest;
import br.edu.unasp.comanda.dto.PedidoRequest;
import br.edu.unasp.comanda.dto.PedidoResponse;
import br.edu.unasp.comanda.exception.RecursoNaoEncontradoException;
import br.edu.unasp.comanda.model.*;
import br.edu.unasp.comanda.repository.PedidoRepository;
import br.edu.unasp.comanda.repository.PratoRepository;
import br.edu.unasp.comanda.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PratoRepository pratoRepository;
    private final UsuarioRepository usuarioRepository;

    /** RF-006: cria o pedido RECEBIDO. O preço vem sempre do banco, nunca do front. Pagamento simulado. */
    @Transactional
    public PedidoResponse criar(String emailCliente, PedidoRequest req) {
        Usuario cliente = clientePorEmail(emailCliente);

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setStatus(StatusPedido.RECEBIDO);
        pedido.setEnderecoEntrega(req.enderecoEntrega().trim());
        pedido.setObservacoes(req.observacoes());

        BigDecimal total = BigDecimal.ZERO;
        for (ItemPedidoRequest it : req.itens()) {
            Prato prato = pratoRepository.findByIdAndStatus(it.pratoId(), StatusPrato.ATIVO)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Prato " + it.pratoId() + " não está disponível"));

            PedidoItem item = new PedidoItem();
            item.setPedido(pedido);
            item.setPrato(prato);
            item.setQuantidade(it.quantidade());
            item.setPrecoUnitario(prato.getPrecoVenda());
            item.setObservacoes(it.observacoes());
            pedido.getItens().add(item);

            total = total.add(prato.getPrecoVenda().multiply(BigDecimal.valueOf(it.quantidade())));
        }
        pedido.setValorTotal(total);
        pedidoRepository.save(pedido);
        return PedidoResponse.de(pedido);
    }

    /** RF-008: histórico do cliente logado, mais recente primeiro (ordenação vem do Pageable). */
    @Transactional(readOnly = true)
    public Page<PedidoResponse> meus(String emailCliente, Pageable pageable) {
        Usuario cliente = clientePorEmail(emailCliente);
        return pedidoRepository.findByClienteId(cliente.getId(), pageable).map(PedidoResponse::de);
    }

    /** RF-007: acompanhar status. Só o dono do pedido enxerga (senão 404). */
    @Transactional(readOnly = true)
    public PedidoResponse status(String emailCliente, Long id) {
        Usuario cliente = clientePorEmail(emailCliente);
        return pedidoRepository.findByIdAndClienteId(id, cliente.getId())
                .map(PedidoResponse::de)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado"));
    }

    private Usuario clientePorEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
    }
}

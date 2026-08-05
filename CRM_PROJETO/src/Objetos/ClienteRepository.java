package Objetos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {
    private final List<Cliente> clientes = new ArrayList<>();
    private final List<String> auditoria = new ArrayList<>();
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public void cadastrar(Cliente cliente) {
        clientes.add(cliente);
        registrarAuditoria("Cadastro", cliente.getNome());
    }

    public Cliente consultarPorCpf(String cpf) {
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }

    public boolean alterar(String cpf, Cliente novosDados) {
        Cliente existente = consultarPorCpf(cpf);
        if (existente == null) {
            return false;
        }
        existente.setNome(novosDados.getNome());
        existente.setCpf(novosDados.getCpf());
        existente.setData(novosDados.getData());
        existente.setEmail(novosDados.getEmail());
        existente.setCidade(novosDados.getCidade());
        existente.setTelefone(novosDados.getTelefone());
        existente.setEstado(novosDados.getEstado());
        registrarAuditoria("Alteração", existente.getNome());
        return true;
    }

    public boolean excluir(String cpf) {
        Cliente existente = consultarPorCpf(cpf);
        if (existente == null) {
            return false;
        }
        clientes.remove(existente);
        registrarAuditoria("Exclusão", existente.getNome());
        return true;
    }

    public List<Cliente> listarTodos() {
        return clientes;
    }

    public List<String> getAuditoria() {
        return auditoria;
    }

    private void registrarAuditoria(String acao, String nomeCliente) {
        String registro = String.format("[%s] %s - Cliente: %s",
                LocalDateTime.now().format(FORMATTER), acao, nomeCliente);
        auditoria.add(registro);
    }
}
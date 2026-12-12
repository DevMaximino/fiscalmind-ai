
package br.com.fiscalmind.domain;

public record NfeDocument(
        String numero,
        String serie,
        String emitenteCnpj,
        String emitenteNome,
        String destinatarioDocumento,
        String destinatarioNome,
        String valorProdutos,
        String valorTotal
) {
}

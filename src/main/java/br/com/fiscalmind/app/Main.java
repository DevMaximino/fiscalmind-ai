
package br.com.fiscalmind.app;

import br.com.fiscalmind.domain.NfeDocument;
import br.com.fiscalmind.ingestion.NfeXmlReader;

import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("          FISCALMIND AI");
        System.out.println("================================");

        if (args.length == 0) {
            System.out.println("Nenhum arquivo XML foi informado.");
            return;
        }

        try {

            Path caminho = Path.of(args[0]);

            NfeXmlReader leitor = new NfeXmlReader();

            NfeDocument nfe = leitor.read(caminho);

            System.out.println("\n--- DADOS DA NF-e ---");

            System.out.println("Número: " + nfe.numero());
            System.out.println("Série: " + nfe.serie());

            System.out.println("\n--- EMITENTE ---");

            System.out.println("CNPJ/CPF: " + nfe.emitenteCnpj());
            System.out.println("Nome: " + nfe.emitenteNome());

            System.out.println("\n--- DESTINATÁRIO ---");

            System.out.println("Documento: "
                    + nfe.destinatarioDocumento());
            System.out.println("Nome: "
                    + nfe.destinatarioNome());

            System.out.println("\n--- VALORES ---");

            System.out.println("Produtos: R$ "
                    + nfe.valorProdutos());
            System.out.println("Total NF-e: R$ "
                    + nfe.valorTotal());

        } catch (Exception erro) {

            System.out.println("Falha ao processar o XML.");
            System.out.println("Motivo: " + erro.getMessage());

        }
    }
}

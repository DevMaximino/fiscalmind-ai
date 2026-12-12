
package br.com.fiscalmind.ingestion;

import br.com.fiscalmind.domain.NfeDocument;

import java.io.File;
import java.nio.file.Path;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class NfeXmlReader {

    public NfeDocument read(Path caminho) throws Exception {

        File arquivo = caminho.toFile();

        if (!arquivo.exists()) {
            throw new IllegalArgumentException(
                "Arquivo XML não encontrado: " + caminho
            );
        }

        DocumentBuilderFactory factory =
                DocumentBuilderFactory.newInstance();

        factory.setNamespaceAware(true);

        // Proteção contra entidades externas e ataques XXE.
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        factory.setFeature(
            "http://apache.org/xml/features/disallow-doctype-decl",
            true
        );
        factory.setFeature(
            "http://xml.org/sax/features/external-general-entities",
            false
        );
        factory.setFeature(
            "http://xml.org/sax/features/external-parameter-entities",
            false
        );

        factory.setXIncludeAware(false);
        factory.setExpandEntityReferences(false);

        DocumentBuilder builder = factory.newDocumentBuilder();

        Document documento = builder.parse(arquivo);

        documento.getDocumentElement().normalize();

        NodeList listaNfe =
                documento.getElementsByTagNameNS("*", "infNFe");

        if (listaNfe.getLength() == 0) {
            throw new IllegalArgumentException(
                "Estrutura infNFe não encontrada no XML."
            );
        }

        Element infNFe = (Element) listaNfe.item(0);

        Element ide = getElement(infNFe, "ide");
        Element emit = getElement(infNFe, "emit");
        Element dest = getElement(infNFe, "dest");
        Element total = getElement(infNFe, "total");

        Element icmsTot = getElement(total, "ICMSTot");

        return new NfeDocument(
            getText(ide, "nNF"),
            getText(ide, "serie"),
            getDocument(emit),
            getText(emit, "xNome"),
            getDocument(dest),
            getText(dest, "xNome"),
            getText(icmsTot, "vProd"),
            getText(icmsTot, "vNF")
        );
    }

    private Element getElement(Element pai, String nome) {

        if (pai == null) {
            throw new IllegalArgumentException(
                "Elemento não encontrado: " + nome
            );
        }

        NodeList elementos =
                pai.getElementsByTagNameNS("*", nome);

        if (elementos.getLength() == 0) {
            throw new IllegalArgumentException(
                "Campo obrigatório não encontrado: " + nome
            );
        }

        return (Element) elementos.item(0);
    }

    private String getText(Element pai, String nome) {

        return getElement(pai, nome)
                .getTextContent()
                .trim();
    }

    private String getDocument(Element pessoa) {

        NodeList cnpj =
                pessoa.getElementsByTagNameNS("*", "CNPJ");

        if (cnpj.getLength() > 0) {
            return cnpj.item(0).getTextContent().trim();
        }

        NodeList cpf =
                pessoa.getElementsByTagNameNS("*", "CPF");

        if (cpf.getLength() > 0) {
            return cpf.item(0).getTextContent().trim();
        }

        throw new IllegalArgumentException(
            "CNPJ ou CPF não encontrado."
        );
    }
}


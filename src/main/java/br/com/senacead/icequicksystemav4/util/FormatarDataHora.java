package br.com.senacead.icequicksystemav4.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Classe utilitária para formatação de datas e horas.
 */
public class FormatarDataHora {

    public static String formatarDataHoraCompleta(LocalDateTime dataHora) {
        if (dataHora == null) {
            return "N/A";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return dataHora.format(formatter);
    }

}

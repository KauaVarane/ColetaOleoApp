package coletaoleo.controle;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Pattern;

public class Validador {
    public static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);
    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    private Validador() {
    }

    private static String vazio(String campo) {
        return "Preencha o campo " + campo;
    }

    public static String obrigatorio(String v, String campo, int min, int max) {
        if (v.isEmpty()) {
            return vazio(campo);
        }
        if (v.length() < min) {
            return campo + " deve ter pelo menos " + min + " caracteres";
        }
        return v.length() > max ? campo + " deve ter no máximo " + max + " caracteres" : null;
    }

    public static String opcional(String v, String campo, int max) {
        return v.length() > max ? campo + " deve ter no máximo " + max + " caracteres" : null;
    }

    public static String selecao(String v, String descricao) {
        return v.isEmpty() ? "Selecione " + descricao : null;
    }

    public static String nome(String v, String campo) {
        String erro = obrigatorio(v, campo, 3, 100);
        if (erro != null) {
            return erro;
        }
        return v.matches("[\\p{L} .'-]+") ? null : campo + " não pode conter números ou símbolos";
    }

    public static String telefone(String v) {
        if (v.isEmpty()) {
            return vazio("Telefone");
        }
        if (!v.matches("[0-9() -]+")) {
            return "Telefone deve conter apenas números, espaços, parênteses e hífen";
        }
        int d = digitos(v).length();
        return d == 10 || d == 11 ? null : "Telefone deve ter 10 ou 11 dígitos (com DDD)";
    }

    public static String email(String v) {
        boolean ok = v.isEmpty() || (v.length() <= 100 && EMAIL.matcher(v).matches());
        return ok ? null : "E-mail inválido (exemplo: nome@dominio.com)";
    }

    public static Double numero(String v) {
        if (!v.matches("[0-9.,]+")) {
            return null;
        }
        try {
            return Double.valueOf(v.contains(",") ? v.replace(".", "").replace(",", ".") : v);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static String litros(String v, String campo, double max) {
        if (v.isEmpty()) {
            return vazio(campo);
        }
        Double n = numero(v);
        if (n == null) {
            return campo + " deve ser um número (exemplo: 200 ou 150,5)";
        }
        if (n <= 0) {
            return campo + " deve ser maior que zero";
        }
        return n > max ? campo + " deve ser no máximo " + (long) max + " litros" : null;
    }

    public static LocalDate data(String v) {
        try {
            return LocalDate.parse(v, DATA);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public static String dataValida(String v) {
        if (v.isEmpty()) {
            return vazio("Data");
        }
        LocalDate d = data(v);
        if (d == null) {
            return "Data inválida (use dd/mm/aaaa)";
        }
        return d.isAfter(LocalDate.now()) ? "A data não pode ser futura" : null;
    }

    public static String login(String v) {
        String erro = obrigatorio(v, "Login", 3, 50);
        if (erro != null) {
            return erro;
        }
        return v.matches("\\w+") ? null : "Login deve ter apenas letras, números e _";
    }

    public static String senha(String v, boolean obrigatoria) {
        if (v.isEmpty()) {
            return obrigatoria ? vazio("Senha") : null;
        }
        return v.length() < 6 ? "Senha deve ter pelo menos 6 caracteres" : null;
    }

    public static String cpf(String v) {
        if (v.isEmpty()) {
            return vazio("CPF");
        }
        if (!v.matches("[0-9.-]+")) {
            return "CPF deve conter apenas números, pontos e hífen";
        }
        return cpfValido(digitos(v)) ? null : "CPF inválido";
    }

    public static String digitos(String v) {
        return v.replaceAll("\\D", "");
    }

    public static String formatarCpf(String v) {
        String d = digitos(v);
        return d.length() != 11 ? v : d.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
    }

    private static boolean cpfValido(String d) {
        return d.length() == 11 && d.chars().distinct().count() > 1
                && digitoCpf(d, 9) == d.charAt(9) - '0' && digitoCpf(d, 10) == d.charAt(10) - '0';
    }

    private static int digitoCpf(String d, int qtd) {
        int soma = 0;
        for (int i = 0; i < qtd; i++) {
            soma += (d.charAt(i) - '0') * (qtd + 1 - i);
        }
        int resto = (soma * 10) % 11;
        return resto == 10 ? 0 : resto;
    }
}

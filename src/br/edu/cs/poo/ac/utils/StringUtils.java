package br.edu.cs.poo.ac.utils;

public class StringUtils {

    public static boolean estaVazia(String str) {
        if (str == null) {
            return true;
        }
        if (str.trim().isEmpty()) {
            return true;
        }
        return false;
    }

    public static boolean tamanhoExcedido(String str, int tamanho) {
        if (tamanho < 0) {
            return false;
        }

        if (str == null) {
            if (tamanho > 0) {
                return true;
            } else {
                return false;
            }
        }

        return str.length() > tamanho;
    }

    public static boolean tamanhoMenor(String str, int tamanho) {
        int len;
        if (str == null) {
            len = 0;
        } else {
            len = str.length();
        }
        return len < tamanho;
    }

    public static boolean emailValido(String email) {
        if (estaVazia(email)) {
            return false;
        }
        String emailLimpo = email.trim();
        if (emailLimpo.contains("@") && emailLimpo.contains(".") && !emailLimpo.contains(" ")) {
            return true;
        }
        return false;
    }

    public static boolean telefoneValido(String tel) {
        if (estaVazia(tel)) {
            return false;
        }
        String telLimpo = tel.trim();
        if (telLimpo.length() < 12 || telLimpo.length() > 13) {
            return false;
        }
        if (telLimpo.charAt(0) == '(' && telLimpo.charAt(3) == ')') {
            return true;
        }
        return false;
    }
}
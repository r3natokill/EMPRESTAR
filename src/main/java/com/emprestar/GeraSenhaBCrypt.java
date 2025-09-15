package com.emprestar;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeraSenhaBCrypt {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String senhaCriptografada = encoder.encode("123");
        System.out.println("Senha 123 criptografada: " + senhaCriptografada);
    }
}

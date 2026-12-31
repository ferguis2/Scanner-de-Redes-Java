package main.java.auditor.negocio;

import java.util.ArrayList;
import java.util.List;

public class Cidr {

    private static String baseOf(String cidr){
        cidr = cidr.strip();
        String[] divisionCidr = cidr.split("/");
        if (!divisionCidr[1].equals("24") || divisionCidr.length != 2){
            throw new IllegalArgumentException("Usa una red /24, por ejemplo 192.168.1.0/24");
        }
        String[] divisionOctetos = divisionCidr[0].split("\\.");
        if (divisionOctetos.length != 4){
            throw new IllegalArgumentException(String.format("IP inválida: %s", divisionCidr[0]));
        }

        try {
            for(String num: divisionOctetos){
                if (Integer.parseInt(num) > 255 || Integer.parseInt(num) < 0){
                    throw new IllegalArgumentException(String.format("IP inválida: %s", divisionCidr[0]));
                }
            }
        } catch (IllegalArgumentException e){
            throw new IllegalArgumentException(String.format("IP inválida: %s", divisionCidr[0]));
        }
        return String.format("%s.%s.%s.", divisionOctetos[0], divisionOctetos[1], divisionOctetos[2]);
    }

    public static String normalize(String cidr){
        return String.format("%s0/24", baseOf(cidr));
    }

    public static List<String> expand(String cidr){
        List<String> direccionesIp = new ArrayList<>();
        for(int i = 1; i < 255; i ++){
            direccionesIp.add(String.format("%s%d",baseOf(cidr),i));
        }
        return direccionesIp;
    }

}

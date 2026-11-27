package nio.renombrar;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatronesTest {
    static void main(String[] args) {
        String[] tiposPatrones = {
                "\\d+",
                "\\d+-\\d+",

        };
        final Pattern PATRON = Pattern.compile(
                "(\\d+(?:\\.\\d+)?)(?:\\s*-\\s*(\\d+(?:\\.\\d+)?))?"
        );

        String texto = "123Hola Mundo123-456 difuvbf 111-111  sdufsduf 222  ";
        String textoDos = "123Hola Mundo123-123 EXTRA a dfe23428234 823idfn 8 ifnrfne";
        Pattern patrón = Pattern.compile("\\d+-\\d+");
        Pattern patrónDos = Pattern.compile(" 8 ", Pattern.CASE_INSENSITIVE);
        Matcher matcher = PATRON.matcher(texto);
        Matcher matcherDos = patrónDos.matcher(textoDos);
        String parte = "";

        while (matcher.find()) {
            parte = matcher.group(1);
            String dos = matcher.group(2);
            System.out.println(parte + " " + dos);

            texto = texto.replace(parte, "");
            if (dos != null) {
                texto = texto.replace(dos, "");
            }
            System.out.println(texto);
//            if (matcher.find()) {
//                parte = matcher.group(1);
//                dos = matcher.group(2);
//                System.out.println(parte + " " + dos);
//                break;
//            }
        }


//        if (matcher.find()) {
//        } else {
//            System.out.println("NO");
//        }

        if (matcherDos.find()) {
            parte = matcherDos.group();
            System.out.println(parte);
        } else {
            System.out.println("NO");
        }
    }
}

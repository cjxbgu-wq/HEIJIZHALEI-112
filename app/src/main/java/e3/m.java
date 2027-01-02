package e3;

public class m {
    public String a(e eVar) {
        String string = eVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String b(g gVar) {
        return a(gVar);
    }
}

package j3;

import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
public class m {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    public static <T> void a(Appendable appendable, T t4, d3.b<? super T, ? extends CharSequence> bVar) throws IOException {
        CharSequence charSequenceValueOf;
        e3.f.e(appendable, "<this>");
        if (bVar == null) {
            if (t4 instanceof CharSequence) {
                appendable.append((CharSequence) t4);
            } else if (t4 instanceof Character) {
                appendable.append(((Character) t4).charValue());
            } else {
                appendable.append(String.valueOf((Object) t4));
            }
            return;
        }
        charSequenceValueOf = (CharSequence) bVar.b(t4);
        appendable.append(charSequenceValueOf);
    }
}

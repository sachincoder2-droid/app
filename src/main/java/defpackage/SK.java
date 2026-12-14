package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class SK {
    public static final Set a = B52.i('}', '>', ';', ')', ']', '/', '\"', '\'', '`');
    public static final Set b = B52.i("css", "js", "mjs", "cjs", "jsx", "ts", "tsx", "kt", "kts", "java", "c", "h", "cpp", "hpp", "cc", "rs", "go", "php", "json");

    public static void a(String str, String str2, ArrayList arrayList) {
        String strE = AbstractC6079mb1.e("<", str2, "\\b");
        MQ1 mq1 = MQ1.IGNORE_CASE;
        int iE = Z42.e(LQ1.c(new LQ1(strE, mq1), str));
        int iE2 = Z42.e(LQ1.c(new LQ1(AbstractC6079mb1.e("</", str2, "\\s*>"), mq1), str));
        if (iE > iE2) {
            arrayList.add(new RK("unclosed-".concat(str2), AbstractC3708dj.l(AbstractC1329Mu.l("<", iE, str2, "> ", " baar khula par "), iE2, " baar band hua - iske baad ka poora page browser me gayab ho jayega"), true));
        }
    }
}

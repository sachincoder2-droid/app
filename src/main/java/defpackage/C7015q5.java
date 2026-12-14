package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: q5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7015q5 {
    public static final List a = AbstractC6820pM.i("agent", "ejent", "ejant", "ajent", "aijent", "subagent", "mission", "mishan", "delegat");
    public static final List b = AbstractC6820pM.i("background", "backgr", "baikgr", "baikagr", "bekgr", "bekagr");
    public static final List c = AbstractC6820pM.i("peeche", "piche", "pichhe", "peechhe");
    public static final List d = AbstractC6820pM.i("kar", "karo", "karte", "karti", "chala", "chalao", "se");
    public static final Set e = B52.i("mat", "mt", "nahi", "nahin", "nhi", "nai", "dont", "don", "not", "no", "never", "bina", "without", "naheen", "nahee", "band", "cancel", "rok", "roko", "stop", "hatao");
    public static final C8791wi f = new C8791wi();

    public static void a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return;
        }
        C8791wi c8791wi = f;
        synchronized (c8791wi) {
            try {
                C6747p5 c6747p5 = (C6747p5) c8791wi.m();
                if (c6747p5 != null && jCurrentTimeMillis - c6747p5.b <= 30000 && (AbstractC8011tn2.u(string, c6747p5.a, false) || AbstractC8011tn2.u(c6747p5.a, string, false))) {
                    c8791wi.p();
                }
                c8791wi.h(new C6747p5(jCurrentTimeMillis, string));
                while (true) {
                    C8791wi c8791wi2 = f;
                    if (c8791wi2.Q > 8) {
                        c8791wi2.o();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

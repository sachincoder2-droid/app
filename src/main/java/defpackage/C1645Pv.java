package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: Pv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1645Pv {
    public static final LQ1 d = new LQ1("[^a-z]+");
    public final InterfaceC0139Bi0 a = C6724p01.r0;
    public final long b = 10000;
    public final C8791wi c = new C8791wi();

    public final void a(long j) {
        while (true) {
            C8791wi c8791wi = this.c;
            if (!(!c8791wi.isEmpty()) || j - ((Number) ((C5911ly1) c8791wi.first()).O).longValue() <= this.b) {
                return;
            } else {
                c8791wi.o();
            }
        }
    }

    public final synchronized void b(long j, String str) {
        Set setC = c(str);
        if (setC.isEmpty()) {
            return;
        }
        this.c.h(new C5911ly1(Long.valueOf(j), setC));
        a(j);
    }

    public final Set c(String str) {
        List<String> listH = d.h(0, ((String) this.a.k(str)).toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (String str2 : listH) {
            StringBuilder sb = new StringBuilder();
            int length = str2.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str2.charAt(i);
                if ('a' <= cCharAt && cCharAt < '{' && !AbstractC5868ln2.y("aeiouhy", cCharAt) && (sb.length() == 0 || AbstractC5868ln2.N(sb) != cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            if (string.length() < 2) {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        return AbstractC6552oM.t0(arrayList);
    }
}

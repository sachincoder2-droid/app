package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class KT1 {
    public C5354jt0 a;
    public AbstractC5952m63 d;
    public LinkedHashMap e = new LinkedHashMap();
    public String b = "GET";
    public KA c = new KA(1);

    public final LT1 a() {
        C5354jt0 c5354jt0 = this.a;
        if (c5354jt0 == null) {
            throw new IllegalStateException("url == null".toString());
        }
        String str = this.b;
        C2558Yp0 c2558Yp0B = this.c.b();
        AbstractC5952m63 abstractC5952m63 = this.d;
        LinkedHashMap linkedHashMap = this.e;
        byte[] bArr = AbstractC5471kJ2.a;
        return new LT1(c5354jt0, str, c2558Yp0B, abstractC5952m63, linkedHashMap.isEmpty() ? R50.O : Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap)));
    }

    public final void b() {
        d("GET", null);
    }

    public final void c(String str, String str2) {
        this.c.g(str, str2);
    }

    public final void d(String str, AbstractC5952m63 abstractC5952m63) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }
        if (abstractC5952m63 == null) {
            if (!(!(str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")))) {
                throw new IllegalArgumentException(AbstractC6079mb1.e("method ", str, " must have a request body.").toString());
            }
        } else if (!Je3.k(str)) {
            throw new IllegalArgumentException(AbstractC6079mb1.e("method ", str, " must not have a request body.").toString());
        }
        this.b = str;
        this.d = abstractC5952m63;
    }

    public final void e(String str) {
        this.c.f(str);
    }

    public final void f(String str) {
        if (AbstractC8011tn2.u(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (AbstractC8011tn2.u(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        C5086it0 c5086it0 = new C5086it0();
        c5086it0.c(null, str);
        this.a = c5086it0.a();
    }
}

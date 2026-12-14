package defpackage;

import java.net.URI;

/* JADX INFO: loaded from: classes.dex */
public final class FS2 {
    public static final FS2 a = new FS2();
    public static final C3208br2 b = new C3208br2(SK2.U);
    public static final C3208br2 c = new C3208br2(SK2.V);

    public static final C4273fq1 a() {
        return (C4273fq1) b.getValue();
    }

    public static final LT1 b(String str) {
        KT1 kt1F = AbstractC6494o8.f(str);
        kt1F.c.g("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
        kt1F.c.g("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        kt1F.c.g("Accept-Language", "en-IN,en;q=0.9,hi;q=0.8");
        return kt1F.a();
    }

    public static String c(String str) {
        Object nu1;
        String strR = AbstractC8011tn2.r(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"', '\'', '.', ','), " ", "", false);
        if (strR.length() == 0 || !AbstractC5868ln2.y(strR, '.')) {
            return null;
        }
        if (!AbstractC8011tn2.u(strR, "http://", false) && !AbstractC8011tn2.u(strR, "https://", false)) {
            strR = "https://".concat(strR);
        }
        try {
            nu1 = new URI(strR);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        URI uri = (URI) nu1;
        if (uri == null) {
            return null;
        }
        String host = uri.getHost();
        if (!(!(host == null || AbstractC8011tn2.o(host)))) {
            uri = null;
        }
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, InterfaceC4174fU interfaceC4174fU) {
        ES2 es2;
        if (interfaceC4174fU instanceof ES2) {
            es2 = (ES2) interfaceC4174fU;
            int i = es2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                es2.T = i - Integer.MIN_VALUE;
            } else {
                es2 = new ES2(this, interfaceC4174fU);
            }
        } else {
            es2 = new ES2(this, interfaceC4174fU);
        }
        Object objH = es2.R;
        XU xu = XU.O;
        int i2 = es2.T;
        if (i2 == 0) {
            Gg3.i(objH);
            es2.T = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C9526zS2(str, null), es2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        C6847pS2 c6847pS2 = objH instanceof C6847pS2 ? (C6847pS2) objH : null;
        if (c6847pS2 != null) {
            return c6847pS2.a;
        }
        return null;
    }
}

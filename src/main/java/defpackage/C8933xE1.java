package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: xE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8933xE1 implements InterfaceC7593sE1 {
    public static final C8933xE1 a = new C8933xE1();
    public static final C2544Yl2 b;
    public static final ZN1 c;
    public static volatile Context d;
    public static volatile RE1 e;
    public static volatile long f;
    public static final ReentrantLock g;
    public static final C0432Ed1 h;
    public static final C3208br2 i;

    static {
        C2544Yl2 c2544Yl2A = U63.a(new SE1(AE1.f, null, false, 0L));
        b = c2544Yl2A;
        c = new ZN1(c2544Yl2A);
        g = new ReentrantLock();
        Pattern pattern = C0432Ed1.d;
        h = AbstractC2983b13.b("application/json");
        i = new C3208br2(C0828Hy1.Y);
    }

    public static final void a() {
        Qb3 ue1;
        C8933xE1 c8933xE1 = a;
        RE1 re1 = e;
        if (re1 != null) {
            if (!re1.a(System.currentTimeMillis())) {
                re1 = null;
            }
            if (re1 != null) {
                String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
                if (strD.length() == 0) {
                    k(new UE1(AE1.g), "usage");
                    return;
                }
                String strJ = AbstractC3708dj.j(AbstractC5868ln2.v0(strD, '/'), "/v1/agentic/plan/usage");
                int[] iArr = C4816hs0.a;
                if (!C4816hs0.b(strJ)) {
                    k(new UE1(new GE1("host")), "usage");
                    return;
                }
                c(true);
                try {
                    try {
                        C4273fq1 c4273fq1 = (C4273fq1) i.getValue();
                        KT1 kt1 = new KT1();
                        kt1.f(strJ);
                        kt1.c.g("Authorization", "Bearer " + re1.a);
                        kt1.b();
                        GU1 gu1F = c4273fq1.b(kt1.a()).f();
                        try {
                            int i2 = gu1F.R;
                            String strD2 = gu1F.T.d("X-Maya-Relay");
                            if (strD2 == null) {
                                strD2 = null;
                            }
                            boolean zB = AbstractC2894ag3.b(strD2, "1");
                            C6026mO1 c6026mO1 = gu1F.U;
                            String strY = c6026mO1 != null ? c6026mO1.y() : null;
                            if (strY == null) {
                                strY = "";
                            }
                            ue1 = Ub3.j(strY, i2, zB);
                            AbstractC8254uh3.a(gu1F, null);
                            c(false);
                            UE1 ue2 = ue1 instanceof UE1 ? (UE1) ue1 : null;
                            Bb3 bb3 = ue2 != null ? ue2.d : null;
                            GE1 ge1 = bb3 instanceof GE1 ? (GE1) bb3 : null;
                            String str = ge1 != null ? ge1.b : null;
                            if (!AbstractC2894ag3.b(str, "token_expired") && !AbstractC2894ag3.b(str, "unauthenticated")) {
                                k(ue1, "usage");
                                return;
                            } else {
                                c8933xE1.g(re1.a);
                                j();
                                return;
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC8254uh3.a(gu1F, th);
                                throw th2;
                            }
                        }
                    } catch (Exception e2) {
                        ue1 = new UE1(new IE1(1, e2.getClass().getSimpleName()));
                    }
                } catch (Throwable th3) {
                    c(false);
                    throw th3;
                }
            }
        }
        j();
    }

    public static Qb3 b(String str, String str2) throws JSONException {
        JSONObject jSONObjectQ = AbstractC0094Ax.q("device_id", str2, "nonce", YM0.a());
        jSONObjectQ.put("app_version", "5.2.73");
        String string = jSONObjectQ.toString();
        KT1 kt1F = AbstractC6494o8.f(str);
        C0432Ed1 c0432Ed1 = C8648wA0.a;
        for (Map.Entry entry : C8648wA0.k(System.currentTimeMillis() + f, str2, string).entrySet()) {
            kt1F.c((String) entry.getKey(), (String) entry.getValue());
        }
        C0432Ed1 c0432Ed1D = h;
        Charset charset = SD.a;
        if (c0432Ed1D != null) {
            Charset charsetA = c0432Ed1D.a(null);
            if (charsetA == null) {
                Pattern pattern = C0432Ed1.d;
                c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = string.getBytes(charset);
        int length = bytes.length;
        AbstractC5471kJ2.c(bytes.length, 0, length);
        kt1F.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
        try {
            GU1 gu1F = ((C4273fq1) i.getValue()).b(kt1F.a()).f();
            try {
                int i2 = gu1F.R;
                String strD = gu1F.T.d("X-Maya-Relay");
                if (strD == null) {
                    strD = null;
                }
                boolean zB = AbstractC2894ag3.b(strD, "1");
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                Qb3 qb3I = Ub3.i(strY, i2, zB);
                AbstractC8254uh3.a(gu1F, null);
                return qb3I;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            return new UE1(new IE1(1, e2.getClass().getSimpleName()));
        }
    }

    public static void c(boolean z) {
        C2544Yl2 c2544Yl2;
        Object value;
        do {
            c2544Yl2 = b;
            value = c2544Yl2.getValue();
        } while (!c2544Yl2.h(value, SE1.a((SE1) value, null, null, z, 0L, 11)));
    }

    public static String f() {
        String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        return AbstractC8011tn2.o(strD) ? "" : AbstractC3708dj.j(AbstractC5868ln2.v0(AbstractC5868ln2.s0(strD).toString(), '/'), "/v1/agentic/plan");
    }

    public static Bb3 h() {
        return ((SE1) b.getValue()).a;
    }

    public static Qb3 i() {
        Context context = d;
        if (context == null) {
            UE1 ue1 = new UE1(new GE1("no_context"));
            k(ue1, "token");
            return ue1;
        }
        String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (strD.length() == 0) {
            UE1 ue2 = new UE1(AE1.g);
            k(ue2, "token");
            return ue2;
        }
        String strJ = AbstractC3708dj.j(AbstractC5868ln2.v0(strD, '/'), "/v1/agentic/plan/token");
        int[] iArr = C4816hs0.a;
        if (!C4816hs0.b(strJ)) {
            UE1 ue3 = new UE1(new GE1("host"));
            k(ue3, "token");
            return ue3;
        }
        C0432Ed1 c0432Ed1 = C8648wA0.a;
        String strB = C8648wA0.b(context);
        if (strB.length() == 0 || strB.equals("unknown")) {
            UE1 ue4 = new UE1(new GE1("bad_device"));
            k(ue4, "token");
            return ue4;
        }
        c(true);
        try {
            Qb3 qb3B = b(strJ, strB);
            if ((qb3B instanceof UE1) && AbstractC2894ag3.b(((UE1) qb3B).d, AE1.d) && ((UE1) qb3B).e > 0) {
                f = ((UE1) qb3B).e - System.currentTimeMillis();
                qb3B = b(strJ, strB);
            }
            k(qb3B, "token");
            return qb3B;
        } finally {
            c(false);
        }
    }

    public static Qb3 j() {
        if (!g.tryLock(30000L, TimeUnit.MILLISECONDS)) {
            return new UE1(new BE1(1));
        }
        try {
            RE1 re1 = e;
            if (re1 != null) {
                if (!re1.a(System.currentTimeMillis())) {
                    re1 = null;
                }
                if (re1 != null) {
                    return new TE1(re1.a, 0L, ((SE1) b.getValue()).b);
                }
            }
            return i();
        } finally {
            g.unlock();
        }
    }

    public static void k(Qb3 qb3, String str) {
        OE1 oe1;
        Bb3 bb3G;
        Object value;
        String strJ;
        Object value2;
        VE1 ve1;
        Context context;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = qb3 instanceof TE1;
        TE1 te1 = z ? (TE1) qb3 : null;
        if (te1 == null || (oe1 = te1.f) == null) {
            VE1 ve2 = qb3 instanceof VE1 ? (VE1) qb3 : null;
            oe1 = ve2 != null ? ve2.d : null;
        }
        if (oe1 != null && (context = d) != null) {
            boolean z2 = oe1.i;
            SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
            editorEdit.putBoolean("ultra_granted", z2);
            editorEdit.apply();
            K7.d.a();
        }
        AE1 ae1 = AE1.c;
        if (z) {
            OE1 oe2 = ((TE1) qb3).f;
            bb3G = oe2 != null ? Ub3.g(oe2, jCurrentTimeMillis) : ae1;
        } else if (qb3 instanceof VE1) {
            bb3G = Ub3.g(((VE1) qb3).d, jCurrentTimeMillis);
        } else {
            if (!(qb3 instanceof UE1)) {
                throw new C6288nN();
            }
            bb3G = ((UE1) qb3).d;
        }
        n(bb3G, oe1);
        if (z) {
            TE1 te2 = (TE1) qb3;
            long j = AbstractC9316yf3.j(te2.e, 120L, 3600L);
            e = new RE1((1000 * j) + jCurrentTimeMillis, te2.d);
            C2544Yl2 c2544Yl2 = b;
            while (true) {
                Object value3 = c2544Yl2.getValue();
                SE1 se1 = (SE1) value3;
                OE1 oe3 = te2.f;
                if (oe3 == null) {
                    oe3 = se1.b;
                }
                OE1 oe4 = oe3;
                AE1 ae2 = ae1;
                if (c2544Yl2.h(value3, SE1.a(se1, oe4 != null ? Ub3.g(oe4, jCurrentTimeMillis) : ae1, oe4, false, jCurrentTimeMillis, 4))) {
                    break;
                } else {
                    ae1 = ae2;
                }
            }
            File file = AbstractC3806e6.a;
            OE1 oe5 = te2.f;
            Object objValueOf = oe5 != null ? Double.valueOf(oe5.b) : "-";
            OE1 oe6 = te2.f;
            Object objValueOf2 = oe6 != null ? Double.valueOf(oe6.c) : "-";
            AbstractC3806e6.c("AGENTIC plan token ok ttl_s=" + j + " daily=" + objValueOf + " weekly=" + objValueOf2 + " state=" + h().i());
            return;
        }
        if (qb3 instanceof VE1) {
            C2544Yl2 c2544Yl3 = b;
            do {
                value2 = c2544Yl3.getValue();
                ve1 = (VE1) qb3;
            } while (!c2544Yl3.h(value2, SE1.a((SE1) value2, Ub3.g(ve1.d, jCurrentTimeMillis), ve1.d, false, jCurrentTimeMillis, 4)));
            File file2 = AbstractC3806e6.a;
            OE1 oe7 = ve1.d;
            AbstractC3806e6.c("AGENTIC plan usage daily=" + oe7.b + " weekly=" + oe7.c + " state=" + h().i());
            return;
        }
        if (qb3 instanceof UE1) {
            UE1 ue1 = (UE1) qb3;
            if (ue1.d.h()) {
                e = null;
            }
            C2544Yl2 c2544Yl4 = b;
            do {
                value = c2544Yl4.getValue();
            } while (!c2544Yl4.h(value, SE1.a((SE1) value, ue1.d, null, false, jCurrentTimeMillis, 6)));
            File file3 = AbstractC3806e6.a;
            String strI = ue1.d.i();
            Bb3 bb3 = ue1.d;
            if (bb3 instanceof IE1) {
                IE1 ie1 = (IE1) bb3;
                int i2 = ie1.b;
                strJ = " cause=" + AbstractC7055qD2.y(i2) + " detail=" + AbstractC5868ln2.p0(60, ie1.c);
            } else if (bb3 instanceof FE1) {
                strJ = " reason=".concat(AbstractC5868ln2.p0(40, ((FE1) bb3).b));
            } else if (bb3 instanceof HE1) {
                strJ = " reason=".concat(AbstractC5868ln2.p0(40, ((HE1) bb3).b));
            } else if (bb3 instanceof CE1) {
                strJ = AbstractC6079mb1.d(((CE1) bb3).b, " until=");
            } else {
                strJ = bb3 instanceof BE1 ? AbstractC6494o8.j(" retry_after_s=", ((BE1) bb3).b) : "";
            }
            AbstractC3806e6.c("AGENTIC plan " + str + " refused state=" + strI + strJ);
        }
    }

    public static Object l(Context context, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C8665wE1(context, null), interfaceC4174fU);
    }

    public static void n(Bb3 bb3, OE1 oe1) {
        int i2;
        int i3;
        Context context = d;
        if (context == null) {
            return;
        }
        try {
            LE1 le1F = AbstractC8646w93.f(context);
            LE1 le1D = Db3.d(le1F, bb3, oe1);
            if (AbstractC2894ag3.b(le1D, le1F)) {
                return;
            }
            AbstractC8646w93.i(context, le1D);
            int i4 = 0;
            if ((le1D != null ? le1D.a : 0) != (le1F != null ? le1F.a : 0)) {
                File file = AbstractC3806e6.a;
                String strD = "-";
                String strD2 = (le1F == null || (i3 = le1F.a) == 0) ? "-" : AbstractC2951au1.d(i3);
                if (le1D != null && (i2 = le1D.a) != 0) {
                    strD = AbstractC2951au1.d(i2);
                }
                long j = le1D != null ? le1D.b : 0L;
                if (le1D != null && le1D.c) {
                    i4 = 1;
                }
                AbstractC3806e6.c("AGENTIC plan held " + strD2 + " -> " + strD + " until=" + j + " gift=" + i4);
            }
        } catch (Throwable unused) {
        }
    }

    public final void d(Double d2, Double d3) {
        C2544Yl2 c2544Yl2;
        Object value;
        SE1 se1A;
        OE1 oe1;
        if (d2 == null && d3 == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        do {
            c2544Yl2 = b;
            value = c2544Yl2.getValue();
            se1A = (SE1) value;
            Bb3 bb3G = se1A.a;
            boolean z = bb3G instanceof DE1;
            if (((!z && !(bb3G instanceof EE1)) || !bb3G.l(jCurrentTimeMillis)) && (oe1 = se1A.b) != null) {
                OE1 oe1A = OE1.a(oe1, d2 != null ? d2.doubleValue() : oe1.b, d3 != null ? d3.doubleValue() : oe1.c, 0L, 0L, 1017);
                if (AbstractC2894ag3.b(bb3G, AE1.c) || AbstractC2894ag3.b(bb3G, AE1.f) || z || (bb3G instanceof EE1)) {
                    bb3G = Ub3.g(oe1A, jCurrentTimeMillis);
                }
                se1A = SE1.a(se1A, bb3G, oe1A, false, jCurrentTimeMillis, 4);
            }
        } while (!c2544Yl2.h(value, se1A));
    }

    public final AbstractC9564zb3 e() {
        AbstractC9564zb3 c7861tE1;
        RE1 re1 = e;
        if (re1 != null) {
            if (!re1.a(System.currentTimeMillis())) {
                re1 = null;
            }
            if (re1 != null) {
                return new C8129uE1(re1.a);
            }
        }
        ReentrantLock reentrantLock = g;
        if (!reentrantLock.tryLock(30000L, TimeUnit.MILLISECONDS)) {
            return new C7861tE1(new BE1(1));
        }
        try {
            RE1 re2 = e;
            if (re2 != null) {
                RE1 re3 = re2.a(System.currentTimeMillis()) ? re2 : null;
                if (re3 != null) {
                    C8129uE1 c8129uE1 = new C8129uE1(re3.a);
                    reentrantLock.unlock();
                    return c8129uE1;
                }
            }
            Qb3 qb3I = i();
            if (qb3I instanceof TE1) {
                c7861tE1 = new C8129uE1(((TE1) qb3I).d);
            } else if (qb3I instanceof UE1) {
                c7861tE1 = new C7861tE1(((UE1) qb3I).d);
            } else {
                if (!(qb3I instanceof VE1)) {
                    throw new C6288nN();
                }
                c7861tE1 = new C7861tE1(new GE1("usage"));
            }
            reentrantLock.unlock();
            return c7861tE1;
        } catch (Throwable th) {
            g.unlock();
            throw th;
        }
    }

    public final void g(String str) {
        RE1 re1 = e;
        if (AbstractC2894ag3.b(re1 != null ? re1.a : null, str)) {
            e = null;
        }
    }

    public final void m(Bb3 bb3) {
        Object value;
        SE1 se1;
        OE1 oe1;
        if (bb3.h()) {
            e = null;
        }
        n(bb3, null);
        C2544Yl2 c2544Yl2 = b;
        do {
            value = c2544Yl2.getValue();
            se1 = (SE1) value;
            OE1 oe1A = se1.b;
            if (oe1A != null) {
                if (bb3 instanceof DE1) {
                    long j = ((DE1) bb3).b;
                    Long lValueOf = Long.valueOf(j);
                    if (j <= 0) {
                        lValueOf = null;
                    }
                    oe1A = OE1.a(oe1A, 100.0d, 0.0d, lValueOf != null ? lValueOf.longValue() : oe1A.d, 0L, 1013);
                } else if (bb3 instanceof EE1) {
                    long j2 = ((EE1) bb3).b;
                    Long lValueOf2 = Long.valueOf(j2);
                    if (j2 <= 0) {
                        lValueOf2 = null;
                    }
                    oe1A = OE1.a(oe1A, 0.0d, 100.0d, 0L, lValueOf2 != null ? lValueOf2.longValue() : oe1A.e, 1003);
                }
                oe1 = oe1A;
            } else {
                oe1 = null;
            }
        } while (!c2544Yl2.h(value, SE1.a(se1, bb3, oe1, false, System.currentTimeMillis(), 4)));
    }
}

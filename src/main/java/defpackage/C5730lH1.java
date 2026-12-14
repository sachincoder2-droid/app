package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: lH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5730lH1 {
    public static final C7592sE0 Y = new C7592sE0();
    public static final C0432Ed1 Z;
    public static volatile C5730lH1 a0;
    public final C3208br2 A;
    public final C3208br2 B;
    public volatile boolean C;
    public boolean D;
    public C7098qO1 E;
    public boolean F;
    public int G;
    public int H;
    public SD0 I;
    public C2020Tk2 J;
    public C2020Tk2 K;
    public SD0 L;
    public Network M;
    public C8747wZ N;
    public int O;
    public String P;
    public String Q;
    public long R;
    public final AtomicInteger S;
    public final ConcurrentHashMap T;
    public volatile boolean U;
    public final HashSet V;
    public final C2544Yl2 W;
    public final ZN1 X;
    public final Context a;
    public final C2544Yl2 b;
    public final ZN1 c;
    public final C2544Yl2 d;
    public final ZN1 e;
    public final C2544Yl2 f;
    public final ZN1 g;
    public final C2544Yl2 h;
    public final ZN1 i;
    public final C2544Yl2 j;
    public final ZN1 k;
    public final C3398ca2 l;
    public final XN1 m;
    public final C2544Yl2 n;
    public final ZN1 o;
    public final C3398ca2 p;
    public final XN1 q;
    public final C0991Jn0 r;
    public volatile int s;
    public volatile String t;
    public final QU u;
    public final C3639dU v;
    public final C3639dU w;
    public final C3208br2 x;
    public final C0440Ef1 y;
    public final C3208br2 z;

    static {
        Pattern pattern = C0432Ed1.d;
        Z = AbstractC2983b13.b("application/json");
    }

    public C5730lH1(Context context) {
        this.a = context;
        C2544Yl2 c2544Yl2A = U63.a(new HF1(1, 6, 0L, null));
        this.b = c2544Yl2A;
        this.c = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(new C5998mH1());
        this.d = c2544Yl2A2;
        this.e = new ZN1(c2544Yl2A2);
        Q50 q50 = Q50.O;
        C2544Yl2 c2544Yl2A3 = U63.a(q50);
        this.f = c2544Yl2A3;
        this.g = new ZN1(c2544Yl2A3);
        C2544Yl2 c2544Yl2A4 = U63.a(null);
        this.h = c2544Yl2A4;
        this.i = new ZN1(c2544Yl2A4);
        C2544Yl2 c2544Yl2A5 = U63.a(q50);
        this.j = c2544Yl2A5;
        this.k = new ZN1(c2544Yl2A5);
        C3398ca2 c3398ca2B = A63.b(0, 64, 0, 5);
        this.l = c3398ca2B;
        this.m = new XN1(c3398ca2B);
        C2544Yl2 c2544Yl2A6 = U63.a(C4727hY0.a);
        this.n = c2544Yl2A6;
        this.o = new ZN1(c2544Yl2A6);
        C3398ca2 c3398ca2B2 = A63.b(0, 4, 0, 5);
        this.p = c3398ca2B2;
        this.q = new XN1(c3398ca2B2);
        this.r = new C0991Jn0(10, (byte) 0);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        executorC8203uX.getClass();
        QU quV0 = XG2.P.v0(1);
        this.u = quV0;
        this.v = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), quV0));
        this.w = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), executorC8203uX));
        this.x = new C3208br2(new C7185qi0(this, 8));
        this.y = new C0440Ef1(1);
        this.z = new C3208br2(new C7185qi0(this, 6));
        this.A = new C3208br2(C0828Hy1.b0);
        this.B = new C3208br2(C0828Hy1.c0);
        this.P = "";
        this.S = new AtomicInteger(0);
        this.T = new ConcurrentHashMap();
        this.V = new HashSet();
        C2544Yl2 c2544Yl2A7 = U63.a(null);
        this.W = c2544Yl2A7;
        this.X = new ZN1(c2544Yl2A7);
    }

    public static XF1 L(int i, String str) {
        Object nu1;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (i == 200 && jSONObject != null) {
            String strOptString = jSONObject.optString("token");
            if (strOptString.length() == 0) {
                return new WF1("no token");
            }
            long j = AbstractC9316yf3.j(jSONObject.optLong("expires_in", 43200L), 60L, 604800L) * 1000;
            List list = KH1.a;
            return new VF1(strOptString, j, KH1.m(jSONObject.opt("me")));
        }
        String strOptString2 = jSONObject != null ? jSONObject.optString("error") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        if (i == 503 || strOptString2.equals("site_unreachable")) {
            if (strOptString2.length() == 0) {
                strOptString2 = "HTTP 503";
            }
            return new WF1(strOptString2);
        }
        if (i != 403 && i != 401) {
            return new WF1(AbstractC6494o8.j("HTTP ", i));
        }
        if (strOptString2.length() == 0) {
            strOptString2 = AbstractC6494o8.j("HTTP ", i);
        }
        return new UF1(strOptString2);
    }

    public static void S(String str) {
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("PLAY " + str);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:56:0x0120  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:64:0x0136  */
    /* JADX WARN: Code duplicated, block: B:66:0x013f  */
    /* JADX WARN: Code duplicated, block: B:72:0x014c  */
    /* JADX WARN: Code duplicated, block: B:77:0x017d A[LOOP:0: B:75:0x0177->B:77:0x017d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0199  */
    /* JADX WARN: Code duplicated, block: B:82:0x019f  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01de A[Catch: all -> 0x01e3, TryCatch #2 {all -> 0x01e3, blocks: (B:86:0x01d8, B:88:0x01de, B:95:0x01eb), top: B:112:0x01d8, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ea  */
    public static final Object a(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        C2786aH1 c2786aH1;
        String strConcat;
        String strB;
        String str;
        C5730lH1 c5730lH2;
        String str2;
        String str3;
        String str4;
        C1799Rh1 c1799Rh1;
        String str5;
        Context context;
        KT1 kt1F;
        C0432Ed1 c0432Ed1D;
        Charset charset;
        GU1 gu1F;
        C6026mO1 c6026mO1;
        String strY;
        Charset charsetA;
        long j;
        long jCurrentTimeMillis;
        c5730lH1.getClass();
        if (interfaceC4174fU instanceof C2786aH1) {
            c2786aH1 = (C2786aH1) interfaceC4174fU;
            int i = c2786aH1.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2786aH1.Y = i - Integer.MIN_VALUE;
            } else {
                c2786aH1 = new C2786aH1(c5730lH1, interfaceC4174fU);
            }
        } else {
            c2786aH1 = new C2786aH1(c5730lH1, interfaceC4174fU);
        }
        Object objC = c2786aH1.W;
        XU xu = XU.O;
        int i2 = c2786aH1.Y;
        String str6 = "";
        if (i2 != 0) {
            if (i2 == 1) {
                c1799Rh1 = c2786aH1.V;
                Context context2 = c2786aH1.U;
                String str7 = c2786aH1.T;
                str5 = c2786aH1.S;
                c5730lH2 = c2786aH1.R;
                try {
                    Gg3.i(objC);
                    context = context2;
                    strB = str7;
                    try {
                        c2786aH1.R = c5730lH2;
                        c2786aH1.S = str5;
                        c2786aH1.T = strB;
                        c2786aH1.U = null;
                        c2786aH1.V = null;
                        c2786aH1.Y = 2;
                        objC = c1799Rh1.c(c2786aH1, context, (String) objC);
                        if (objC == xu) {
                            return xu;
                        }
                        str4 = strB;
                        str3 = str5;
                    } catch (Throwable unused) {
                        str4 = strB;
                        str3 = str5;
                    }
                } catch (Throwable unused2) {
                    str4 = str7;
                    str3 = str5;
                    strB = str4;
                    strConcat = str3;
                    j = C1799Rh1.W;
                    if (j <= 0) {
                        str2 = "";
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis() - j;
                        if (jCurrentTimeMillis >= 0) {
                            str2 = "";
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2.length() == 0) {
                        return new WF1("no lease");
                    }
                    C0432Ed1 c0432Ed1 = C8648wA0.a;
                    String strM = C8648wA0.m(c5730lH2.a, strB, str2, false);
                    kt1F = AbstractC6494o8.f(strConcat);
                    for (Map.Entry entry : C8648wA0.k(System.currentTimeMillis(), strB, strM).entrySet()) {
                        kt1F.c((String) entry.getKey(), (String) entry.getValue());
                    }
                    c0432Ed1D = Z;
                    charset = SD.a;
                    if (c0432Ed1D != null) {
                        charsetA = c0432Ed1D.a(null);
                        if (charsetA == null) {
                            Pattern pattern = C0432Ed1.d;
                            c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                        } else {
                            charset = charsetA;
                        }
                    }
                    byte[] bytes = strM.getBytes(charset);
                    int length = bytes.length;
                    AbstractC5471kJ2.c(bytes.length, 0, length);
                    kt1F.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
                    gu1F = ((C4273fq1) c5730lH2.A.getValue()).b(kt1F.a()).f();
                    int i3 = gu1F.R;
                    c6026mO1 = gu1F.U;
                    if (c6026mO1 != null) {
                        strY = c6026mO1.y();
                    } else {
                        strY = null;
                    }
                    if (strY == null) {
                        str6 = strY;
                    }
                    XF1 xf1L = L(i3, str6);
                    AbstractC8254uh3.a(gu1F, null);
                    return xf1L;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = c2786aH1.T;
                str3 = c2786aH1.S;
                C5730lH1 c5730lH3 = c2786aH1.R;
                try {
                    Gg3.i(objC);
                    c5730lH2 = c5730lH3;
                    try {
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable unused4) {
                    c5730lH2 = c5730lH3;
                }
            }
            strB = str4;
            strConcat = str3;
            j = C1799Rh1.W;
            if (j <= 0) {
                str2 = "";
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - j;
                if (jCurrentTimeMillis >= 0 || jCurrentTimeMillis > 240000) {
                    str2 = "";
                } else {
                    str2 = C1799Rh1.V;
                }
            }
            if (str2.length() == 0) {
                return new WF1("no lease");
            }
        } else {
            Gg3.i(objC);
            String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
            if (strD.length() == 0) {
                return new UF1("no_relay");
            }
            strConcat = strD.concat("/play/v1/session");
            int[] iArr = C4816hs0.a;
            if (!C4816hs0.b(strConcat)) {
                return new UF1("host");
            }
            C0432Ed1 c0432Ed2 = C8648wA0.a;
            strB = C8648wA0.b(c5730lH1.a);
            if (strB.length() == 0 || strB.equals("unknown")) {
                return new WF1("bad_device");
            }
            C1799Rh1 c1799Rh2 = C1799Rh1.U;
            long j2 = C1799Rh1.W;
            if (j2 <= 0) {
                str = "";
            } else {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j2;
                if (jCurrentTimeMillis2 < 0 || jCurrentTimeMillis2 > 240000) {
                    str = "";
                } else {
                    str = C1799Rh1.V;
                }
            }
            if (str.length() != 0) {
                String str8 = str;
                c5730lH2 = c5730lH1;
                str2 = str8;
            } else {
                if (!c5730lH1.r().s()) {
                    return new UF1("licence_required");
                }
                try {
                    Context context3 = c5730lH1.a;
                    WM0 wm0R = c5730lH1.r();
                    c2786aH1.R = c5730lH1;
                    c2786aH1.S = strConcat;
                    c2786aH1.T = strB;
                    c2786aH1.U = context3;
                    c2786aH1.V = c1799Rh2;
                    c2786aH1.Y = 1;
                    Object objQ = wm0R.q(c2786aH1);
                    if (objQ == xu) {
                        return xu;
                    }
                    c5730lH2 = c5730lH1;
                    c1799Rh1 = c1799Rh2;
                    str5 = strConcat;
                    objC = objQ;
                    context = context3;
                    c2786aH1.R = c5730lH2;
                    c2786aH1.S = str5;
                    c2786aH1.T = strB;
                    c2786aH1.U = null;
                    c2786aH1.V = null;
                    c2786aH1.Y = 2;
                    objC = c1799Rh1.c(c2786aH1, context, (String) objC);
                    if (objC == xu) {
                        return xu;
                    }
                    str4 = strB;
                    str3 = str5;
                    strB = str4;
                    strConcat = str3;
                    j = C1799Rh1.W;
                    if (j <= 0) {
                        str2 = "";
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis() - j;
                        if (jCurrentTimeMillis >= 0) {
                            str2 = "";
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2.length() == 0) {
                        return new WF1("no lease");
                    }
                } catch (Throwable unused5) {
                    c5730lH2 = c5730lH1;
                    str3 = strConcat;
                    str4 = strB;
                }
            }
        }
        C0432Ed1 c0432Ed3 = C8648wA0.a;
        String strM2 = C8648wA0.m(c5730lH2.a, strB, str2, false);
        kt1F = AbstractC6494o8.f(strConcat);
        while (r2.hasNext()) {
            kt1F.c((String) entry.getKey(), (String) entry.getValue());
        }
        c0432Ed1D = Z;
        charset = SD.a;
        if (c0432Ed1D != null) {
            charsetA = c0432Ed1D.a(null);
            if (charsetA == null) {
                Pattern pattern2 = C0432Ed1.d;
                c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes2 = strM2.getBytes(charset);
        int length2 = bytes2.length;
        AbstractC5471kJ2.c(bytes2.length, 0, length2);
        kt1F.d("POST", new NT1(c0432Ed1D, length2, bytes2, 0));
        try {
            gu1F = ((C4273fq1) c5730lH2.A.getValue()).b(kt1F.a()).f();
            try {
                int i4 = gu1F.R;
                c6026mO1 = gu1F.U;
                if (c6026mO1 != null) {
                    strY = c6026mO1.y();
                } else {
                    strY = null;
                }
                if (strY == null) {
                    str6 = strY;
                }
                XF1 xf1L2 = L(i4, str6);
                AbstractC8254uh3.a(gu1F, null);
                return xf1L2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return new WF1(e.getClass().getSimpleName());
        }
    }

    public static /* synthetic */ Object i(C5730lH1 c5730lH1, long j, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return c5730lH1.h(10000L, j, interfaceC0139Bi0, interfaceC4174fU);
    }

    public static AbstractC8517vg3 s(SF1 sf1) {
        C5911ly1 c5911ly1;
        if (sf1 instanceof QF1) {
            List list = KH1.a;
            JSONObject jSONObject = ((QF1) sf1).a;
            return new C6253nE0(KH1.i("waiting", jSONObject), KH1.i("online", jSONObject));
        }
        if (!(sf1 instanceof OF1)) {
            if (AbstractC2894ag3.b(sf1, PF1.a)) {
                return C5985mE0.b;
            }
            if (AbstractC2894ag3.b(sf1, PF1.b)) {
                return C5985mE0.a;
            }
            if (sf1 instanceof RF1) {
                return new C6521oE0(((RF1) sf1).a);
            }
            throw new C6288nN();
        }
        OF1 of1 = (OF1) sf1;
        JSONObject jSONObject2 = of1.d;
        if (jSONObject2 != null) {
            List list2 = KH1.a;
            c5911ly1 = new C5911ly1(KH1.i("waiting", jSONObject2), KH1.i("online", jSONObject2));
        } else {
            c5911ly1 = new C5911ly1(null, null);
        }
        S("queue join refused " + of1.a + "/" + of1.b + "/" + of1.c);
        return new C5717lE0(of1.a, of1.b, of1.c, (Integer) c5911ly1.O, (Integer) c5911ly1.P);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object A(int i, InterfaceC4174fU interfaceC4174fU, String str) {
        IG1 ig1;
        C5730lH1 c5730lH1;
        SF1 sf1;
        String str2;
        int i2 = 1;
        if (interfaceC4174fU instanceof IG1) {
            ig1 = (IG1) interfaceC4174fU;
            int i3 = ig1.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ig1.V = i3 - Integer.MIN_VALUE;
            } else {
                ig1 = new IG1(this, interfaceC4174fU);
            }
        } else {
            ig1 = new IG1(this, interfaceC4174fU);
        }
        Object objI = ig1.T;
        XU xu = XU.O;
        int i4 = ig1.V;
        String strU = null;
        if (i4 != 0) {
            if (i4 == 1) {
                c5730lH1 = (C5730lH1) ig1.R;
                Gg3.i(objI);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = ig1.S;
                sf1 = (SF1) ig1.R;
                Gg3.i(objI);
            }
            return new NF1(sf1, str2);
        }
        Gg3.i(objI);
        if (!AbstractC2894ag3.b(str, "ludo") && !AbstractC2894ag3.b(str, "snakes")) {
            return new NF1(new RF1("unknown_game"), null);
        }
        if (2 > i || i >= 5) {
            return new NF1(new RF1("size"), null);
        }
        S("room open " + str + " size=" + i);
        C9209yG1 c9209yG1 = new C9209yG1(str, i, i2);
        ig1.R = this;
        ig1.V = 1;
        objI = i(this, 8000L, c9209yG1, ig1, 1);
        if (objI == xu) {
            return xu;
        }
        c5730lH1 = this;
        sf1 = (SF1) objI;
        if (!(sf1 instanceof QF1)) {
            if (sf1 instanceof OF1) {
                OF1 of1 = (OF1) sf1;
                StringBuilder sbB = AbstractC2868ab2.b("room open refused ", of1.a, "/");
                sbB.append(of1.b);
                sbB.append("/");
                sbB.append(of1.c);
                String string = sbB.toString();
                c5730lH1.getClass();
                S(string);
            }
            return new NF1(sf1, null);
        }
        List list = KH1.a;
        JSONObject jSONObject = ((QF1) sf1).a;
        String strU2 = KH1.u("room", jSONObject);
        if (strU2 == null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("room");
            if (jSONObjectOptJSONObject != null) {
                String strU3 = KH1.u("room", jSONObjectOptJSONObject);
                strU = strU3 == null ? KH1.u("id", jSONObjectOptJSONObject) : strU3;
            }
        } else {
            strU = strU2;
        }
        C5806la1 c5806la1 = new C5806la1(22, (QF1) sf1, c5730lH1);
        ig1.R = sf1;
        ig1.S = strU;
        ig1.V = 2;
        if (c5730lH1.y(c5806la1, ig1) == xu) {
            return xu;
        }
        str2 = strU;
        return new NF1(sf1, str2);
    }

    public final void B(String str) {
        Object nu1;
        String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        String strJ = AbstractC3708dj.j(AbstractC8011tn2.t(AbstractC8011tn2.t(strD, "https://", "wss://"), "http://", "ws://"), "/play/v1/ws");
        int[] iArr = C4816hs0.a;
        if (!C4816hs0.b(strD.concat("/play/v1/ws"))) {
            HF1 hf1 = new HF1(9, 2, 0L, "host");
            C2544Yl2 c2544Yl2 = this.b;
            c2544Yl2.getClass();
            c2544Yl2.j(null, hf1);
            return;
        }
        int i = this.G + 1;
        this.G = i;
        this.F = false;
        try {
            Object systemService = this.a.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            nu1 = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        this.M = (Network) (nu1 instanceof NU1 ? null : nu1);
        C4273fq1 c4273fq1 = (C4273fq1) this.B.getValue();
        KT1 kt1 = new KT1();
        kt1.f(strJ);
        this.E = c4273fq1.c(kt1.a(), new MF1(this, i, str));
    }

    public final void C() {
        Long lValueOf;
        C0440Ef1 c0440Ef1 = this.y;
        List listQ0 = AbstractC6552oM.q0(c0440Ef1.a.values());
        C2544Yl2 c2544Yl2 = this.f;
        c2544Yl2.getClass();
        c2544Yl2.j(null, listQ0);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Collection collectionValues = c0440Ef1.a.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((ED0) obj).f.P) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            ED0 ed0 = (ED0) it.next();
            boolean z = ed0.c;
            long j = ed0.i;
            if (z) {
                j += 5000;
            }
            lValueOf = Long.valueOf(j - jElapsedRealtime);
            while (it.hasNext()) {
                ED0 ed1 = (ED0) it.next();
                boolean z2 = ed1.c;
                long j2 = ed1.i;
                if (z2) {
                    j2 += 5000;
                }
                Long lValueOf2 = Long.valueOf(j2 - jElapsedRealtime);
                if (lValueOf.compareTo(lValueOf2) > 0) {
                    lValueOf = lValueOf2;
                }
            }
        } else {
            lValueOf = null;
        }
        Long lValueOf3 = lValueOf != null ? Long.valueOf(AbstractC9316yf3.c(lValueOf.longValue(), 0L)) : null;
        C2020Tk2 c2020Tk2 = this.J;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        if (lValueOf3 == null) {
            return;
        }
        this.J = AbstractC5030if3.f(this.v, null, 0, new JG1(lValueOf3, this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(String str, InterfaceC4174fU interfaceC4174fU) {
        NG1 ng1;
        C5730lH1 c5730lH1;
        SF1 sf1;
        if (interfaceC4174fU instanceof NG1) {
            ng1 = (NG1) interfaceC4174fU;
            int i = ng1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                ng1.V = i - Integer.MIN_VALUE;
            } else {
                ng1 = new NG1(this, interfaceC4174fU);
            }
        } else {
            ng1 = new NG1(this, interfaceC4174fU);
        }
        Object objI = ng1.T;
        XU xu = XU.O;
        int i2 = ng1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = ng1.S;
                c5730lH1 = (C5730lH1) ng1.R;
                Gg3.i(objI);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sf1 = (SF1) ng1.R;
                Gg3.i(objI);
            }
            return sf1;
        }
        Gg3.i(objI);
        BY0 by0 = new BY0(str, 20);
        ng1.R = this;
        ng1.S = str;
        ng1.V = 1;
        objI = i(this, 0L, by0, ng1, 3);
        if (objI == xu) {
            return xu;
        }
        c5730lH1 = this;
        SF1 sf2 = (SF1) objI;
        if (!(sf2 instanceof QF1)) {
            return sf2;
        }
        C2782aG1 c2782aG1 = new C2782aG1(c5730lH1, str, 8);
        ng1.R = sf2;
        ng1.S = null;
        ng1.V = 2;
        if (c5730lH1.y(c2782aG1, ng1) == xu) {
            return xu;
        }
        sf1 = sf2;
        return sf1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object E(String str, InterfaceC4174fU interfaceC4174fU) {
        OG1 og1;
        C5730lH1 c5730lH1;
        if (interfaceC4174fU instanceof OG1) {
            og1 = (OG1) interfaceC4174fU;
            int i = og1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                og1.V = i - Integer.MIN_VALUE;
            } else {
                og1 = new OG1(this, interfaceC4174fU);
            }
        } else {
            og1 = new OG1(this, interfaceC4174fU);
        }
        OG1 og2 = og1;
        Object objH = og2.T;
        XU xu = XU.O;
        int i2 = og2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = og2.S;
                c5730lH1 = og2.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        PG1 pg1 = new PG1(this, str, null);
        og2.R = this;
        og2.S = str;
        og2.V = 1;
        objH = AbstractC5030if3.h(this.u, pg1, og2);
        if (objH == xu) {
            return xu;
        }
        c5730lH1 = this;
        int iIntValue = ((Number) objH).intValue();
        if (iIntValue <= 0) {
            return new OF1("room_closed");
        }
        C9209yG1 c9209yG1 = new C9209yG1(str, iIntValue, 3);
        og2.R = null;
        og2.S = null;
        og2.V = 2;
        objH = i(c5730lH1, 0L, c9209yG1, og2, 3);
        return objH == xu ? xu : objH;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object F(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        QG1 qg1;
        C5730lH1 c5730lH1;
        if (interfaceC4174fU instanceof QG1) {
            qg1 = (QG1) interfaceC4174fU;
            int i = qg1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                qg1.W = i - Integer.MIN_VALUE;
            } else {
                qg1 = new QG1(this, interfaceC4174fU);
            }
        } else {
            qg1 = new QG1(this, interfaceC4174fU);
        }
        QG1 qg2 = qg1;
        Object objH = qg2.U;
        XU xu = XU.O;
        int i2 = qg2.W;
        if (i2 != 0) {
            if (i2 == 1) {
                str2 = qg2.T;
                str = qg2.S;
                c5730lH1 = qg2.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        RG1 rg1 = new RG1(this, str, null);
        qg2.R = this;
        qg2.S = str;
        qg2.T = str2;
        qg2.W = 1;
        objH = AbstractC5030if3.h(this.u, rg1, qg2);
        if (objH == xu) {
            return xu;
        }
        c5730lH1 = this;
        C7866tF2 c7866tF2 = (C7866tF2) objH;
        int iA = XD.a(str2, (FW1) c7866tF2.O, ((Boolean) c7866tF2.P).booleanValue(), ((Boolean) c7866tF2.Q).booleanValue());
        if (iA != 1) {
            return new RF1("chat_".concat(AbstractC1329Mu.o(iA).toLowerCase(Locale.ROOT)));
        }
        C2891ag0 c2891ag0 = new C2891ag0(str, 3, str2);
        qg2.R = null;
        qg2.S = null;
        qg2.T = null;
        qg2.W = 2;
        objH = i(c5730lH1, 0L, c2891ag0, qg2, 3);
        return objH == xu ? xu : objH;
    }

    public final void G() {
        long j;
        if (this.C) {
            int i = this.H;
            int i2 = i + 1;
            this.H = i2;
            long[] jArr = V53.a;
            if (i2 <= 0) {
                j = jArr[0];
            } else {
                j = i < 4 ? jArr[i] : 300000L;
            }
            C2544Yl2 c2544Yl2 = this.b;
            HF1 hf1 = new HF1(7, 4, SystemClock.elapsedRealtime() + j, null);
            c2544Yl2.getClass();
            c2544Yl2.j(null, hf1);
            SD0 sd0 = this.I;
            if (sd0 != null) {
                sd0.g(null);
            }
            this.I = AbstractC5030if3.f(this.v, null, 0, new SG1(j, this, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object H(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        TG1 tg1;
        int iB;
        C5730lH1 c5730lH1;
        String str3;
        String str4;
        if (interfaceC4174fU instanceof TG1) {
            tg1 = (TG1) interfaceC4174fU;
            int i = tg1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                tg1.W = i - Integer.MIN_VALUE;
            } else {
                tg1 = new TG1(this, interfaceC4174fU);
            }
        } else {
            tg1 = new TG1(this, interfaceC4174fU);
        }
        TG1 tg2 = tg1;
        Object objI = tg2.U;
        XU xu = XU.O;
        int i2 = tg2.W;
        if (i2 == 0) {
            Gg3.i(objI);
            C5998mH1 c5998mH1 = (C5998mH1) this.d.getValue();
            List list = XD.a;
            boolean zD = c5998mH1.d(str);
            if (c5998mH1.c(str)) {
                iB = 6;
            } else {
                iB = !zD ? 5 : XD.b(str2);
            }
            if (iB != 1) {
                return new RF1("chat_".concat(AbstractC1329Mu.o(iB).toLowerCase(Locale.ROOT)));
            }
            String string = AbstractC5868ln2.s0(str2).toString();
            C2891ag0 c2891ag0 = new C2891ag0(str, 4, string);
            tg2.R = this;
            tg2.S = str;
            tg2.T = string;
            tg2.W = 1;
            objI = i(this, 0L, c2891ag0, tg2, 3);
            if (objI == xu) {
                return xu;
            }
            c5730lH1 = this;
            str3 = str;
            str4 = string;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SF1 sf1 = (SF1) tg2.R;
                Gg3.i(objI);
                return sf1;
            }
            String str5 = tg2.T;
            String str6 = tg2.S;
            c5730lH1 = (C5730lH1) tg2.R;
            Gg3.i(objI);
            str4 = str5;
            str3 = str6;
        }
        SF1 sf2 = (SF1) objI;
        if (!(sf2 instanceof QF1)) {
            return sf2;
        }
        List list2 = KH1.a;
        Long l = new Long(KH1.d(((QF1) sf2).a.optLong("ts", 0L)));
        if (l.longValue() <= 0) {
            l = null;
        }
        DL0 dl0 = new DL0(1, l != null ? l.longValue() : System.currentTimeMillis(), c5730lH1, str3, str4, (QF1) sf2);
        tg2.R = sf2;
        tg2.S = null;
        tg2.T = null;
        tg2.W = 2;
        return c5730lH1.y(dl0, tg2) == xu ? xu : sf2;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x0126  */
    /* JADX WARN: Code duplicated, block: B:47:0x012e  */
    /* JADX WARN: Code duplicated, block: B:49:0x013c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x013d  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object I(XI1 xi1, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        XG1 xg1;
        String str3;
        Object objH;
        C5730lH1 c5730lH1;
        XI1 xi2;
        String str4;
        int i;
        Object objI;
        String str5;
        SF1 sf1;
        C5766lQ1 c5766lQ1;
        C1591Ph1 c1591Ph1;
        SF1 sf2;
        C5730lH1 c5730lH2;
        String str6;
        SF1 sf3;
        if (interfaceC4174fU instanceof XG1) {
            xg1 = (XG1) interfaceC4174fU;
            int i2 = xg1.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xg1.X = i2 - Integer.MIN_VALUE;
            } else {
                xg1 = new XG1(this, interfaceC4174fU);
            }
        } else {
            xg1 = new XG1(this, interfaceC4174fU);
        }
        XG1 xg2 = xg1;
        Object objJ = xg2.V;
        XU xu = XU.O;
        int i3 = xg2.X;
        Serializable serializable = null;
        if (i3 != 0) {
            if (i3 == 1) {
                String str7 = xg2.U;
                str4 = (String) xg2.T;
                xi2 = (XI1) xg2.S;
                c5730lH1 = (C5730lH1) xg2.R;
                Gg3.i(objJ);
                objH = objJ;
                str3 = str7;
            } else if (i3 == 2) {
                String str8 = (String) xg2.S;
                C5730lH1 c5730lH3 = (C5730lH1) xg2.R;
                Gg3.i(objJ);
                objI = objJ;
                str5 = str8;
                c5730lH1 = c5730lH3;
                i = 3;
                sf1 = (SF1) objI;
                c5766lQ1 = new C5766lQ1();
                c1591Ph1 = new C1591Ph1(sf1, c5730lH1, str5, c5766lQ1, 5);
                xg2.R = c5730lH1;
                xg2.S = sf1;
                xg2.T = c5766lQ1;
                xg2.X = i;
                if (c5730lH1.y(c1591Ph1, xg2) == xu) {
                    return xu;
                }
                sf2 = sf1;
                c5730lH2 = c5730lH1;
                str6 = (String) c5766lQ1.O;
                if (str6 == null) {
                    return sf2;
                }
                xg2.R = sf2;
                xg2.S = serializable;
                xg2.T = serializable;
                xg2.X = 4;
                objJ = c5730lH2.j(str6, xg2);
                if (objJ == xu) {
                    return xu;
                }
                sf3 = sf2;
            } else if (i3 == 3) {
                c5766lQ1 = (C5766lQ1) xg2.T;
                sf2 = (SF1) xg2.S;
                c5730lH2 = (C5730lH1) xg2.R;
                Gg3.i(objJ);
                serializable = null;
                str6 = (String) c5766lQ1.O;
                if (str6 == null) {
                    return sf2;
                }
                xg2.R = sf2;
                xg2.S = serializable;
                xg2.T = serializable;
                xg2.X = 4;
                objJ = c5730lH2.j(str6, xg2);
                if (objJ == xu) {
                    return xu;
                }
                sf3 = sf2;
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sf3 = (SF1) xg2.R;
                Gg3.i(objJ);
            }
            return sf3;
        }
        Gg3.i(objJ);
        if (!LH1.b.contains(str)) {
            return new RF1("unknown_game");
        }
        if (!((C5998mH1) this.d.getValue()).d(xi1.a)) {
            return new OF1("not_friends");
        }
        YG1 yg1 = new YG1(this, xi1, str, str2, null);
        xg2.R = this;
        xg2.S = xi1;
        xg2.T = str;
        str3 = str2;
        xg2.U = str3;
        xg2.X = 1;
        objH = AbstractC5030if3.h(this.u, yg1, xg2);
        if (objH == xu) {
            return xu;
        }
        c5730lH1 = this;
        xi2 = xi1;
        str4 = str;
        String str9 = (String) objH;
        if (str9 == null) {
            return new OF1("already");
        }
        C7081qK0 c7081qK0 = new C7081qK0(xi2, str4, str3, 25);
        xg2.R = c5730lH1;
        xg2.S = str9;
        xg2.T = null;
        xg2.U = null;
        xg2.X = 2;
        i = 3;
        objI = i(c5730lH1, 0L, c7081qK0, xg2, 3);
        if (objI == xu) {
            return xu;
        }
        str5 = str9;
        sf1 = (SF1) objI;
        c5766lQ1 = new C5766lQ1();
        c1591Ph1 = new C1591Ph1(sf1, c5730lH1, str5, c5766lQ1, 5);
        xg2.R = c5730lH1;
        xg2.S = sf1;
        xg2.T = c5766lQ1;
        xg2.X = i;
        if (c5730lH1.y(c1591Ph1, xg2) == xu) {
            return xu;
        }
        sf2 = sf1;
        c5730lH2 = c5730lH1;
        str6 = (String) c5766lQ1.O;
        if (str6 == null) {
            return sf2;
        }
        xg2.R = sf2;
        xg2.S = serializable;
        xg2.T = serializable;
        xg2.X = 4;
        objJ = c5730lH2.j(str6, xg2);
        if (objJ == xu) {
            return xu;
        }
        sf3 = sf2;
        return sf3;
    }

    public final Object J(String str, int i, String str2, String str3, boolean z, C4513gj1 c4513gj1, String str4, AbstractC4710hU abstractC4710hU) {
        return i(this, 0L, new ZG1(i, c4513gj1, str, str2, str3, str4, z), abstractC4710hU, 3);
    }

    public final Object K(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        return !B52.i("room.resign", "room.offer_draw", "room.rematch", "room.claim").contains(str) ? new RF1("type") : i(this, 0L, new C2891ag0(str, 5, str2), interfaceC4174fU, 3);
    }

    public final void M(C5998mH1 c5998mH1, boolean z) {
        C2544Yl2 c2544Yl2 = this.d;
        if (c5998mH1 == c2544Yl2.getValue()) {
            return;
        }
        boolean z2 = !((C5998mH1) c2544Yl2.getValue()).b.isEmpty();
        c2544Yl2.getClass();
        c2544Yl2.j(null, c5998mH1);
        C2020Tk2 c2020Tk2 = this.K;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.K = AbstractC5030if3.f(this.v, null, 0, new C3054bH1(z, this, null), 3);
        if (z2 || !(!c5998mH1.b.isEmpty())) {
            return;
        }
        o("first friend");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(String str, InterfaceC4174fU interfaceC4174fU) {
        C3321cH1 c3321cH1;
        AbstractC5016ic3 abstractC5016ic3A;
        C5730lH1 c5730lH1;
        String str2;
        SF1 sf1;
        if (interfaceC4174fU instanceof C3321cH1) {
            c3321cH1 = (C3321cH1) interfaceC4174fU;
            int i = c3321cH1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3321cH1.V = i - Integer.MIN_VALUE;
            } else {
                c3321cH1 = new C3321cH1(this, interfaceC4174fU);
            }
        } else {
            c3321cH1 = new C3321cH1(this, interfaceC4174fU);
        }
        Object objI = c3321cH1.T;
        XU xu = XU.O;
        int i2 = c3321cH1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                abstractC5016ic3A = c3321cH1.S;
                c5730lH1 = (C5730lH1) c3321cH1.R;
                Gg3.i(objI);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sf1 = (SF1) c3321cH1.R;
                Gg3.i(objI);
            }
            return sf1;
        }
        Gg3.i(objI);
        abstractC5016ic3A = AbstractC5550kc3.a(str, AbstractC6822pM1.a("ownerMode"));
        boolean z = abstractC5016ic3A instanceof OH1;
        if (!z) {
            if (abstractC5016ic3A.equals(NH1.d)) {
                str2 = "too_short";
            } else if (abstractC5016ic3A.equals(NH1.c)) {
                str2 = "too_long";
            } else if (abstractC5016ic3A.equals(NH1.a)) {
                str2 = "bad_characters";
            } else if (abstractC5016ic3A.equals(NH1.b)) {
                str2 = "reserved";
            } else {
                if (!z) {
                    throw new C6288nN();
                }
                str2 = "ok";
            }
            return new RF1(str2);
        }
        C8006tm1 c8006tm1 = new C8006tm1(abstractC5016ic3A, 10);
        c3321cH1.R = this;
        c3321cH1.S = abstractC5016ic3A;
        c3321cH1.V = 1;
        objI = i(this, 0L, c8006tm1, c3321cH1, 3);
        if (objI == xu) {
            return xu;
        }
        c5730lH1 = this;
        SF1 sf2 = (SF1) objI;
        if (!(sf2 instanceof QF1)) {
            return sf2;
        }
        C5806la1 c5806la1 = new C5806la1(23, c5730lH1, abstractC5016ic3A);
        c3321cH1.R = sf2;
        c3321cH1.S = null;
        c3321cH1.V = 2;
        if (c5730lH1.y(c5806la1, c3321cH1) == xu) {
            return xu;
        }
        sf1 = sf2;
        return sf1;
    }

    public final void O(int i) {
        boolean z = this.F;
        this.E = null;
        this.F = false;
        p();
        if (((AbstractC6065mY0) this.n.getValue()).a()) {
            S("queue dropped with the socket");
            w(DX0.d);
        }
        if (this.C) {
            if (i == 4401) {
                S("token refused (4401)");
                this.Q = null;
                if (!z && this.H != 0) {
                    G();
                    return;
                } else {
                    this.H++;
                    o("4401");
                    return;
                }
            }
            if (i != 4409) {
                if (i != 0) {
                    S("closed code=" + i);
                }
                G();
                return;
            }
            S("replaced by another socket (4409)");
            C2544Yl2 c2544Yl2 = this.b;
            HF1 hf1 = new HF1(8, 6, 0L, null);
            c2544Yl2.getClass();
            c2544Yl2.j(null, hf1);
        }
    }

    public final void P() {
        AbstractC5030if3.f(this.v, null, 0, new C3589dH1(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object Q(String str, InterfaceC4174fU interfaceC4174fU) {
        C3856eH1 c3856eH1;
        C5730lH1 c5730lH1;
        String simpleName;
        if (interfaceC4174fU instanceof C3856eH1) {
            c3856eH1 = (C3856eH1) interfaceC4174fU;
            int i = c3856eH1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3856eH1.U = i - Integer.MIN_VALUE;
            } else {
                c3856eH1 = new C3856eH1(this, interfaceC4174fU);
            }
        } else {
            c3856eH1 = new C3856eH1(this, interfaceC4174fU);
        }
        C3856eH1 c3856eH2 = c3856eH1;
        Object objI = c3856eH2.S;
        XU xu = XU.O;
        int i2 = c3856eH2.U;
        if (i2 == 0) {
            Gg3.i(objI);
            BY0 by0 = new BY0(str, 21);
            c3856eH2.R = this;
            c3856eH2.U = 1;
            objI = i(this, 0L, by0, c3856eH2, 3);
            if (objI == xu) {
                return xu;
            }
            c5730lH1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5730lH1 = c3856eH2.R;
            Gg3.i(objI);
        }
        SF1 sf1 = (SF1) objI;
        if (sf1 instanceof QF1) {
            simpleName = "ok";
        } else {
            OF1 of1 = sf1 instanceof OF1 ? (OF1) sf1 : null;
            if (of1 == null || (simpleName = of1.a) == null) {
                simpleName = sf1.getClass().getSimpleName();
            }
        }
        String strConcat = "room start ".concat(simpleName);
        c5730lH1.getClass();
        S(strConcat);
        return sf1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object R(InterfaceC4174fU interfaceC4174fU) {
        C4124fH1 c4124fH1;
        if (interfaceC4174fU instanceof C4124fH1) {
            c4124fH1 = (C4124fH1) interfaceC4174fU;
            int i = c4124fH1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4124fH1.T = i - Integer.MIN_VALUE;
            } else {
                c4124fH1 = new C4124fH1(this, interfaceC4174fU);
            }
        } else {
            c4124fH1 = new C4124fH1(this, interfaceC4174fU);
        }
        C4124fH1 c4124fH2 = c4124fH1;
        Object objI = c4124fH2.R;
        XU xu = XU.O;
        int i2 = c4124fH2.T;
        if (i2 == 0) {
            Gg3.i(objI);
            C3836eC1 c3836eC1 = C3836eC1.k0;
            c4124fH2.T = 1;
            objI = i(this, 0L, c3836eC1, c4124fH2, 3);
            if (objI == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objI);
        }
        SF1 sf1 = (SF1) objI;
        QF1 qf1 = sf1 instanceof QF1 ? (QF1) sf1 : null;
        if (qf1 == null) {
            return null;
        }
        List list = KH1.a;
        JSONObject jSONObject = qf1.a;
        return new C6806pI1(KH1.i("online", jSONObject), KH1.i("playing", jSONObject), KH1.s("queued", jSONObject), KH1.s("queued4", jSONObject));
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:69:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:72:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x010b  */
    /* JADX WARN: Code duplicated, block: B:74:0x010e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0125  */
    /* JADX WARN: Code duplicated, block: B:80:0x012b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0133  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public final void T() {
        C7665sW1 c7665sW1A;
        String str;
        C7665sW1 c7665sW1A2;
        boolean z;
        int i;
        String str2;
        int iC;
        C0675Gm0 c0675Gm0;
        FW1 fw1 = (FW1) this.h.getValue();
        if (fw1 == null) {
            return;
        }
        XI1 xi1 = ((C5998mH1) this.d.getValue()).a;
        String str3 = xi1 != null ? xi1.a : null;
        if (str3 == null) {
            str3 = "";
        }
        C0991Jn0 c0991Jn0 = this.r;
        String str4 = fw1.a;
        boolean z2 = fw1.h == GW1.PLAYING;
        C8201uW1 c8201uW1G = fw1.g(str3);
        String str5 = c8201uW1G != null ? c8201uW1G.b : null;
        String str6 = str5 != null ? str5 : "";
        boolean z3 = fw1.h == GW1.LOBBY;
        if (str4 != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) c0991Jn0.Q;
            c7665sW1A = (C7665sW1) linkedHashMap.get(str4);
            if (c7665sW1A != null && !z3) {
                if (z2) {
                    linkedHashMap.remove(str4);
                    LinkedHashSet linkedHashSet = (LinkedHashSet) c0991Jn0.R;
                    linkedHashSet.add(str4);
                    while (linkedHashSet.size() > c0991Jn0.P) {
                        linkedHashSet.remove(AbstractC6552oM.H(linkedHashSet));
                    }
                    if (c7665sW1A.d.length() == 0 && str6.length() > 0) {
                        c7665sW1A = C7665sW1.a(c7665sW1A, null, str6, 7);
                    }
                } else {
                    linkedHashMap.remove(str4);
                }
            }
            if (c7665sW1A == null) {
                return;
            }
            str = c7665sW1A.b;
            if (str.length() == 0) {
                str = fw1.b;
            }
            c7665sW1A2 = C7665sW1.a(c7665sW1A, str, null, 13);
            C7324rE0 c7324rE0 = MainActivity.n0;
            z = MainActivity.o0;
            String str7 = MainActivity.r0;
            int i2 = c7665sW1A2.c;
            boolean z4 = ((Number) this.p.g().getValue()).intValue() > 0;
            if ((!z && AbstractC2894ag3.b(str7, "play_room")) || (z && i2 == 2 && AbstractC2894ag3.b(str7, "play_match/{game}"))) {
                i = 3;
            } else if (z || !z4) {
                i = 2;
            } else {
                i = 1;
            }
            String strP0 = AbstractC5868ln2.p0(8, c7665sW1A2.a);
            int i3 = c7665sW1A2.c;
            StringBuilder sbB = AbstractC2868ab2.b("room ", strP0, " ");
            sbB.append(PU1.l(i3));
            sbB.append(" -> ");
            if (i != 1) {
                str2 = "NAVIGATE";
            } else if (i != 2) {
                str2 = "NOTIFY";
            } else if (i != 3) {
                str2 = "null";
            } else {
                str2 = "NOTHING";
            }
            sbB.append(str2);
            S(sbB.toString());
            iC = AbstractC0094Ax.C(i);
            c0675Gm0 = C0675Gm0.a0;
            if (iC != 0) {
                if (iC != 1) {
                    return;
                }
                c0675Gm0.W(this.a, c7665sW1A2);
            } else {
                if (this.p.n(c7665sW1A2)) {
                }
                c0675Gm0.W(this.a, c7665sW1A2);
            }
        }
        c0991Jn0.getClass();
        c7665sW1A = null;
        if (c7665sW1A == null) {
            return;
        }
        str = c7665sW1A.b;
        if (str.length() == 0) {
            str = fw1.b;
        }
        c7665sW1A2 = C7665sW1.a(c7665sW1A, str, null, 13);
        C7324rE0 c7324rE1 = MainActivity.n0;
        z = MainActivity.o0;
        String str8 = MainActivity.r0;
        int i4 = c7665sW1A2.c;
        if (((Number) this.p.g().getValue()).intValue() > 0) {
        }
        if (!z) {
            if (z) {
                i = 2;
            } else {
                i = 2;
            }
        } else if (z) {
            i = 2;
        } else {
            i = 2;
        }
        String strP1 = AbstractC5868ln2.p0(8, c7665sW1A2.a);
        int i5 = c7665sW1A2.c;
        StringBuilder sbB2 = AbstractC2868ab2.b("room ", strP1, " ");
        sbB2.append(PU1.l(i5));
        sbB2.append(" -> ");
        if (i != 1) {
            str2 = "NAVIGATE";
        } else if (i != 2) {
            str2 = "NOTIFY";
        } else if (i != 3) {
            str2 = "null";
        } else {
            str2 = "NOTHING";
        }
        sbB2.append(str2);
        S(sbB2.toString());
        iC = AbstractC0094Ax.C(i);
        c0675Gm0 = C0675Gm0.a0;
        if (iC != 0) {
            if (iC != 1) {
                return;
            }
            c0675Gm0.W(this.a, c7665sW1A2);
        } else if (this.p.n(c7665sW1A2)) {
            c0675Gm0.W(this.a, c7665sW1A2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object U(String str, InterfaceC4174fU interfaceC4174fU) {
        C4660hH1 c4660hH1;
        C5730lH1 c5730lH1;
        SF1 sf1;
        if (interfaceC4174fU instanceof C4660hH1) {
            c4660hH1 = (C4660hH1) interfaceC4174fU;
            int i = c4660hH1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4660hH1.V = i - Integer.MIN_VALUE;
            } else {
                c4660hH1 = new C4660hH1(this, interfaceC4174fU);
            }
        } else {
            c4660hH1 = new C4660hH1(this, interfaceC4174fU);
        }
        Object objI = c4660hH1.T;
        XU xu = XU.O;
        int i2 = c4660hH1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c4660hH1.S;
                c5730lH1 = (C5730lH1) c4660hH1.R;
                Gg3.i(objI);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sf1 = (SF1) c4660hH1.R;
                Gg3.i(objI);
            }
            return sf1;
        }
        Gg3.i(objI);
        BY0 by0 = new BY0(str, 22);
        c4660hH1.R = this;
        c4660hH1.S = str;
        c4660hH1.V = 1;
        objI = i(this, 0L, by0, c4660hH1, 3);
        if (objI == xu) {
            return xu;
        }
        c5730lH1 = this;
        SF1 sf2 = (SF1) objI;
        if (!(sf2 instanceof QF1)) {
            return sf2;
        }
        C2782aG1 c2782aG1 = new C2782aG1(c5730lH1, str, 9);
        c4660hH1.R = sf2;
        c4660hH1.S = null;
        c4660hH1.V = 2;
        if (c5730lH1.y(c2782aG1, c4660hH1) == xu) {
            return xu;
        }
        sf1 = sf2;
        return sf1;
    }

    public final void V(ED0 ed0) {
        String str = ed0.g;
        if (str != null && ed0.c) {
            if (ed0.f != HD0.U) {
                return;
            }
            if (this.r.q(new C7665sW1(1, str, ed0.e, ed0.d.b))) {
                T();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, InterfaceC4174fU interfaceC4174fU) {
        ZF1 zf1;
        String strH;
        C5730lH1 c5730lH1;
        SF1 sf1;
        if (interfaceC4174fU instanceof ZF1) {
            zf1 = (ZF1) interfaceC4174fU;
            int i = zf1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                zf1.V = i - Integer.MIN_VALUE;
            } else {
                zf1 = new ZF1(this, interfaceC4174fU);
            }
        } else {
            zf1 = new ZF1(this, interfaceC4174fU);
        }
        Object objI = zf1.T;
        XU xu = XU.O;
        int i2 = zf1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                strH = zf1.S;
                c5730lH1 = (C5730lH1) zf1.R;
                Gg3.i(objI);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sf1 = (SF1) zf1.R;
                Gg3.i(objI);
            }
            return sf1;
        }
        Gg3.i(objI);
        strH = AbstractC5297jf3.h(str);
        if (strH == null) {
            return new RF1("bad_id");
        }
        C2544Yl2 c2544Yl2 = this.d;
        XI1 xi1 = ((C5998mH1) c2544Yl2.getValue()).a;
        if (strH.equals(xi1 != null ? xi1.a : null)) {
            return new RF1("self");
        }
        if (((C5998mH1) c2544Yl2.getValue()).d(strH)) {
            return new OF1("already");
        }
        BY0 by0 = new BY0(strH, 15);
        zf1.R = this;
        zf1.S = strH;
        zf1.V = 1;
        objI = i(this, 0L, by0, zf1, 3);
        if (objI == xu) {
            return xu;
        }
        c5730lH1 = this;
        SF1 sf2 = (SF1) objI;
        if (!(sf2 instanceof QF1)) {
            return sf2;
        }
        C2782aG1 c2782aG1 = new C2782aG1(c5730lH1, strH, 0);
        zf1.R = sf2;
        zf1.S = null;
        zf1.V = 2;
        if (c5730lH1.y(c2782aG1, zf1) == xu) {
            return xu;
        }
        sf1 = sf2;
        return sf1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        C3050bG1 c3050bG1;
        C5730lH1 c5730lH1;
        SF1 sf1;
        if (interfaceC4174fU instanceof C3050bG1) {
            c3050bG1 = (C3050bG1) interfaceC4174fU;
            int i = c3050bG1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3050bG1.V = i - Integer.MIN_VALUE;
            } else {
                c3050bG1 = new C3050bG1(this, interfaceC4174fU);
            }
        } else {
            c3050bG1 = new C3050bG1(this, interfaceC4174fU);
        }
        Object objI = c3050bG1.T;
        XU xu = XU.O;
        int i2 = c3050bG1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c3050bG1.S;
                c5730lH1 = (C5730lH1) c3050bG1.R;
                Gg3.i(objI);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sf1 = (SF1) c3050bG1.R;
                Gg3.i(objI);
            }
            return sf1;
        }
        Gg3.i(objI);
        F4 f4 = new F4(str, 3, z);
        c3050bG1.R = this;
        c3050bG1.S = str;
        c3050bG1.V = 1;
        objI = i(this, 0L, f4, c3050bG1, 3);
        if (objI == xu) {
            return xu;
        }
        c5730lH1 = this;
        SF1 sf2 = (SF1) objI;
        if (!(sf2 instanceof QF1) && (!(sf2 instanceof OF1) || !AbstractC2894ag3.b(((OF1) sf2).a, "not_found"))) {
            return sf2;
        }
        C2782aG1 c2782aG1 = new C2782aG1(c5730lH1, str, 1);
        c3050bG1.R = sf2;
        c3050bG1.S = null;
        c3050bG1.V = 2;
        if (c5730lH1.y(c2782aG1, c3050bG1) == xu) {
            return xu;
        }
        sf1 = sf2;
        return sf1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, boolean z, long j, InterfaceC4174fU interfaceC4174fU) {
        C3317cG1 c3317cG1;
        C5730lH1 c5730lH1;
        if (interfaceC4174fU instanceof C3317cG1) {
            c3317cG1 = (C3317cG1) interfaceC4174fU;
            int i = c3317cG1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3317cG1.W = i - Integer.MIN_VALUE;
            } else {
                c3317cG1 = new C3317cG1(this, interfaceC4174fU);
            }
        } else {
            c3317cG1 = new C3317cG1(this, interfaceC4174fU);
        }
        Object objI = c3317cG1.U;
        XU xu = XU.O;
        int i2 = c3317cG1.W;
        if (i2 == 0) {
            Gg3.i(objI);
            F4 f4 = new F4(str, 4, z);
            c3317cG1.R = this;
            c3317cG1.S = str;
            c3317cG1.T = z;
            c3317cG1.W = 1;
            objI = i(this, j, f4, c3317cG1, 1);
            if (objI == xu) {
                return xu;
            }
            c5730lH1 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SF1 sf1 = (SF1) c3317cG1.R;
                Gg3.i(objI);
                return sf1;
            }
            z = c3317cG1.T;
            str = c3317cG1.S;
            c5730lH1 = (C5730lH1) c3317cG1.R;
            Gg3.i(objI);
        }
        String str2 = str;
        boolean z2 = z;
        SF1 sf2 = (SF1) objI;
        if (sf2 instanceof QF1) {
            C7032q81 c7032q81 = new C7032q81((QF1) sf2, c5730lH1, str2, z2, 1);
            c3317cG1.R = sf2;
            c3317cG1.S = null;
            c3317cG1.W = 2;
            return c5730lH1.y(c7032q81, c3317cG1) == xu ? xu : sf2;
        }
        if (!(sf2 instanceof OF1) || !AbstractC2894ag3.b(((OF1) sf2).a, "not_found")) {
            return sf2;
        }
        C2782aG1 c2782aG1 = new C2782aG1(c5730lH1, str2, 2);
        c3317cG1.R = sf2;
        c3317cG1.S = null;
        c3317cG1.W = 3;
        return c5730lH1.y(c2782aG1, c3317cG1) == xu ? xu : sf2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, InterfaceC4174fU interfaceC4174fU) {
        C3585dG1 c3585dG1;
        if (interfaceC4174fU instanceof C3585dG1) {
            c3585dG1 = (C3585dG1) interfaceC4174fU;
            int i = c3585dG1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3585dG1.T = i - Integer.MIN_VALUE;
            } else {
                c3585dG1 = new C3585dG1(this, interfaceC4174fU);
            }
        } else {
            c3585dG1 = new C3585dG1(this, interfaceC4174fU);
        }
        Object objQ = c3585dG1.R;
        XU xu = XU.O;
        int i2 = c3585dG1.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            P();
            t("notification");
            C3852eG1 c3852eG1 = new C3852eG1(this, str, null);
            c3585dG1.T = 1;
            objQ = AbstractC6885pb3.q(9000L, c3852eG1, c3585dG1);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        SF1 sf1 = (SF1) objQ;
        return sf1 == null ? PF1.b : sf1;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x029b  */
    /* JADX WARN: Code duplicated, block: B:178:0x0385  */
    /* JADX WARN: Code duplicated, block: B:223:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:225:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:227:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:308:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v72, types: [FW1] */
    /* JADX WARN: Type inference failed for: r0v79, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r3v48, types: [Yl2] */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r4v69, types: [FW1] */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v83, types: [FW1] */
    /* JADX WARN: Type inference failed for: r4v84, types: [FW1] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40, types: [PU, fU] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void f(AbstractC3944ec3 abstractC3944ec3) {
        String str;
        boolean z;
        int i;
        FW1 fw1;
        FW1 fw2;
        BW1 bw1;
        C9213yH1 c9213yH1;
        String str2;
        FW1 fw3;
        BW1 bw2;
        String str3;
        String str4;
        String str5;
        String str6;
        String strG;
        C8945xH1 c8945xH1;
        String str7;
        Map mapH;
        Object nu1;
        String strG2;
        Object next;
        ?? r5;
        int i2;
        String strJ;
        Integer num;
        FW1 fw4;
        FW1 fw5 = (FW1) this.h.getValue();
        boolean z2 = abstractC3944ec3 instanceof EH1;
        EH1 eh1 = z2 ? (EH1) abstractC3944ec3 : null;
        if (eh1 == null || (fw4 = eh1.a) == null || (str = fw4.b) == null) {
            str = fw5 != null ? fw5.b : null;
            if (str == null) {
                str = "";
            }
        }
        LH1 lh1 = LH1.a;
        InterfaceC3977ej1 interfaceC3977ej1 = (InterfaceC3977ej1) LH1.c.get(str);
        if (z2) {
            FW1 fw1A = ((EH1) abstractC3944ec3).a;
            if (fw5 != null) {
                if (AbstractC2894ag3.b(fw5.a, fw1A.a)) {
                    boolean z3 = fw1A.t;
                    Set set = fw1A.l;
                    if (!z3) {
                        Set set2 = set;
                        if (set2.isEmpty()) {
                            set2 = fw5.l;
                        }
                        set = set2;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : fw5.u.entrySet()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Set set3 = fw5.x;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : set3) {
                        String str8 = (String) obj;
                        List list = fw1A.c;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC2894ag3.b(((C8201uW1) it.next()).c, str8)) {
                                    arrayList.add(obj);
                                    break;
                                }
                            }
                        }
                    }
                    LinkedHashSet linkedHashSetG = B52.g(fw1A.x, arrayList);
                    C5438kB1 c5438kB1 = fw1A.y;
                    if (c5438kB1 == null) {
                        c5438kB1 = fw5.y;
                        if (c5438kB1 == null) {
                            c5438kB1 = null;
                        } else if (c5438kB1.a != fw1A.f + 1) {
                            c5438kB1 = null;
                        } else if (fw1A.h != GW1.PLAYING) {
                            c5438kB1 = null;
                        }
                    }
                    Integer numValueOf = fw1A.m;
                    if (numValueOf != null) {
                        num = numValueOf;
                    } else if (c5438kB1 != null) {
                        numValueOf = Integer.valueOf(c5438kB1.c);
                        num = numValueOf;
                    } else {
                        num = null;
                    }
                    fw1A = fw1A.k ? FW1.a(fw1A, null, 0, null, null, null, false, set, num, 0, null, linkedHashMap, linkedHashSetG, c5438kB1, 7333887) : FW1.a(fw1A, null, 0, null, null, null, false, set, num, fw5.n, null, linkedHashMap, linkedHashSetG, c5438kB1, 7325695);
                }
            }
            bw1 = new BW1(fw1A, AW1.a);
            z = z2;
            fw2 = fw5;
            i = 1;
        } else {
            if (abstractC3944ec3 instanceof CH1) {
                CH1 ch1 = (CH1) abstractC3944ec3;
                C7397rW1 c7397rW1A = ch1.b;
                String str9 = ch1.c;
                if (str9 != null && c7397rW1A.g == null) {
                    c7397rW1A = C7397rW1.a(c7397rW1A, null, str9, 63);
                }
                C7397rW1 c7397rW1 = c7397rW1A;
                String str10 = ch1.a;
                if (fw5 == null) {
                    bw1 = new BW1(null, new C9005xW1(str10, c7397rW1.a, 2));
                } else {
                    String str11 = fw5.a;
                    if (AbstractC2894ag3.b(str10, str11)) {
                        int i3 = c7397rW1.a;
                        List list2 = fw5.g;
                        int i4 = fw5.f;
                        if (i3 <= i4) {
                            Iterator it2 = list2.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((C7397rW1) next).a != i3);
                            C7397rW1 c7397rW2 = (C7397rW1) next;
                            bw1 = (c7397rW2 != null && AbstractC2894ag3.b(c7397rW2.c, c7397rW1.c) && AbstractC2894ag3.b(c7397rW2.d, c7397rW1.d)) ? new BW1(fw5, C9273yW1.a) : new BW1(fw5, new C9005xW1(str11, i3, 4));
                        } else if (fw5.h != GW1.PLAYING) {
                            bw1 = new BW1(fw5, new C9005xW1(str11, i3, 3));
                        } else if (i3 != i4 + 1) {
                            bw1 = new BW1(fw5, new C9005xW1(str11, i3, 4));
                        } else {
                            String str12 = fw5.e;
                            int length = str12.length();
                            String str13 = c7397rW1.b;
                            if (length <= 0 || str13.length() <= 0 || str13.equals(str12)) {
                                if (interfaceC3977ej1 != null) {
                                    try {
                                        nu1 = Boolean.valueOf(interfaceC3977ej1.a(fw5, c7397rW1));
                                    } catch (Throwable th) {
                                        nu1 = new NU1(th);
                                    }
                                    Object obj2 = Boolean.FALSE;
                                    if (nu1 instanceof NU1) {
                                        nu1 = obj2;
                                    }
                                    if (!((Boolean) nu1).booleanValue()) {
                                        bw1 = new BW1(fw5, new C9005xW1(str11, i3, 6));
                                    }
                                }
                                if (str13.length() != 0) {
                                    str12 = str13;
                                }
                                C7397rW1 c7397rW1A2 = C7397rW1.a(c7397rW1, str12, null, 125);
                                if (str9 != null) {
                                    List list3 = fw5.c;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it3 = list3.iterator();
                                        do {
                                            if (!it3.hasNext()) {
                                                str9 = null;
                                                break;
                                            }
                                        } while (!AbstractC2894ag3.b(((C8201uW1) it3.next()).c, str9));
                                    } else {
                                        str9 = null;
                                        break;
                                    }
                                    if (str9 == null) {
                                        strG2 = Sg3.g(fw5, str12);
                                    } else {
                                        strG2 = str9;
                                    }
                                } else {
                                    strG2 = Sg3.g(fw5, str12);
                                }
                                i = 1;
                                z = z2;
                                fw3 = fw5;
                                FW1 fw1A2 = FW1.a(fw5, strG2, c7397rW1.a, AbstractC6552oM.d0(c7397rW1A2, list2), null, null, false, null, null, 0, null, null, null, null, 16777103);
                                C4513gj1 c4513gj1 = c7397rW1.f;
                                if (c4513gj1 != null) {
                                    GW1 gw1 = GW1.OVER;
                                    Integer numValueOf2 = Integer.valueOf(i3);
                                    String str14 = c4513gj1.a;
                                    String str15 = c4513gj1.b;
                                    fw1A2 = FW1.a(fw1A2, null, 0, null, gw1, str15, false, null, null, 0, new CW1(numValueOf2, str14, str15, null), null, null, null, 33504639);
                                }
                                bw2 = new BW1(fw1A2, new C8469vW1(c7397rW1A2));
                            } else {
                                bw1 = new BW1(fw5, new C9005xW1(str11, i3, 5));
                            }
                        }
                    } else {
                        bw1 = new BW1(fw5, new C9005xW1(str10, c7397rW1.a, 1));
                    }
                }
                z = z2;
                fw3 = fw5;
                i = 1;
                fw2 = fw3;
            } else {
                z = z2;
                i = 1;
                boolean z4 = abstractC3944ec3 instanceof C8945xH1;
                C9541zW1 c9541zW1 = C9541zW1.a;
                C8737wW1 c8737wW1 = C8737wW1.a;
                if (z4) {
                    if (fw5 == null || !((str7 = (c8945xH1 = (C8945xH1) abstractC3944ec3).a) == null || str7.equals(fw5.a))) {
                        bw1 = new BW1(fw5, c9541zW1);
                        fw2 = fw5;
                    } else {
                        Set set4 = fw5.l;
                        boolean z5 = c8945xH1.c;
                        String str16 = c8945xH1.b;
                        LinkedHashSet linkedHashSetH = z5 ? B52.h(set4, str16) : B52.d(set4, str16);
                        Map map = fw5.u;
                        if (z5) {
                            long j = c8945xH1.d;
                            if (j > 0) {
                                Long lValueOf = Long.valueOf(j);
                                if (map.isEmpty()) {
                                    mapH = Collections.singletonMap(str16, lValueOf);
                                } else {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                                    linkedHashMap2.put(str16, lValueOf);
                                    mapH = linkedHashMap2;
                                }
                            } else {
                                mapH = PU0.h(str16, map);
                            }
                        } else {
                            mapH = PU0.h(str16, map);
                        }
                        bw1 = new BW1(FW1.a(fw5, null, 0, null, null, null, false, linkedHashSetH, null, 0, null, mapH, null, null, 32503807), c8737wW1);
                        fw2 = fw5;
                    }
                } else if (abstractC3944ec3 instanceof DH1) {
                    if (fw5 != null) {
                        DH1 dh1 = (DH1) abstractC3944ec3;
                        if (AbstractC2894ag3.b(dh1.a, fw5.a)) {
                            int i5 = dh1.d;
                            Integer numValueOf3 = Integer.valueOf(i5);
                            String str17 = dh1.c;
                            if (str17.length() == 0) {
                                str17 = fw5.e;
                            }
                            bw1 = new BW1(FW1.a(fw5, null, 0, null, null, null, false, null, numValueOf3, 0, null, null, null, new C5438kB1(dh1.b, str17, i5), 16773119), c8737wW1);
                            fw2 = fw5;
                        }
                    }
                    fw1 = fw5;
                    bw1 = new BW1(fw1, c9541zW1);
                    fw2 = fw1;
                } else {
                    fw1 = fw5;
                    if (abstractC3944ec3 instanceof BH1) {
                        BH1 bh1 = (BH1) abstractC3944ec3;
                        if (fw1 == null || !((str4 = bh1.a) == null || str4.equals(fw1.a))) {
                            bw1 = new BW1(fw1, c9541zW1);
                        } else {
                            Set set5 = fw1.x;
                            String str18 = bh1.b;
                            if (set5.contains(str18)) {
                                bw1 = new BW1(fw1, c9541zW1);
                            } else {
                                LinkedHashSet linkedHashSetH2 = B52.h(set5, str18);
                                FW1 fw1A3 = FW1.a(fw1, null, 0, null, null, null, false, null, null, 0, null, null, linkedHashSetH2, null, 25165823);
                                String str19 = bh1.c;
                                if (str19 != null) {
                                    fw1 = fw1;
                                    if (!linkedHashSetH2.contains(str19)) {
                                        List list4 = fw1.c;
                                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                            Iterator it4 = list4.iterator();
                                            do {
                                                if (it4.hasNext()) {
                                                }
                                            } while (!AbstractC2894ag3.b(((C8201uW1) it4.next()).c, str19));
                                        }
                                    }
                                    if (str19 == null) {
                                        strG = fw1.e;
                                        str5 = str18;
                                        if (AbstractC2894ag3.b(strG, str5)) {
                                            strG = Sg3.g(fw1A3, str5);
                                        }
                                        str6 = strG;
                                    } else {
                                        str5 = str18;
                                        str6 = str19;
                                    }
                                    C5438kB1 c5438kB2 = fw1.y;
                                    bw1 = new BW1(FW1.a(fw1A3, str6, 0, null, null, null, false, null, null, 0, null, null, null, (c5438kB2 == null && (AbstractC2894ag3.b(c5438kB2.b, str5) ^ true)) ? c5438kB2 : null, 16777199), c8737wW1);
                                } else {
                                    fw1 = fw1;
                                }
                                str19 = null;
                                if (str19 == null) {
                                    strG = fw1.e;
                                    str5 = str18;
                                    if (AbstractC2894ag3.b(strG, str5)) {
                                        strG = Sg3.g(fw1A3, str5);
                                    }
                                    str6 = strG;
                                } else {
                                    str5 = str18;
                                    str6 = str19;
                                }
                                C5438kB1 c5438kB3 = fw1.y;
                                bw1 = new BW1(FW1.a(fw1A3, str6, 0, null, null, null, false, null, null, 0, null, null, null, (c5438kB3 == null && (AbstractC2894ag3.b(c5438kB3.b, str5) ^ true)) ? c5438kB3 : null, 16777199), c8737wW1);
                            }
                        }
                    } else if (abstractC3944ec3 instanceof AH1) {
                        if (fw1 == null || (!((str3 = ((AH1) abstractC3944ec3).a) == null || str3.equals(fw1.a)) || fw1.k)) {
                            fw1 = fw1;
                            bw1 = new BW1(fw1, c9541zW1);
                        } else {
                            bw1 = new BW1(FW1.a(fw1, null, 0, null, null, null, false, null, null, 3, null, null, null, null, 33546239), c8737wW1);
                            fw2 = fw1;
                        }
                    } else if (!(abstractC3944ec3 instanceof C9213yH1)) {
                        fw2 = fw1;
                        bw1 = new BW1(fw2, c9541zW1);
                    } else if (fw1 == null || !((str2 = (c9213yH1 = (C9213yH1) abstractC3944ec3).a) == null || str2.equals(fw1.a))) {
                        fw2 = fw1;
                        bw1 = new BW1(fw2, c9541zW1);
                    } else if (c9213yH1.b) {
                        fw3 = fw1;
                        bw2 = new BW1(FW1.a(fw1, null, 0, null, null, null, true, null, null, 1, null, null, null, null, 33545215), c8737wW1);
                    } else {
                        fw3 = fw1;
                        bw2 = new BW1(FW1.a(fw3, null, 0, null, null, null, false, null, null, 4, null, null, null, null, 33546239), c8737wW1);
                    }
                    fw2 = fw1;
                }
            }
            bw1 = bw2;
            fw2 = fw3;
        }
        if (!z || (fw2 != null && AbstractC2894ag3.b(fw2.a, ((EH1) abstractC3944ec3).a.a))) {
            r5 = 0;
        } else {
            C2544Yl2 c2544Yl2 = this.j;
            Q50 q50 = Q50.O;
            c2544Yl2.getClass();
            r5 = 0;
            c2544Yl2.j(null, q50);
        }
        XI1 xi1 = ((C5998mH1) this.d.getValue()).a;
        ?? r13 = xi1 != null ? xi1.a : r5;
        ?? r3 = this.h;
        ?? A = bw1.a;
        if (A == 0) {
            A = r5;
        } else if (z && r13 != 0) {
            int i6 = A.n;
            if (A.k) {
                int i7 = i;
                if (i6 != i7) {
                    A = FW1.a(A, null, 0, null, null, null, false, null, null, i7, null, null, null, null, 33546239);
                }
            } else {
                String str20 = A.s;
                if (str20 != null && (strJ = A.j(r13)) != null) {
                    int i8 = str20.equals(strJ) ? 2 : 3;
                    if (i6 != i8) {
                        A = FW1.a(A, null, 0, null, null, null, false, null, null, i8, null, null, null, null, 33546239);
                    }
                }
            }
        }
        r3.i(A);
        Qg3 qg3 = bw1.b;
        if (qg3 instanceof C9005xW1) {
            C9005xW1 c9005xW1 = (C9005xW1) qg3;
            int i9 = c9005xW1.c;
            S("room dispute " + PU1.m(i9) + " seq=" + c9005xW1.b);
            int i10 = c9005xW1.c;
            if (i10 == 1 || i10 == 2) {
                i2 = 3;
            } else {
                i2 = 3;
                AbstractC5030if3.f(this.w, r5, 0, new C9477zG1(this, new C8006tm1(qg3, 8), r5), 3);
            }
        } else {
            i2 = 3;
        }
        if (!(qg3 instanceof C9541zW1)) {
            this.l.n(new TF1((FW1) this.h.getValue(), qg3));
        }
        if ((abstractC3944ec3 instanceof BH1) && (qg3 instanceof C8737wW1)) {
            BH1 bh2 = (BH1) abstractC3944ec3;
            String str21 = bh2.b;
            String str22 = bh2.d;
            if (str22 == null) {
                str22 = "-";
            }
            FW1 fw6 = (FW1) this.h.getValue();
            ?? r4 = fw6 != null ? fw6.e : r5;
            ?? N = AbstractC0094Ax.n("room left seat=", str21, " reason=", str22, " turn=");
            N.append(r4);
            S(N.toString());
        }
        if (z) {
            ?? r0 = (FW1) this.h.getValue();
            ?? r14 = r13;
            if (r0 != 0) {
                if (r13 == 0) {
                    r14 = "";
                }
                if (r0.f(r14) && ((AbstractC6065mY0) this.n.getValue()).a()) {
                    w(new GX0(r0.a));
                }
            }
            if (r0 != 0 && r0.h == GW1.LOBBY) {
                this.r.q(new C7665sW1(r0.a, i2, r0.b));
            }
            T();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(XI1 xi1, InterfaceC4174fU interfaceC4174fU) {
        C4120fG1 c4120fG1;
        C5730lH1 c5730lH1;
        SF1 sf1;
        if (interfaceC4174fU instanceof C4120fG1) {
            c4120fG1 = (C4120fG1) interfaceC4174fU;
            int i = c4120fG1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4120fG1.V = i - Integer.MIN_VALUE;
            } else {
                c4120fG1 = new C4120fG1(this, interfaceC4174fU);
            }
        } else {
            c4120fG1 = new C4120fG1(this, interfaceC4174fU);
        }
        Object objI = c4120fG1.T;
        XU xu = XU.O;
        int i2 = c4120fG1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                xi1 = c4120fG1.S;
                c5730lH1 = (C5730lH1) c4120fG1.R;
                Gg3.i(objI);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sf1 = (SF1) c4120fG1.R;
                Gg3.i(objI);
            }
            return sf1;
        }
        Gg3.i(objI);
        FD0 fd0 = new FD0(xi1, 1);
        c4120fG1.R = this;
        c4120fG1.S = xi1;
        c4120fG1.V = 1;
        objI = i(this, 0L, fd0, c4120fG1, 3);
        if (objI == xu) {
            return xu;
        }
        c5730lH1 = this;
        SF1 sf2 = (SF1) objI;
        if (!(sf2 instanceof QF1)) {
            return sf2;
        }
        C5806la1 c5806la1 = new C5806la1(21, c5730lH1, xi1);
        c4120fG1.R = sf2;
        c4120fG1.S = null;
        c4120fG1.V = 2;
        if (c5730lH1.y(c5806la1, c4120fG1) == xu) {
            return xu;
        }
        sf1 = sf2;
        return sf1;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object h(long j, long j2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        C4388gG1 c4388gG1;
        long j3;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        C5730lH1 c5730lH1;
        C4682hN c4682hNA;
        InterfaceC4414gN interfaceC4414gN;
        C5730lH1 c5730lH2;
        long j4;
        int iIntValue;
        Object objQ;
        C5730lH1 c5730lH3;
        int i;
        SF1 sf1;
        if (interfaceC4174fU instanceof C4388gG1) {
            c4388gG1 = (C4388gG1) interfaceC4174fU;
            int i2 = c4388gG1.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4388gG1.X = i2 - Integer.MIN_VALUE;
            } else {
                c4388gG1 = new C4388gG1(this, interfaceC4174fU);
            }
        } else {
            c4388gG1 = new C4388gG1(this, interfaceC4174fU);
        }
        Object objQ2 = c4388gG1.V;
        XU xu = XU.O;
        int i3 = c4388gG1.X;
        PF1 pf1 = PF1.a;
        if (i3 != 0) {
            if (i3 == 1) {
                long j5 = c4388gG1.T;
                interfaceC0139Bi1 = (InterfaceC0139Bi0) c4388gG1.S;
                c5730lH1 = c4388gG1.R;
                Gg3.i(objQ2);
                j3 = j5;
            } else if (i3 == 2) {
                j4 = c4388gG1.T;
                interfaceC4414gN = (InterfaceC4414gN) c4388gG1.S;
                c5730lH2 = c4388gG1.R;
                Gg3.i(objQ2);
                iIntValue = ((Number) objQ2).intValue();
                if (iIntValue < 0) {
                    return pf1;
                }
                C5458kG1 c5458kG1 = new C5458kG1(interfaceC4414gN, null);
                c4388gG1.R = c5730lH2;
                c4388gG1.S = null;
                c4388gG1.U = iIntValue;
                c4388gG1.X = 3;
                objQ = AbstractC6885pb3.q(j4, c5458kG1, c4388gG1);
                if (objQ == xu) {
                    return xu;
                }
                c5730lH3 = c5730lH2;
                objQ2 = objQ;
                i = iIntValue;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c4388gG1.U;
                c5730lH3 = c4388gG1.R;
                Gg3.i(objQ2);
            }
            sf1 = (SF1) objQ2;
            if (sf1 != null) {
                return sf1;
            }
            c5730lH3.T.remove(new Integer(i));
            return PF1.b;
        }
        Gg3.i(objQ2);
        if (j2 > 0) {
            C4924iG1 c4924iG1 = new C4924iG1(this, null);
            c4388gG1.R = this;
            interfaceC0139Bi1 = interfaceC0139Bi0;
            c4388gG1.S = interfaceC0139Bi1;
            j3 = j;
            c4388gG1.T = j3;
            c4388gG1.X = 1;
            objQ2 = AbstractC6885pb3.q(j2, c4924iG1, c4388gG1);
            if (objQ2 == xu) {
                return xu;
            }
            c5730lH1 = this;
        } else {
            j3 = j;
            interfaceC0139Bi1 = interfaceC0139Bi0;
            c5730lH1 = this;
        }
        c4682hNA = Th3.a();
        QU qu = c5730lH1.u;
        C5190jG1 c5190jG1 = new C5190jG1(c5730lH1, c4682hNA, interfaceC0139Bi1, null);
        c4388gG1.R = c5730lH1;
        c4388gG1.S = c4682hNA;
        c4388gG1.T = j3;
        c4388gG1.X = 2;
        objQ2 = AbstractC5030if3.h(qu, c5190jG1, c4388gG1);
        if (objQ2 == xu) {
            return xu;
        }
        interfaceC4414gN = c4682hNA;
        c5730lH2 = c5730lH1;
        j4 = j3;
        iIntValue = ((Number) objQ2).intValue();
        if (iIntValue < 0) {
            return pf1;
        }
        C5458kG1 c5458kG2 = new C5458kG1(interfaceC4414gN, null);
        c4388gG1.R = c5730lH2;
        c4388gG1.S = null;
        c4388gG1.U = iIntValue;
        c4388gG1.X = 3;
        objQ = AbstractC6885pb3.q(j4, c5458kG2, c4388gG1);
        if (objQ == xu) {
            return xu;
        }
        c5730lH3 = c5730lH2;
        objQ2 = objQ;
        i = iIntValue;
        sf1 = (SF1) objQ2;
        if (sf1 != null) {
            return sf1;
        }
        c5730lH3.T.remove(new Integer(i));
        return PF1.b;
        if (((HF1) objQ2) == null) {
            return pf1;
        }
        c4682hNA = Th3.a();
        QU qu2 = c5730lH1.u;
        C5190jG1 c5190jG2 = new C5190jG1(c5730lH1, c4682hNA, interfaceC0139Bi1, null);
        c4388gG1.R = c5730lH1;
        c4388gG1.S = c4682hNA;
        c4388gG1.T = j3;
        c4388gG1.X = 2;
        objQ2 = AbstractC5030if3.h(qu2, c5190jG2, c4388gG1);
        if (objQ2 == xu) {
            return xu;
        }
        interfaceC4414gN = c4682hNA;
        c5730lH2 = c5730lH1;
        j4 = j3;
        iIntValue = ((Number) objQ2).intValue();
        if (iIntValue < 0) {
            return pf1;
        }
        C5458kG1 c5458kG3 = new C5458kG1(interfaceC4414gN, null);
        c4388gG1.R = c5730lH2;
        c4388gG1.S = null;
        c4388gG1.U = iIntValue;
        c4388gG1.X = 3;
        objQ = AbstractC6885pb3.q(j4, c5458kG3, c4388gG1);
        if (objQ == xu) {
            return xu;
        }
        c5730lH3 = c5730lH2;
        objQ2 = objQ;
        i = iIntValue;
        sf1 = (SF1) objQ2;
        if (sf1 != null) {
            return sf1;
        }
        c5730lH3.T.remove(new Integer(i));
        return PF1.b;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, InterfaceC4174fU interfaceC4174fU) {
        C5726lG1 c5726lG1;
        C5730lH1 c5730lH1;
        C5730lH1 c5730lH2;
        String str2;
        SF1 sf1;
        C2782aG1 c2782aG1;
        SF1 sf2;
        if (interfaceC4174fU instanceof C5726lG1) {
            c5726lG1 = (C5726lG1) interfaceC4174fU;
            int i = c5726lG1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5726lG1.V = i - Integer.MIN_VALUE;
            } else {
                c5726lG1 = new C5726lG1(this, interfaceC4174fU);
            }
        } else {
            c5726lG1 = new C5726lG1(this, interfaceC4174fU);
        }
        Object objH = c5726lG1.T;
        XU xu = XU.O;
        int i2 = c5726lG1.V;
        if (i2 == 0) {
            Gg3.i(objH);
            C5994mG1 c5994mG1 = new C5994mG1(this, str, null);
            c5726lG1.R = this;
            c5726lG1.S = str;
            c5726lG1.V = 1;
            objH = AbstractC5030if3.h(this.u, c5994mG1, c5726lG1);
            if (objH == xu) {
                return xu;
            }
            c5730lH1 = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    Gg3.i(objH);
                    return new QF1(new JSONObject());
                }
                if (i2 == 3) {
                    str2 = c5726lG1.S;
                    c5730lH2 = (C5730lH1) c5726lG1.R;
                    Gg3.i(objH);
                    sf1 = (SF1) objH;
                    if ((sf1 instanceof QF1) && (!(sf1 instanceof OF1) || !AbstractC2894ag3.b(((OF1) sf1).a, "not_found"))) {
                        return sf1;
                    }
                    c2782aG1 = new C2782aG1(c5730lH2, str2, 4);
                    c5726lG1.R = sf1;
                    c5726lG1.S = null;
                    c5726lG1.V = 4;
                    if (c5730lH2.y(c2782aG1, c5726lG1) == xu) {
                        return xu;
                    }
                    sf2 = sf1;
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sf2 = (SF1) c5726lG1.R;
                    Gg3.i(objH);
                }
                return sf2;
            }
            str = c5726lG1.S;
            C5730lH1 c5730lH3 = (C5730lH1) c5726lG1.R;
            Gg3.i(objH);
            c5730lH1 = c5730lH3;
        }
        ED0 ed0 = (ED0) objH;
        if (ed0 == null) {
            return new RF1("unknown");
        }
        String str3 = ed0.b;
        if (str3 == null) {
            C2782aG1 c2782aG2 = new C2782aG1(c5730lH1, str, 3);
            c5726lG1.R = null;
            c5726lG1.S = null;
            c5726lG1.V = 2;
            if (c5730lH1.y(c2782aG2, c5726lG1) == xu) {
                return xu;
            }
            return new QF1(new JSONObject());
        }
        BY0 by0 = new BY0(str3, 16);
        c5726lG1.R = c5730lH1;
        c5726lG1.S = str3;
        c5726lG1.V = 3;
        Object objI = i(c5730lH1, 0L, by0, c5726lG1, 3);
        if (objI == xu) {
            return xu;
        }
        c5730lH2 = c5730lH1;
        objH = objI;
        str2 = str3;
        sf1 = (SF1) objH;
        if (sf1 instanceof QF1) {
        }
        c2782aG1 = new C2782aG1(c5730lH2, str2, 4);
        c5726lG1.R = sf1;
        c5726lG1.S = null;
        c5726lG1.V = 4;
        if (c5730lH2.y(c2782aG1, c5726lG1) == xu) {
            return xu;
        }
        sf2 = sf1;
        return sf2;
    }

    public final void k() {
        AbstractC5030if3.f(this.v, null, 0, new C6262nG1(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        C6530oG1 c6530oG1;
        C5730lH1 c5730lH1;
        SF1 sf1;
        if (interfaceC4174fU instanceof C6530oG1) {
            c6530oG1 = (C6530oG1) interfaceC4174fU;
            int i = c6530oG1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6530oG1.W = i - Integer.MIN_VALUE;
            } else {
                c6530oG1 = new C6530oG1(this, interfaceC4174fU);
            }
        } else {
            c6530oG1 = new C6530oG1(this, interfaceC4174fU);
        }
        Object objI = c6530oG1.U;
        XU xu = XU.O;
        int i2 = c6530oG1.W;
        if (i2 != 0) {
            if (i2 == 1) {
                z = c6530oG1.T;
                str = c6530oG1.S;
                c5730lH1 = (C5730lH1) c6530oG1.R;
                Gg3.i(objI);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sf1 = (SF1) c6530oG1.R;
                Gg3.i(objI);
            }
            return sf1;
        }
        Gg3.i(objI);
        F4 f4 = new F4(str, 5, z);
        c6530oG1.R = this;
        c6530oG1.S = str;
        c6530oG1.T = z;
        c6530oG1.W = 1;
        objI = i(this, 0L, f4, c6530oG1, 3);
        if (objI == xu) {
            return xu;
        }
        c5730lH1 = this;
        SF1 sf2 = (SF1) objI;
        if (!(sf2 instanceof QF1)) {
            return sf2;
        }
        EU eu = new EU(c5730lH1, str, z, 10);
        c6530oG1.R = sf2;
        c6530oG1.S = null;
        c6530oG1.W = 2;
        if (c5730lH1.y(eu, c6530oG1) == xu) {
            return xu;
        }
        sf1 = sf2;
        return sf1;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, InterfaceC4174fU interfaceC4174fU) {
        C6798pG1 c6798pG1;
        C5730lH1 c5730lH1;
        C5730lH1 c5730lH2;
        SF1 sf1;
        C2782aG1 c2782aG1;
        SF1 sf2;
        if (interfaceC4174fU instanceof C6798pG1) {
            c6798pG1 = (C6798pG1) interfaceC4174fU;
            int i = c6798pG1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6798pG1.V = i - Integer.MIN_VALUE;
            } else {
                c6798pG1 = new C6798pG1(this, interfaceC4174fU);
            }
        } else {
            c6798pG1 = new C6798pG1(this, interfaceC4174fU);
        }
        Object objH = c6798pG1.T;
        XU xu = XU.O;
        int i2 = c6798pG1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c6798pG1.S;
                C5730lH1 c5730lH3 = (C5730lH1) c6798pG1.R;
                Gg3.i(objH);
                c5730lH1 = c5730lH3;
            } else if (i2 == 2) {
                str = c6798pG1.S;
                c5730lH2 = (C5730lH1) c6798pG1.R;
                Gg3.i(objH);
                sf1 = (SF1) objH;
                if (sf1 instanceof QF1) {
                    return sf1;
                }
                c2782aG1 = new C2782aG1(c5730lH2, str, 5);
                c6798pG1.R = sf1;
                c6798pG1.S = null;
                c6798pG1.V = 3;
                if (c5730lH2.y(c2782aG1, c6798pG1) == xu) {
                    return xu;
                }
                sf2 = sf1;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sf2 = (SF1) c6798pG1.R;
                Gg3.i(objH);
            }
            return sf2;
        }
        Gg3.i(objH);
        C7066qG1 c7066qG1 = new C7066qG1(this, str, null);
        c6798pG1.R = this;
        c6798pG1.S = str;
        c6798pG1.V = 1;
        objH = AbstractC5030if3.h(this.u, c7066qG1, c6798pG1);
        if (objH == xu) {
            return xu;
        }
        c5730lH1 = this;
        FW1 fw1 = (FW1) objH;
        if (fw1 != null) {
            List list = XD.a;
            if (fw1.b() && fw1.c()) {
                return new RF1("multi_random");
            }
        }
        BY0 by0 = new BY0(str, 17);
        c6798pG1.R = c5730lH1;
        c6798pG1.S = str;
        c6798pG1.V = 2;
        objH = i(c5730lH1, 0L, by0, c6798pG1, 3);
        if (objH == xu) {
            return xu;
        }
        c5730lH2 = c5730lH1;
        sf1 = (SF1) objH;
        if (sf1 instanceof QF1) {
            return sf1;
        }
        c2782aG1 = new C2782aG1(c5730lH2, str, 5);
        c6798pG1.R = sf1;
        c6798pG1.S = null;
        c6798pG1.V = 3;
        if (c5730lH2.y(c2782aG1, c6798pG1) == xu) {
            return xu;
        }
        sf2 = sf1;
        return sf2;
    }

    public final void n(String str) {
        C7098qO1 c7098qO1 = this.E;
        if (c7098qO1 == null) {
            return;
        }
        this.G++;
        this.E = null;
        this.F = false;
        try {
            c7098qO1.c(1000, AbstractC5868ln2.p0(60, str));
        } catch (Throwable unused) {
        }
        p();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    public final void o(String str) {
        Object nu1;
        Object nu2;
        int i;
        int i2;
        SD0 sd0;
        if (!this.C) {
            C2544Yl2 c2544Yl2 = this.b;
            HF1 hf1 = new HF1(1, 6, 0L, null);
            c2544Yl2.getClass();
            c2544Yl2.j(null, hf1);
            return;
        }
        if (r().s()) {
            try {
                nu1 = Boolean.valueOf(this.a.getApplicationContext().getSharedPreferences("maya_play", 0).getBoolean("invites_on", true));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.TRUE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (((Boolean) nu1).booleanValue() || this.O != 0) {
                try {
                    nu2 = Boolean.valueOf(this.a.getApplicationContext().getSharedPreferences("maya_play", 0).getBoolean("games_opened", false));
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                Object obj2 = Boolean.FALSE;
                if (nu2 instanceof NU1) {
                    nu2 = obj2;
                }
                if (!((Boolean) nu2).booleanValue() && ((C5998mH1) this.d.getValue()).b.isEmpty() && this.O == 0) {
                    i2 = 4;
                } else {
                    i = 0;
                }
            } else {
                i = 3;
            }
            if (i == 0) {
                if (this.E != null) {
                    n("not wanted: ".concat(AbstractC2951au1.o(i)));
                }
                sd0 = this.I;
                if (sd0 != null) {
                    sd0.g(null);
                }
                this.I = null;
                C2544Yl2 c2544Yl3 = this.b;
                HF1 hf2 = new HF1(i, 6, 0L, null);
                c2544Yl3.getClass();
                c2544Yl3.j(null, hf2);
            }
            int i3 = ((HF1) this.b.getValue()).a;
            if (this.E == null || i3 == 8 || i3 == 9) {
                return;
            }
            SD0 sd1 = this.I;
            if (sd1 == null || !sd1.c()) {
                if (i3 == 5 && this.U) {
                    return;
                }
                C2544Yl2 c2544Yl4 = this.b;
                HF1 hf3 = new HF1(5, 6, 0L, null);
                c2544Yl4.getClass();
                c2544Yl4.j(null, hf3);
                String str2 = this.Q;
                if (str2 != null && SystemClock.elapsedRealtime() < this.R) {
                    B(str2);
                    return;
                }
                this.U = true;
                S("session (" + str + ")");
                AbstractC5030if3.f(this.w, null, 0, new C7601sG1(this, null), 3);
                return;
            }
            return;
        }
        i2 = 2;
        i = i2;
        if (i == 0) {
            int i4 = ((HF1) this.b.getValue()).a;
            if (this.E == null) {
                return;
            } else {
                return;
            }
        }
        if (this.E != null) {
            n("not wanted: ".concat(AbstractC2951au1.o(i)));
        }
        sd0 = this.I;
        if (sd0 != null) {
            sd0.g(null);
        }
        this.I = null;
        C2544Yl2 c2544Yl5 = this.b;
        HF1 hf4 = new HF1(i, 6, 0L, null);
        c2544Yl5.getClass();
        c2544Yl5.j(null, hf4);
    }

    public final void p() {
        ConcurrentHashMap concurrentHashMap = this.T;
        List listQ0 = AbstractC6552oM.q0(concurrentHashMap.values());
        concurrentHashMap.clear();
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            ((C4682hN) ((InterfaceC4414gN) it.next())).j0(PF1.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x012d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00f7, please report this as an issue */
    public final Object q(int i, InterfaceC4174fU interfaceC4174fU, String str) {
        C8405vG1 c8405vG1;
        C5730lH1 c5730lH1;
        int i2;
        String str2;
        C5730lH1 c5730lH2;
        SF1 sf1;
        AbstractC6065mY0 abstractC6065mY0;
        AbstractC6065mY0 abstractC6065mY1;
        if (interfaceC4174fU instanceof C8405vG1) {
            c8405vG1 = (C8405vG1) interfaceC4174fU;
            int i3 = c8405vG1.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8405vG1.W = i3 - Integer.MIN_VALUE;
            } else {
                c8405vG1 = new C8405vG1(this, interfaceC4174fU);
            }
        } else {
            c8405vG1 = new C8405vG1(this, interfaceC4174fU);
        }
        Object objH = c8405vG1.U;
        XU xu = XU.O;
        int i4 = c8405vG1.W;
        if (i4 != 0) {
            if (i4 == 1) {
                Gg3.i(objH);
            }
            if (i4 == 2) {
                i = c8405vG1.T;
                str = (String) c8405vG1.S;
                C5730lH1 c5730lH3 = (C5730lH1) c8405vG1.R;
                Gg3.i(objH);
                c5730lH1 = c5730lH3;
                if (!((Boolean) objH).booleanValue()) {
                    return c5730lH1.n.getValue();
                }
                c5730lH1.getClass();
                S("queue join " + str + " size=" + i);
                C9209yG1 c9209yG1 = new C9209yG1(str, i, 0);
                c8405vG1.R = c5730lH1;
                c8405vG1.S = str;
                c8405vG1.T = i;
                c8405vG1.W = 3;
                objH = i(c5730lH1, 8000L, c9209yG1, c8405vG1, 1);
                if (objH == xu) {
                    return xu;
                }
                i2 = i;
                str2 = str;
                c5730lH2 = c5730lH1;
            } else if (i4 == 3) {
                int i5 = c8405vG1.T;
                String str3 = (String) c8405vG1.S;
                C5730lH1 c5730lH4 = (C5730lH1) c8405vG1.R;
                Gg3.i(objH);
                i2 = i5;
                str2 = str3;
                c5730lH2 = c5730lH4;
            } else if (i4 == 4) {
                sf1 = (SF1) c8405vG1.S;
                c5730lH2 = (C5730lH1) c8405vG1.R;
                Gg3.i(objH);
                abstractC6065mY0 = (AbstractC6065mY0) objH;
                if (!(sf1 instanceof QF1) && (abstractC6065mY0 instanceof C4727hY0)) {
                    c5730lH2.getClass();
                    S("queue leave after a late ok");
                    C7185qi0 c7185qi0 = new C7185qi0(c5730lH2, 5);
                    c8405vG1.R = abstractC6065mY0;
                    c8405vG1.S = null;
                    c8405vG1.W = 5;
                    if (c5730lH2.y(c7185qi0, c8405vG1) == xu) {
                        return xu;
                    }
                    abstractC6065mY1 = abstractC6065mY0;
                }
            } else {
                if (i4 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                abstractC6065mY1 = (AbstractC6065mY0) c8405vG1.R;
                Gg3.i(objH);
            }
            return abstractC6065mY1;
        }
        Gg3.i(objH);
        if (i <= 2) {
            i = 2;
        } else {
            if (!((str.equals("ludo") || str.equals("snakes")) ? AbstractC6820pM.i(2, 4) : Collections.singletonList(2)).contains(new Integer(i))) {
                i = 2;
            }
        }
        boolean zContains = LH1.b.contains(str);
        QU qu = this.u;
        if (!zContains) {
            C8673wG1 c8673wG1 = new C8673wG1(this, str, i);
            c8405vG1.W = 1;
            objH = AbstractC5030if3.h(qu, new GG1(c8673wG1, null), c8405vG1);
            return objH == xu ? xu : objH;
        }
        C8673wG1 c8673wG2 = new C8673wG1(this, i, str);
        c8405vG1.R = this;
        c8405vG1.S = str;
        c8405vG1.T = i;
        c8405vG1.W = 2;
        objH = AbstractC5030if3.h(qu, new GG1(c8673wG2, null), c8405vG1);
        if (objH == xu) {
            return xu;
        }
        c5730lH1 = this;
        if (!((Boolean) objH).booleanValue()) {
            return c5730lH1.n.getValue();
        }
        c5730lH1.getClass();
        S("queue join " + str + " size=" + i);
        C9209yG1 c9209yG2 = new C9209yG1(str, i, 0);
        c8405vG1.R = c5730lH1;
        c8405vG1.S = str;
        c8405vG1.T = i;
        c8405vG1.W = 3;
        objH = i(c5730lH1, 8000L, c9209yG2, c8405vG1, 1);
        if (objH == xu) {
            return xu;
        }
        i2 = i;
        str2 = str;
        c5730lH2 = c5730lH1;
        sf1 = (SF1) objH;
        c5730lH2.getClass();
        C8941xG1 c8941xG1 = new C8941xG1(c5730lH2, str2, s(sf1), i2, 0);
        c8405vG1.R = c5730lH2;
        c8405vG1.S = sf1;
        c8405vG1.W = 4;
        objH = AbstractC5030if3.h(c5730lH2.u, new GG1(c8941xG1, null), c8405vG1);
        if (objH == xu) {
            return xu;
        }
        abstractC6065mY0 = (AbstractC6065mY0) objH;
        return !(sf1 instanceof QF1) ? abstractC6065mY0 : abstractC6065mY0;
    }

    public final WM0 r() {
        return (WM0) this.z.getValue();
    }

    public final void t(String str) {
        AbstractC5030if3.f(this.v, null, 0, new BG1(this, str, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (defpackage.AbstractC2894ag3.b(r2.a, "room_closed") == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object u(java.lang.String r10, defpackage.InterfaceC4174fU r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.CG1
            if (r0 == 0) goto L13
            r0 = r11
            CG1 r0 = (defpackage.CG1) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            CG1 r0 = new CG1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.T
            XU r7 = defpackage.XU.O
            int r1 = r0.V
            r8 = 2
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 == r2) goto L38
            if (r1 != r8) goto L30
            java.lang.Object r10 = r0.S
            SF1 r10 = (defpackage.SF1) r10
            lH1 r0 = r0.R
            defpackage.Gg3.i(r11)
            goto L95
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L38:
            java.lang.Object r10 = r0.S
            java.lang.String r10 = (java.lang.String) r10
            lH1 r1 = r0.R
            defpackage.Gg3.i(r11)
            goto L5f
        L42:
            defpackage.Gg3.i(r11)
            BY0 r4 = new BY0
            r11 = 18
            r4.<init>(r10, r11)
            r0.R = r9
            r0.S = r10
            r0.V = r2
            r2 = 0
            r6 = 3
            r1 = r9
            r5 = r0
            java.lang.Object r11 = i(r1, r2, r4, r5, r6)
            if (r11 != r7) goto L5e
            return r7
        L5e:
            r1 = r9
        L5f:
            SF1 r11 = (defpackage.SF1) r11
            boolean r2 = r11 instanceof defpackage.QF1
            if (r2 != 0) goto L80
            boolean r2 = r11 instanceof defpackage.OF1
            if (r2 == 0) goto L97
            r2 = r11
            OF1 r2 = (defpackage.OF1) r2
            java.lang.String r3 = r2.a
            java.lang.String r4 = "not_found"
            boolean r3 = defpackage.AbstractC2894ag3.b(r3, r4)
            if (r3 != 0) goto L80
            java.lang.String r3 = "room_closed"
            java.lang.String r2 = r2.a
            boolean r2 = defpackage.AbstractC2894ag3.b(r2, r3)
            if (r2 == 0) goto L97
        L80:
            aG1 r2 = new aG1
            r3 = 6
            r2.<init>(r1, r10, r3)
            r0.R = r1
            r0.S = r11
            r0.V = r8
            java.lang.Object r10 = r1.y(r2, r0)
            if (r10 != r7) goto L93
            return r7
        L93:
            r10 = r11
            r0 = r1
        L95:
            r11 = r10
            r1 = r0
        L97:
            boolean r10 = r11 instanceof defpackage.QF1
            if (r10 == 0) goto L9e
            java.lang.String r10 = "ok"
            goto Lb5
        L9e:
            boolean r10 = r11 instanceof defpackage.OF1
            if (r10 == 0) goto La6
            r10 = r11
            OF1 r10 = (defpackage.OF1) r10
            goto La7
        La6:
            r10 = 0
        La7:
            if (r10 == 0) goto Lad
            java.lang.String r10 = r10.a
            if (r10 != 0) goto Lb5
        Lad:
            java.lang.Class r10 = r11.getClass()
            java.lang.String r10 = r10.getSimpleName()
        Lb5:
            java.lang.String r0 = "room leave "
            java.lang.String r10 = r0.concat(r10)
            r1.getClass()
            S(r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5730lH1.u(java.lang.String, fU):java.lang.Object");
    }

    public final void v() {
        Object nu1;
        Context context = this.a;
        try {
            nu1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_play", 0).getBoolean("games_opened", false));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (!((Boolean) nu1).booleanValue()) {
            try {
                context.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putBoolean("games_opened", true).apply();
            } catch (Throwable unused) {
            }
        }
        t("games opened");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x019f  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:121:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:132:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:133:0x0203  */
    /* JADX WARN: Code duplicated, block: B:135:0x0207  */
    /* JADX WARN: Code duplicated, block: B:136:0x0212  */
    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:145:0x022e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0234  */
    /* JADX WARN: Code duplicated, block: B:149:0x023f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0243  */
    /* JADX WARN: Code duplicated, block: B:154:0x0249  */
    /* JADX WARN: Code duplicated, block: B:156:0x0254  */
    /* JADX WARN: Code duplicated, block: B:158:0x0258  */
    /* JADX WARN: Code duplicated, block: B:160:0x0263  */
    /* JADX WARN: Code duplicated, block: B:168:0x0291  */
    /* JADX WARN: Code duplicated, block: B:170:0x029b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0048  */
    /* JADX WARN: Code duplicated, block: B:191:0x02f0 A[PHI: r5
  0x02f0: PHI (r5v12 mY0) = (r5v0 mY0), (r5v0 mY0), (r5v0 mY0), (r5v14 mY0) binds: [B:208:0x032e, B:203:0x031f, B:190:0x02ee, B:117:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x009f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00de  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:72:0x0108  */
    /* JADX WARN: Code duplicated, block: B:75:0x0112  */
    /* JADX WARN: Code duplicated, block: B:77:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x011f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0136  */
    /* JADX WARN: Code duplicated, block: B:88:0x013f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0145  */
    /* JADX WARN: Code duplicated, block: B:91:0x014c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0157  */
    /* JADX WARN: Code duplicated, block: B:94:0x0160  */
    /* JADX WARN: Code duplicated, block: B:95:0x016b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0172  */
    /* JADX WARN: Code duplicated, block: B:99:0x017b  */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02d3, code lost:
    
        if (r1.intValue() == defpackage.UN1.d(r3)) goto L185;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:70:0x0103. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.AbstractC6065mY0 w(defpackage.AbstractC1743Qt1 r19) {
        /*
            Method dump skipped, instruction units count: 848
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5730lH1.w(Qt1):mY0");
    }

    public final void x(AbstractC3944ec3 abstractC3944ec3) {
        C5998mH1 c5998mH1F;
        String str;
        C5998mH1 c5998mH1A;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = abstractC3944ec3 instanceof C7070qH1;
        C0675Gm0 c0675Gm0 = C0675Gm0.a0;
        if (z) {
            C7070qH1 c7070qH1 = (C7070qH1) abstractC3944ec3;
            if (((C5998mH1) this.d.getValue()).c(c7070qH1.a.a)) {
                return;
            }
            C5998mH1 c5998mH1 = (C5998mH1) this.d.getValue();
            XI1 xi1 = c7070qH1.a;
            String str2 = xi1.a;
            if (c5998mH1.d(str2)) {
                c5998mH1A = c5998mH1;
            } else {
                List list = c5998mH1.c;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            C5042ii0 c5042ii0 = (C5042ii0) it.next();
                            if (AbstractC2894ag3.b(c5042ii0.a, str2) && !c5042ii0.c) {
                                c5998mH1A = c5998mH1;
                            }
                        }
                    }
                }
                c5998mH1A = C5998mH1.a(c5998mH1, null, null, AbstractC6552oM.d0(new C5042ii0(str2, xi1.b, false), list), null, null, 27);
            }
            M(c5998mH1A, false);
            if (this.d.getValue() != c5998mH1) {
                Context context = this.a;
                XI1 xi2 = c7070qH1.a;
                C0675Gm0.B(context);
                String str3 = xi2.a;
                int iHashCode = (str3.hashCode() & 1048575) + 61200000;
                String str4 = xi2.b;
                if (AbstractC8011tn2.o(str4)) {
                    str4 = str3;
                }
                String strH = AbstractC8765wc3.h(context, R.string.system_play_request_text, str4, str3);
                C0892Io1 c0892Io1 = new C0892Io1(context, "maya_play");
                c0892Io1.B.icon = R.drawable.ic_stat_maya;
                c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(context, R.string.system_play_request_title, new Object[0]));
                c0892Io1.f = C0892Io1.c(strH);
                C0684Go1 c0684Go1 = new C0684Go1();
                c0684Go1.P = C0892Io1.c(strH);
                c0892Io1.e(c0684Go1);
                c0892Io1.d(16, true);
                c0892Io1.g = C0675Gm0.O(c0675Gm0, context, iHashCode, "play_friends");
                AbstractC3672db3.e(context, c0892Io1, "maya_play");
                Notification notificationB = c0892Io1.b();
                try {
                    NotificationManager notificationManagerN = C0675Gm0.N(context);
                    if (notificationManagerN != null) {
                        notificationManagerN.notify(iHashCode, notificationB);
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            return;
        }
        if (abstractC3944ec3 instanceof C6534oH1) {
            C5998mH1 c5998mH2 = (C5998mH1) this.d.getValue();
            C3971ei0 c3971ei0 = ((C6534oH1) abstractC3944ec3).a;
            ArrayList arrayList = new ArrayList();
            Iterator it2 = c5998mH2.b.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                str = c3971ei0.a;
                if (!zHasNext) {
                    break;
                }
                Object next = it2.next();
                if (!AbstractC2894ag3.b(((C3971ei0) next).a, str)) {
                    arrayList.add(next);
                }
            }
            List listL0 = AbstractC6552oM.l0(AbstractC6552oM.d0(c3971ei0, arrayList), 250);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : c5998mH2.c) {
                if (!AbstractC2894ag3.b(((C5042ii0) obj).a, str)) {
                    arrayList2.add(obj);
                }
            }
            M(C5998mH1.a(c5998mH2, null, listL0, arrayList2, null, null, 25), false);
            return;
        }
        if (abstractC3944ec3 instanceof C6802pH1) {
            C5998mH1 c5998mH3 = (C5998mH1) this.d.getValue();
            String str5 = ((C6802pH1) abstractC3944ec3).a;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : c5998mH3.b) {
                if (!AbstractC2894ag3.b(((C3971ei0) obj2).a, str5)) {
                    arrayList3.add(obj2);
                }
            }
            M(C5998mH1.a(c5998mH3, null, arrayList3, null, null, null, 29), false);
            return;
        }
        if (abstractC3944ec3 instanceof C7873tH1) {
            C5998mH1 c5998mH4 = (C5998mH1) this.d.getValue();
            C7873tH1 c7873tH1 = (C7873tH1) abstractC3944ec3;
            String str6 = c7873tH1.a;
            EnumC8689wK1 enumC8689wK1 = c7873tH1.b;
            long j = c7873tH1.c;
            List<C3971ei0> list2 = c5998mH4.b;
            ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(list2, 10));
            for (C3971ei0 c3971ei1 : list2) {
                if (AbstractC2894ag3.b(c3971ei1.a, str6)) {
                    c3971ei1 = new C3971ei0(c3971ei1.a, c3971ei1.b, enumC8689wK1, Math.max(c3971ei1.d, j));
                }
                arrayList4.add(c3971ei1);
            }
            M(C5998mH1.a(c5998mH4, null, arrayList4, null, null, null, 29), true);
            return;
        }
        if (abstractC3944ec3 instanceof C6266nH1) {
            E00 e00 = ((C6266nH1) abstractC3944ec3).a;
            C5998mH1 c5998mH5 = (C5998mH1) this.d.getValue();
            if (c5998mH5.c(e00.a) || (c5998mH1F = AbstractC3409cc3.f(c5998mH5, e00)) == c5998mH5) {
                return;
            }
            if (AbstractC2894ag3.b(this.t, e00.a)) {
                M(AbstractC3409cc3.d(c5998mH1F, e00.a), false);
                if (e00.e > 0) {
                    AbstractC5030if3.f(this.w, null, 0, new C9477zG1(this, new C8006tm1(e00, 9), null), 3);
                    return;
                }
                return;
            }
            M(c5998mH1F, false);
            C3971ei0 c3971ei0B = c5998mH1F.b(e00.a);
            XI1 xi3 = c3971ei0B != null ? new XI1(c3971ei0B.a, c3971ei0B.b) : new XI1(e00.a, "");
            Context context2 = this.a;
            String str7 = e00.c;
            F00 f00 = (F00) c5998mH1F.e.get(e00.a);
            c0675Gm0.V(context2, xi3, str7, f00 != null ? f00.c : 1);
            return;
        }
        if (abstractC3944ec3 instanceof C7337rH1) {
            C7337rH1 c7337rH1 = (C7337rH1) abstractC3944ec3;
            if (((C5998mH1) this.d.getValue()).c(c7337rH1.a.b.a)) {
                return;
            }
            ED0 ed0C = this.y.c(c7337rH1.a.a);
            this.y.d(c7337rH1.a, jElapsedRealtime);
            C();
            if (ed0C == null) {
                c0675Gm0.U(this.a, c7337rH1.a);
                return;
            }
            return;
        }
        if (abstractC3944ec3 instanceof C7605sH1) {
            C7605sH1 c7605sH1 = (C7605sH1) abstractC3944ec3;
            ED0 ed0C2 = this.y.c(c7605sH1.a);
            ED0 ed0E = this.y.e(c7605sH1.a, jElapsedRealtime, c7605sH1.b, c7605sH1.c);
            if (ed0E != null && !ed0E.c && ed0E.f.P) {
                Context context3 = this.a;
                String str8 = c7605sH1.a;
                try {
                    Object systemService = context3.getSystemService("notification");
                    NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((str8.hashCode() & 1048575) + 61100000);
                    }
                } catch (Throwable unused2) {
                }
            }
            C();
            if (ed0E == null || !ed0E.c) {
                return;
            }
            if (ed0C2 == null || !ed0C2.f.P) {
                V(ed0E);
                return;
            }
            return;
        }
        if (abstractC3944ec3 instanceof C8409vH1) {
            C8409vH1 c8409vH1 = (C8409vH1) abstractC3944ec3;
            w(new HX0(c8409vH1.a, c8409vH1.b, c8409vH1.c, c8409vH1.d));
            return;
        }
        if (abstractC3944ec3 instanceof C8141uH1) {
            C8141uH1 c8141uH1 = (C8141uH1) abstractC3944ec3;
            S("queue matched " + c8141uH1.a);
            w(new FX0(c8141uH1.a, c8141uH1.b));
            if (this.r.q(new C7665sW1(c8141uH1.b, 2, c8141uH1.a))) {
                T();
                return;
            }
            return;
        }
        if (abstractC3944ec3 instanceof C8677wH1) {
            C8677wH1 c8677wH1 = (C8677wH1) abstractC3944ec3;
            S("queue timeout " + c8677wH1.a);
            w(new IX0(c8677wH1.a, c8677wH1.b));
            return;
        }
        if (!(abstractC3944ec3 instanceof C9481zH1)) {
            f(abstractC3944ec3);
            return;
        }
        FW1 fw1 = (FW1) this.h.getValue();
        if (fw1 != null) {
            C9481zH1 c9481zH1 = (C9481zH1) abstractC3944ec3;
            if (AbstractC2894ag3.b(fw1.a, c9481zH1.a.a)) {
                C2544Yl2 c2544Yl2 = this.j;
                List listM0 = AbstractC6552oM.m0(100, AbstractC6552oM.d0(c9481zH1.a, (Collection) c2544Yl2.getValue()));
                c2544Yl2.getClass();
                c2544Yl2.j(null, listM0);
            }
        }
        this.l.n(new TF1(fw1, C8737wW1.a));
    }

    public final Object y(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        Object objH = AbstractC5030if3.h(this.u, new FG1(interfaceC0035Ai0, null), interfaceC4174fU);
        return objH == XU.O ? objH : UG2.a;
    }

    public final void z(String str) {
        this.t = str;
        try {
            Object systemService = this.a.getSystemService("notification");
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            if (notificationManager != null) {
                notificationManager.cancel((str.hashCode() & 1048575) + 61300000);
            }
        } catch (Throwable unused) {
        }
        AbstractC5030if3.f(this.v, null, 0, new HG1(this, str, null), 3);
    }
}

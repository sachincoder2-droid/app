package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class US0 {
    public static volatile boolean d;
    public static volatile Context e;
    public static final C2544Yl2 g;
    public static final ZN1 h;
    public static final C2544Yl2 i;
    public static final ZN1 j;
    public static final C8471vX k;
    public static C2020Tk2 l;
    public static volatile long m;
    public static final Set n;
    public static C6045mT0 o;
    public static long p;
    public static int q;
    public static final List r;
    public static final US0 a = new US0();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static final C0772Hk1 c = AbstractC9162y53.a();
    public static final XW2 f = AbstractC9048xf3.b(System.nanoTime());

    static {
        C2544Yl2 c2544Yl2A = U63.a(null);
        g = c2544Yl2A;
        h = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(new FS0(false, false, 0, -1, "", 0L, null, 0L));
        i = c2544Yl2A2;
        j = new ZN1(c2544Yl2A2);
        k = new C8471vX();
        n = Collections.synchronizedSet(new HashSet());
        r = AbstractC6820pM.i("ludo_roll", "ludo_move", "ludo_status", "ludo_play_for_me");
    }

    public static final void a(TF1 tf1) {
        XI1 xi1;
        String str;
        String str2;
        String str3;
        String strE;
        Integer num;
        US0 us0 = a;
        C5730lH1 c5730lH1D = d();
        if (c5730lH1D == null || (xi1 = ((C5998mH1) c5730lH1D.e.O.getValue()).a) == null || (str = xi1.a) == null) {
            return;
        }
        FW1 fw1 = tf1.b;
        C8720wS0 c8720wS0 = null;
        if (fw1 == null || !AbstractC2894ag3.b(fw1.b, "ludo")) {
            o = null;
            return;
        }
        C6045mT0 c6045mT0D = AbstractC0834Ia.d(fw1, str);
        C6045mT0 c6045mT0 = o;
        if (c6045mT0 == null || !AbstractC2894ag3.b(c6045mT0.a, c6045mT0D.a)) {
            c6045mT0 = null;
        }
        if (c6045mT0 == null) {
            k.b();
            q = 0;
            if (c6045mT0D.c()) {
                c(true);
            }
        } else if (!c6045mT0.c() && c6045mT0D.c()) {
            c(true);
        }
        if (c6045mT0 != null && (num = c6045mT0D.s) != null && !num.equals(c6045mT0.s) && c6045mT0D.c() && c6045mT0D.h.c != c6045mT0D.d) {
            C2544Yl2 c2544Yl2 = i;
            c2544Yl2.j(null, FS0.a((FS0) c2544Yl2.getValue(), false, false, 0, 0, null, ((FS0) c2544Yl2.getValue()).f + 1, null, 0L, 223));
        }
        Qg3 qg3 = tf1.a;
        String str4 = "";
        if (qg3 instanceof C8469vW1) {
            C8469vW1 c8469vW1 = (C8469vW1) qg3;
            boolean zRemove = n.remove(AbstractC6494o8.k(fw1.a, c8469vW1.a.a, "#"));
            C4707hT0 c4707hT0 = (C4707hT0) AbstractC6552oM.S(c6045mT0D.i);
            if (c4707hT0 != null) {
                if (c4707hT0.b != c8469vW1.a.a) {
                    c4707hT0 = null;
                }
                if (c4707hT0 != null) {
                    c8720wS0 = c4707hT0.a;
                }
            }
            if (c8720wS0 != null) {
                if (c8720wS0.a != c6045mT0D.d) {
                    try {
                        C9203yF c9203yF = C9203yF.a;
                        InterfaceC0035Ai0 interfaceC0035Ai0 = C9203yF.y;
                        if (interfaceC0035Ai0 != null) {
                            interfaceC0035Ai0.a();
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (c8720wS0.a == c6045mT0D.d) {
                    q = c8720wS0.b.c ? q + 1 : 0;
                }
                if (!zRemove) {
                    String strJ = AbstractC4986iW.j(c8720wS0, c6045mT0D.h, c6045mT0D.d(), c6045mT0D.d, q);
                    if (strJ != null) {
                        if (c8469vW1.a.e && c8720wS0.a == c6045mT0D.d) {
                            str4 = "(Ye chaal tumne Boss ki jagah chali.) ";
                        }
                        us0.o(str4.concat(strJ), c6045mT0D.h.e());
                    }
                }
            }
            if (c6045mT0D.c()) {
                c(false);
            }
        } else {
            if (qg3 instanceof AW1 ? true : qg3 instanceof C8737wW1) {
                if (c6045mT0 != null && c6045mT0.c() && !c6045mT0D.c() && c6045mT0D.l != null) {
                    C7397rW1 c7397rW1 = (C7397rW1) AbstractC6552oM.S(fw1.g);
                    if (!((c7397rW1 != null ? c7397rW1.f : null) != null)) {
                        C8201uW1 c8201uW1 = c6045mT0D.f;
                        String str5 = c8201uW1 != null ? c8201uW1.b : null;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String strG = AbstractC4986iW.g(str5);
                        C5777lT0 c5777lT0 = c6045mT0D.l;
                        int i2 = c5777lT0 != null ? c5777lT0.a : 0;
                        int i3 = i2 == 0 ? -1 : GS0.a[AbstractC0094Ax.C(i2)];
                        if (i3 == 1) {
                            str2 = "Game khatam: Boss jeet gaye (";
                            str3 = " ne chhod di ya resign kiya). Badhai do.";
                        } else if (i3 != 2) {
                            if (i3 != 3) {
                                strE = "Game khatam.";
                            } else {
                                strG = c5777lT0 != null ? c5777lT0.b : null;
                                if (strG == null) {
                                    strG = "";
                                }
                                str2 = "Game beech me ruk gayi (";
                                str3 = "), koi jeeta nahi.";
                            }
                            us0.o(strE, true);
                        } else {
                            str2 = "Game khatam: Boss ne chhod di, ";
                            str3 = " jeete. Halke se hausla do.";
                        }
                        strE = AbstractC6079mb1.e(str2, strG, str3);
                        us0.o(strE, true);
                    }
                }
                if ((tf1.a instanceof C8737wW1) && c6045mT0 != null && c6045mT0D.c() && !c6045mT0D.b()) {
                    Iterator it = AbstractC6552oM.j0(B52.d(B52.e(c6045mT0D.u, c6045mT0.u), Integer.valueOf(c6045mT0D.d))).iterator();
                    while (it.hasNext()) {
                        C8201uW1 c8201uW2 = (C8201uW1) AbstractC6552oM.L(((Number) it.next()).intValue(), c6045mT0D.g);
                        String str6 = c8201uW2 != null ? c8201uW2.b : null;
                        if (str6 == null) {
                            str6 = "";
                        }
                        us0.o(AbstractC5040ih3.c(str6).concat(" game chhod ke chala gaya: ab uski baari nahi aayegi, uski gotiyan board pe waise hi rahengi, baaki khiladi khelte rahenge."), false);
                    }
                }
            }
        }
        o = c6045mT0D;
    }

    public static boolean b() {
        C6045mT0 c6045mT0 = (C6045mT0) g.getValue();
        return (c6045mT0 == null || !c6045mT0.c() || c6045mT0.b()) ? false : true;
    }

    public static void c(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - p >= 60000) {
            p = jCurrentTimeMillis;
            try {
                C7051qC2 c7051qC2 = C7051qC2.a;
                C7051qC2.a(r);
            } catch (Throwable unused) {
            }
        }
    }

    public static C5730lH1 d() {
        Context context = e;
        if (context != null) {
            return C5730lH1.Y.k(context);
        }
        return null;
    }

    public static AS0 e(AbstractC7188qi3 abstractC7188qi3) {
        C2544Yl2 c2544Yl2 = i;
        FS0 fs0A = FS0.a((FS0) c2544Yl2.getValue(), false, false, 0, 0, null, 0L, abstractC7188qi3, System.currentTimeMillis(), 63);
        c2544Yl2.getClass();
        c2544Yl2.j(null, fs0A);
        return new AS0(abstractC7188qi3, 0, (List) null, 14);
    }

    public static int i() {
        FS0 fs0 = (FS0) i.getValue();
        C6045mT0 c6045mT0 = (C6045mT0) g.getValue();
        if (c6045mT0 == null) {
            return 0;
        }
        if (fs0.c != 0 && AbstractC2894ag3.b(fs0.e, c6045mT0.a)) {
            if (fs0.d == c6045mT0.t + 1) {
                return fs0.c;
            }
        }
        return c6045mT0.x;
    }

    public static Object l(String str, InterfaceC4174fU interfaceC4174fU) {
        C5730lH1 c5730lH1D = d();
        if (c5730lH1D == null) {
            return PF1.a;
        }
        FW1 fw1 = (FW1) c5730lH1D.i.O.getValue();
        return fw1 == null ? new OF1("room_closed") : c5730lH1D.K(str, fw1.a, interfaceC4174fU);
    }

    public static void p(String str) {
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("PLAY ludo " + str);
        } catch (Throwable unused) {
        }
    }

    public final void f(Context context) {
        if (d) {
            return;
        }
        synchronized (this) {
            if (d) {
                return;
            }
            d = true;
            e = context.getApplicationContext();
            LH1.a.a("ludo", C4634hB.d);
            C5730lH1 c5730lH1K = C5730lH1.Y.k(context.getApplicationContext());
            C3639dU c3639dU = b;
            AbstractC5030if3.f(c3639dU, null, 0, new JS0(c5730lH1K, null), 3);
            AbstractC5030if3.f(c3639dU, null, 0, new KS0(c5730lH1K, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(int i2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        LS0 ls0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        boolean z;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        int i3;
        AS0 as0E;
        if (interfaceC4174fU instanceof LS0) {
            ls0 = (LS0) interfaceC4174fU;
            int i4 = ls0.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ls0.W = i4 - Integer.MIN_VALUE;
            } else {
                ls0 = new LS0(this, interfaceC4174fU);
            }
        } else {
            ls0 = new LS0(this, interfaceC4174fU);
        }
        Object objM = ls0.U;
        XU xu = XU.O;
        int i5 = ls0.W;
        try {
            if (i5 == 0) {
                Gg3.i(objM);
                C0772Hk1 c0772Hk1 = c;
                ls0.T = c0772Hk1;
                ls0.R = i2;
                ls0.S = false;
                ls0.W = 1;
                if (c0772Hk1.d(ls0, null) == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
                z = false;
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = ls0.R;
                    interfaceC0460Ek2 = ls0.T;
                    try {
                        Gg3.i(objM);
                        as0E = AS0.a((AS0) objM, i3, null, 13);
                        interfaceC0460Ek1 = interfaceC0460Ek2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return as0E;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                boolean z2 = ls0.S;
                int i6 = ls0.R;
                interfaceC0460Ek1 = ls0.T;
                Gg3.i(objM);
                z = z2;
                i2 = i6;
            }
            US0 us0 = a;
            int i7 = i();
            if (i7 == 0) {
                as0E = e(new C9256yS0(5));
            } else {
                C8184uS0 c8184uS0 = new C8184uS0(i7, i2, false);
                ls0.T = interfaceC0460Ek1;
                ls0.R = i7;
                ls0.W = 2;
                objM = us0.m(c8184uS0, false, z, ls0);
                if (objM == xu) {
                    return xu;
                }
                interfaceC0460Ek2 = interfaceC0460Ek1;
                i3 = i7;
                as0E = AS0.a((AS0) objM, i3, null, 13);
                interfaceC0460Ek1 = interfaceC0460Ek2;
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return as0E;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0101 A[Catch: all -> 0x0051, TryCatch #1 {all -> 0x0051, blocks: (B:21:0x004c, B:56:0x00d9, B:58:0x00df, B:61:0x00e9, B:65:0x00f5, B:67:0x0101, B:68:0x010b, B:70:0x0113, B:71:0x011e), top: B:82:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:68:0x010b A[Catch: all -> 0x0051, TryCatch #1 {all -> 0x0051, blocks: (B:21:0x004c, B:56:0x00d9, B:58:0x00df, B:61:0x00e9, B:65:0x00f5, B:67:0x0101, B:68:0x010b, B:70:0x0113, B:71:0x011e), top: B:82:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0113 A[Catch: all -> 0x0051, TryCatch #1 {all -> 0x0051, blocks: (B:21:0x004c, B:56:0x00d9, B:58:0x00df, B:61:0x00e9, B:65:0x00f5, B:67:0x0101, B:68:0x010b, B:70:0x0113, B:71:0x011e), top: B:82:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:71:0x011e A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:21:0x004c, B:56:0x00d9, B:58:0x00df, B:61:0x00e9, B:65:0x00f5, B:67:0x0101, B:68:0x010b, B:70:0x0113, B:71:0x011e), top: B:82:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0134 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(boolean z, InterfaceC4174fU interfaceC4174fU) {
        MS0 ms0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C5730lH1 c5730lH1D;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        boolean z2;
        int i2;
        InterfaceC0460Ek1 interfaceC0460Ek4;
        AS0 as0E;
        InterfaceC0460Ek1 interfaceC0460Ek5;
        InterfaceC0460Ek1 interfaceC0460Ek6;
        FW1 fw1;
        C5509kT0 c5509kT0D;
        C5509kT0 c5509kT0;
        AS0 as0;
        if (interfaceC4174fU instanceof MS0) {
            ms0 = (MS0) interfaceC4174fU;
            int i3 = ms0.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ms0.X = i3 - Integer.MIN_VALUE;
            } else {
                ms0 = new MS0(this, interfaceC4174fU);
            }
        } else {
            ms0 = new MS0(this, interfaceC4174fU);
        }
        Object objM = ms0.V;
        XU xu = XU.O;
        int i4 = ms0.X;
        US0 us0 = a;
        try {
            if (i4 == 0) {
                Gg3.i(objM);
                C0772Hk1 c0772Hk1 = c;
                ms0.S = c0772Hk1;
                ms0.R = z;
                ms0.X = 1;
                Object objD = c0772Hk1.d(ms0, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i2 = ms0.U;
                        c5509kT0 = (C5509kT0) ms0.T;
                        interfaceC0460Ek2 = ms0.S;
                        try {
                            Gg3.i(objM);
                            interfaceC0460Ek2 = interfaceC0460Ek2;
                            as0E = AS0.a((AS0) objM, i2, c5509kT0.a.h(i2), 9);
                            interfaceC0460Ek6 = interfaceC0460Ek2;
                            ((C0772Hk1) interfaceC0460Ek6).f(null);
                            return as0E;
                        } catch (Throwable th) {
                            th = th;
                            ((C0772Hk1) interfaceC0460Ek2).f(null);
                            throw th;
                        }
                    }
                    z = ms0.R;
                    c5730lH1D = (C5730lH1) ms0.T;
                    InterfaceC0460Ek1 interfaceC0460Ek7 = ms0.S;
                    try {
                        Gg3.i(objM);
                        interfaceC0460Ek4 = interfaceC0460Ek7;
                        as0 = (AS0) objM;
                        if (as0.a == null || (!as0.d.isEmpty())) {
                            as0E = as0;
                            interfaceC0460Ek5 = interfaceC0460Ek4;
                        } else {
                            int i5 = as0.b;
                            z2 = z;
                            i2 = i5;
                            interfaceC0460Ek3 = interfaceC0460Ek4;
                            fw1 = (FW1) c5730lH1D.i.O.getValue();
                            if (fw1 == null) {
                                as0E = e(new C9256yS0(1));
                                interfaceC0460Ek5 = interfaceC0460Ek3;
                            } else {
                                c5509kT0D = Ji3.d(fw1);
                                if (c5509kT0D.b) {
                                    C8184uS0 c8184uS0C = AbstractC6652oi3.c(c5509kT0D.a, i2, f);
                                    ms0.S = interfaceC0460Ek3;
                                    ms0.T = c5509kT0D;
                                    ms0.U = i2;
                                    ms0.X = 3;
                                    objM = us0.m(c8184uS0C, true, z2, ms0);
                                    if (objM == xu) {
                                        return xu;
                                    }
                                    c5509kT0 = c5509kT0D;
                                    interfaceC0460Ek2 = interfaceC0460Ek3;
                                    as0E = AS0.a((AS0) objM, i2, c5509kT0.a.h(i2), 9);
                                    interfaceC0460Ek6 = interfaceC0460Ek2;
                                    ((C0772Hk1) interfaceC0460Ek6).f(null);
                                    return as0E;
                                }
                                as0E = e(new C9256yS0(7));
                                interfaceC0460Ek5 = interfaceC0460Ek3;
                            }
                        }
                        interfaceC0460Ek6 = interfaceC0460Ek5;
                        ((C0772Hk1) interfaceC0460Ek6).f(null);
                        return as0E;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC0460Ek2 = interfaceC0460Ek7;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                z = ms0.R;
                InterfaceC0460Ek1 interfaceC0460Ek8 = ms0.S;
                Gg3.i(objM);
                interfaceC0460Ek1 = interfaceC0460Ek8;
            }
            c5730lH1D = d();
            if (c5730lH1D == null) {
                as0E = e(C8988xS0.c);
                interfaceC0460Ek6 = interfaceC0460Ek1;
            } else {
                XI1 xi1 = ((C5998mH1) c5730lH1D.e.O.getValue()).a;
                String str = xi1 != null ? xi1.a : null;
                if (str == null) {
                    str = "";
                }
                FW1 fw2 = (FW1) c5730lH1D.i.O.getValue();
                int iB = Ji3.b(fw2, str);
                if (iB == 0) {
                    iB = fw2.d() ? 8 : 0;
                }
                if (iB != 0) {
                    as0E = e(new C9256yS0(iB));
                    interfaceC0460Ek6 = interfaceC0460Ek1;
                } else {
                    int i6 = i();
                    if (i6 == 0) {
                        ms0.S = interfaceC0460Ek1;
                        ms0.T = c5730lH1D;
                        ms0.R = z;
                        ms0.X = 2;
                        Object objK = us0.k(z, true, ms0);
                        if (objK == xu) {
                            return xu;
                        }
                        interfaceC0460Ek4 = interfaceC0460Ek1;
                        objM = objK;
                        as0 = (AS0) objM;
                        if (as0.a == null) {
                        }
                        as0E = as0;
                        interfaceC0460Ek5 = interfaceC0460Ek4;
                        interfaceC0460Ek6 = interfaceC0460Ek5;
                    } else {
                        interfaceC0460Ek3 = interfaceC0460Ek1;
                        z2 = z;
                        i2 = i6;
                    }
                    fw1 = (FW1) c5730lH1D.i.O.getValue();
                    if (fw1 == null) {
                        as0E = e(new C9256yS0(1));
                        interfaceC0460Ek5 = interfaceC0460Ek3;
                    } else {
                        c5509kT0D = Ji3.d(fw1);
                        if (c5509kT0D.b) {
                            as0E = e(new C9256yS0(7));
                            interfaceC0460Ek5 = interfaceC0460Ek3;
                        } else {
                            C8184uS0 c8184uS0C2 = AbstractC6652oi3.c(c5509kT0D.a, i2, f);
                            ms0.S = interfaceC0460Ek3;
                            ms0.T = c5509kT0D;
                            ms0.U = i2;
                            ms0.X = 3;
                            objM = us0.m(c8184uS0C2, true, z2, ms0);
                            if (objM == xu) {
                                return xu;
                            }
                            c5509kT0 = c5509kT0D;
                            interfaceC0460Ek2 = interfaceC0460Ek3;
                            as0E = AS0.a((AS0) objM, i2, c5509kT0.a.h(i2), 9);
                            interfaceC0460Ek6 = interfaceC0460Ek2;
                        }
                    }
                    interfaceC0460Ek6 = interfaceC0460Ek5;
                }
            }
            ((C0772Hk1) interfaceC0460Ek6).f(null);
            return as0E;
        } catch (Throwable th3) {
            th = th3;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(boolean z, InterfaceC4174fU interfaceC4174fU) {
        NS0 ns0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof NS0) {
            ns0 = (NS0) interfaceC4174fU;
            int i2 = ns0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ns0.V = i2 - Integer.MIN_VALUE;
            } else {
                ns0 = new NS0(this, interfaceC4174fU);
            }
        } else {
            ns0 = new NS0(this, interfaceC4174fU);
        }
        Object obj = ns0.T;
        XU xu = XU.O;
        int i3 = ns0.V;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                ns0.S = c0772Hk1;
                ns0.R = z;
                ns0.V = 1;
                Object objD = c0772Hk1.d(ns0, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = ns0.S;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        AS0 as0 = (AS0) obj;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return as0;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                z = ns0.R;
                InterfaceC0460Ek1 interfaceC0460Ek3 = ns0.S;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek3;
            }
            US0 us0 = a;
            ns0.S = interfaceC0460Ek1;
            ns0.V = 2;
            Object objK = us0.k(z, false, ns0);
            if (objK == xu) {
                return xu;
            }
            InterfaceC0460Ek1 interfaceC0460Ek4 = interfaceC0460Ek1;
            obj = objK;
            interfaceC0460Ek2 = interfaceC0460Ek4;
            AS0 as1 = (AS0) obj;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return as1;
        } catch (Throwable th3) {
            InterfaceC0460Ek1 interfaceC0460Ek5 = interfaceC0460Ek1;
            th = th3;
            interfaceC0460Ek2 = interfaceC0460Ek5;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0233  */
    /* JADX WARN: Code duplicated, block: B:104:0x023f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0244  */
    /* JADX WARN: Code duplicated, block: B:108:0x024c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0258  */
    /* JADX WARN: Code duplicated, block: B:111:0x025b  */
    /* JADX WARN: Code duplicated, block: B:131:0x030c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0314  */
    /* JADX WARN: Code duplicated, block: B:135:0x0334 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:140:0x0348  */
    /* JADX WARN: Code duplicated, block: B:142:0x0357  */
    /* JADX WARN: Code duplicated, block: B:144:0x035f  */
    /* JADX WARN: Code duplicated, block: B:146:0x0367  */
    /* JADX WARN: Code duplicated, block: B:148:0x036f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0379  */
    /* JADX WARN: Code duplicated, block: B:152:0x037d  */
    /* JADX WARN: Code duplicated, block: B:154:0x038e  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:87:0x0201  */
    /* JADX WARN: Code duplicated, block: B:88:0x0203  */
    /* JADX WARN: Code duplicated, block: B:90:0x0207  */
    /* JADX WARN: Code duplicated, block: B:92:0x0213  */
    /* JADX WARN: Code duplicated, block: B:94:0x0217  */
    /* JADX WARN: Code duplicated, block: B:99:0x022b  */
    public final Object k(boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        OS0 os0;
        C5730lH1 c5730lH1D;
        String str;
        C5509kT0 c5509kT0D;
        FW1 fw1;
        US0 us0;
        List list;
        int i2;
        SF1 sf1;
        String strJ;
        OF1 of1;
        JSONObject jSONObject;
        FW1 fw2;
        Integer numI;
        FW1 fw3;
        int iIntValue;
        Integer num;
        int iIntValue2;
        C5509kT0 c5509kT0;
        US0 us1;
        boolean z3;
        int i3;
        Integer num2;
        int iIntValue3;
        FW1 fw4;
        FW1 fw5;
        Integer numI2;
        boolean z4;
        List list2;
        C8184uS0 c8184uS0;
        boolean z5 = z;
        boolean z6 = z2;
        if (interfaceC4174fU instanceof OS0) {
            os0 = (OS0) interfaceC4174fU;
            int i4 = os0.b0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                os0.b0 = i4 - Integer.MIN_VALUE;
            } else {
                os0 = new OS0(this, interfaceC4174fU);
            }
        } else {
            os0 = new OS0(this, interfaceC4174fU);
        }
        Object objM = os0.Z;
        XU xu = XU.O;
        int i5 = os0.b0;
        C8988xS0 c8988xS0 = C8988xS0.c;
        C2544Yl2 c2544Yl2 = i;
        try {
            if (i5 == 0) {
                Gg3.i(objM);
                c5730lH1D = d();
                if (c5730lH1D == null) {
                    return e(c8988xS0);
                }
                XI1 xi1 = ((C5998mH1) c5730lH1D.e.O.getValue()).a;
                String str2 = xi1 != null ? xi1.a : null;
                if (str2 == null) {
                    str2 = "";
                }
                str = str2;
                FW1 fw6 = (FW1) c5730lH1D.i.O.getValue();
                int iB = Ji3.b(fw6, str);
                if (iB != 0) {
                    return e(new C9256yS0(iB));
                }
                c5509kT0D = Ji3.d(fw6);
                if (!c5509kT0D.b) {
                    return e(new C9256yS0(7));
                }
                int i6 = i();
                if (i6 != 0) {
                    List listH = c5509kT0D.a.h(i6);
                    if (listH.size() > 1) {
                        return new AS0((AbstractC7188qi3) null, i6, listH, 8);
                    }
                    C8184uS0 c8184uS1 = listH.isEmpty() ? new C8184uS0(i6, -1, true) : new C8184uS0(i6, ((Number) listH.get(0)).intValue(), false);
                    os0.S = listH;
                    os0.R = i6;
                    os0.b0 = 1;
                    Object objM2 = m(c8184uS1, z6, z5, os0);
                    if (objM2 == xu) {
                        return xu;
                    }
                    list = listH;
                    objM = objM2;
                    i2 = i6;
                    return AS0.a((AS0) objM, i2, list, 9);
                }
                FS0 fs0A = FS0.a((FS0) c2544Yl2.getValue(), true, false, 0, 0, null, 0L, null, 0L, 254);
                c2544Yl2.getClass();
                c2544Yl2.j(null, fs0A);
                String str3 = fw6.a;
                os0.S = this;
                os0.T = c5730lH1D;
                os0.U = str;
                os0.V = fw6;
                os0.W = c5509kT0D;
                os0.X = z5;
                os0.Y = z6;
                os0.b0 = 2;
                Object objE = c5730lH1D.E(str3, os0);
                if (objE == xu) {
                    return xu;
                }
                fw1 = fw6;
                objM = objE;
                us0 = this;
                sf1 = (SF1) objM;
                FS0 fs0A2 = FS0.a((FS0) c2544Yl2.getValue(), false, false, 0, 0, null, 0L, null, 0L, 254);
                c2544Yl2.getClass();
                c2544Yl2.j(null, fs0A2);
                strJ = fw1.j(str);
                if (sf1 instanceof QF1) {
                    num2 = new Integer(((QF1) sf1).a.optInt("value", 0));
                    iIntValue3 = num2.intValue();
                    if (1 <= iIntValue3) {
                        num2 = null;
                    } else {
                        num2 = null;
                    }
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        fw4 = (FW1) c5730lH1D.i.O.getValue();
                        if (fw4 != null) {
                            fw5 = (FW1) c5730lH1D.i.O.getValue();
                            if (fw5 != null) {
                                numI2 = fw5.m;
                            } else {
                                numI2 = null;
                            }
                            if (numI2 == null) {
                                iIntValue = 0;
                            }
                        } else {
                            fw5 = (FW1) c5730lH1D.i.O.getValue();
                            if (fw5 != null) {
                                numI2 = fw5.m;
                            } else {
                                numI2 = null;
                            }
                            if (numI2 == null) {
                                iIntValue = 0;
                            }
                        }
                        iIntValue = numI2.intValue();
                    }
                } else {
                    if (sf1 instanceof OF1) {
                        if (AbstractC2894ag3.b(sf1, PF1.a)) {
                            us0.getClass();
                            return e(c8988xS0);
                        }
                        if (AbstractC2894ag3.b(sf1, PF1.b)) {
                            C8988xS0 c8988xS1 = C8988xS0.d;
                            us0.getClass();
                            return e(c8988xS1);
                        }
                        if (sf1 instanceof RF1) {
                            throw new C6288nN();
                        }
                        C9524zS0 c9524zS0 = new C9524zS0(((RF1) sf1).a);
                        us0.getClass();
                        return e(c9524zS0);
                    }
                    of1 = (OF1) sf1;
                    if (AbstractC2894ag3.b(of1.a, "already")) {
                        C9524zS0 c9524zS1 = new C9524zS0(of1.a);
                        us0.getClass();
                        return e(c9524zS1);
                    }
                    jSONObject = of1.d;
                    if (jSONObject == null) {
                        fw2 = (FW1) c5730lH1D.i.O.getValue();
                        if (fw2 != null) {
                            numI = fw2.i(strJ);
                        } else {
                            numI = null;
                        }
                        if (numI == null) {
                            fw3 = (FW1) c5730lH1D.i.O.getValue();
                            if (fw3 != null) {
                                numI = fw3.m;
                            } else {
                                numI = null;
                            }
                            if (numI != null) {
                                iIntValue = 0;
                            }
                        }
                        iIntValue = numI.intValue();
                    } else {
                        num = new Integer(jSONObject.optInt("value", 0));
                        iIntValue2 = num.intValue();
                        if (1 <= iIntValue2) {
                            num = null;
                        } else {
                            num = null;
                        }
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            fw2 = (FW1) c5730lH1D.i.O.getValue();
                            if (fw2 != null) {
                                numI = fw2.i(strJ);
                            } else {
                                numI = null;
                            }
                            if (numI == null) {
                                fw3 = (FW1) c5730lH1D.i.O.getValue();
                                if (fw3 != null) {
                                    numI = fw3.m;
                                } else {
                                    numI = null;
                                }
                                if (numI != null) {
                                    iIntValue = 0;
                                }
                            }
                            iIntValue = numI.intValue();
                        }
                    }
                }
                if (1 <= iIntValue) {
                }
                C8988xS0 c8988xS2 = C8988xS0.b;
                us0.getClass();
                return e(c8988xS2);
            }
            if (i5 == 1) {
                i2 = os0.R;
                list = (List) os0.S;
                Gg3.i(objM);
                return AS0.a((AS0) objM, i2, list, 9);
            }
            if (i5 == 2) {
                boolean z7 = os0.Y;
                boolean z8 = os0.X;
                c5509kT0D = os0.W;
                fw1 = os0.V;
                str = os0.U;
                c5730lH1D = (C5730lH1) os0.T;
                us0 = (US0) os0.S;
                Gg3.i(objM);
                z6 = z7;
                z5 = z8;
                sf1 = (SF1) objM;
                FS0 fs0A3 = FS0.a((FS0) c2544Yl2.getValue(), false, false, 0, 0, null, 0L, null, 0L, 254);
                c2544Yl2.getClass();
                c2544Yl2.j(null, fs0A3);
                strJ = fw1.j(str);
                if (sf1 instanceof QF1) {
                    num2 = new Integer(((QF1) sf1).a.optInt("value", 0));
                    iIntValue3 = num2.intValue();
                    if (1 <= iIntValue3 || iIntValue3 >= 7) {
                        num2 = null;
                    }
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        fw4 = (FW1) c5730lH1D.i.O.getValue();
                        if (fw4 != null || (numI2 = fw4.i(strJ)) == null) {
                            fw5 = (FW1) c5730lH1D.i.O.getValue();
                            if (fw5 != null) {
                                numI2 = fw5.m;
                            } else {
                                numI2 = null;
                            }
                            if (numI2 == null) {
                                iIntValue = 0;
                            }
                        }
                        iIntValue = numI2.intValue();
                    }
                } else {
                    if (sf1 instanceof OF1) {
                        if (AbstractC2894ag3.b(sf1, PF1.a)) {
                            us0.getClass();
                            return e(c8988xS0);
                        }
                        if (AbstractC2894ag3.b(sf1, PF1.b)) {
                            C8988xS0 c8988xS3 = C8988xS0.d;
                            us0.getClass();
                            return e(c8988xS3);
                        }
                        if (sf1 instanceof RF1) {
                            throw new C6288nN();
                        }
                        C9524zS0 c9524zS2 = new C9524zS0(((RF1) sf1).a);
                        us0.getClass();
                        return e(c9524zS2);
                    }
                    of1 = (OF1) sf1;
                    if (AbstractC2894ag3.b(of1.a, "already")) {
                        C9524zS0 c9524zS3 = new C9524zS0(of1.a);
                        us0.getClass();
                        return e(c9524zS3);
                    }
                    jSONObject = of1.d;
                    if (jSONObject == null) {
                        fw2 = (FW1) c5730lH1D.i.O.getValue();
                        if (fw2 != null) {
                            numI = fw2.i(strJ);
                        } else {
                            numI = null;
                        }
                        if (numI == null) {
                            fw3 = (FW1) c5730lH1D.i.O.getValue();
                            if (fw3 != null) {
                                numI = fw3.m;
                            } else {
                                numI = null;
                            }
                            if (numI != null) {
                                iIntValue = 0;
                            }
                        }
                        iIntValue = numI.intValue();
                    } else {
                        num = new Integer(jSONObject.optInt("value", 0));
                        iIntValue2 = num.intValue();
                        if (1 <= iIntValue2 || iIntValue2 >= 7) {
                            num = null;
                        }
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            fw2 = (FW1) c5730lH1D.i.O.getValue();
                            if (fw2 != null) {
                                numI = fw2.i(strJ);
                            } else {
                                numI = null;
                            }
                            if (numI == null) {
                                fw3 = (FW1) c5730lH1D.i.O.getValue();
                                if (fw3 != null) {
                                    numI = fw3.m;
                                } else {
                                    numI = null;
                                }
                                if (numI != null) {
                                    iIntValue = 0;
                                }
                            }
                            iIntValue = numI.intValue();
                        }
                    }
                }
                if (1 <= iIntValue || iIntValue >= 7) {
                    C8988xS0 c8988xS4 = C8988xS0.b;
                    us0.getClass();
                    return e(c8988xS4);
                }
                FS0 fs0 = (FS0) c2544Yl2.getValue();
                int i7 = fw1.f + 1;
                FS0 fs0A4 = FS0.a(fs0, false, false, iIntValue, i7, fw1.a, ((FS0) c2544Yl2.getValue()).f + 1, null, 0L, 131);
                c2544Yl2.getClass();
                c2544Yl2.j(null, fs0A4);
                us0.getClass();
                p("rolled " + iIntValue + " seq=" + i7);
                os0.S = us0;
                os0.T = c5509kT0D;
                os0.U = null;
                os0.V = null;
                os0.W = null;
                os0.X = z5;
                os0.Y = z6;
                os0.R = iIntValue;
                os0.b0 = 3;
                if (R03.b(850L, os0) == xu) {
                    return xu;
                }
                c5509kT0 = c5509kT0D;
                us1 = us0;
                z3 = z5;
                i3 = iIntValue;
            } else if (i5 == 3) {
                i3 = os0.R;
                z6 = os0.Y;
                z3 = os0.X;
                c5509kT0 = (C5509kT0) os0.T;
                US0 us2 = (US0) os0.S;
                Gg3.i(objM);
                us1 = us2;
            } else if (i5 == 4) {
                i3 = os0.R;
                boolean z9 = os0.Y;
                z3 = os0.X;
                List list3 = (List) os0.T;
                us1 = (US0) os0.S;
                Gg3.i(objM);
                z4 = z9;
                list2 = list3;
                if (list2.isEmpty()) {
                    c8184uS0 = new C8184uS0(i3, -1, true);
                } else {
                    c8184uS0 = new C8184uS0(i3, ((Number) list2.get(0)).intValue(), false);
                }
                os0.S = list2;
                os0.T = null;
                os0.R = i3;
                os0.b0 = 5;
                objM = us1.m(c8184uS0, z4, z3, os0);
                if (objM == xu) {
                    return xu;
                }
            } else {
                if (i5 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = os0.R;
                list2 = (List) os0.S;
                Gg3.i(objM);
            }
            return AS0.a((AS0) objM, i3, list2, 9);
            List listH2 = c5509kT0.a.h(i3);
            if (listH2.size() > 1) {
                return new AS0((AbstractC7188qi3) null, i3, listH2, 8);
            }
            os0.S = us1;
            os0.T = listH2;
            os0.X = z3;
            os0.Y = z6;
            os0.R = i3;
            os0.b0 = 4;
            if (R03.b(500L, os0) == xu) {
                return xu;
            }
            z4 = z6;
            list2 = listH2;
            if (list2.isEmpty()) {
                c8184uS0 = new C8184uS0(i3, -1, true);
            } else {
                c8184uS0 = new C8184uS0(i3, ((Number) list2.get(0)).intValue(), false);
            }
            os0.S = list2;
            os0.T = null;
            os0.R = i3;
            os0.b0 = 5;
            objM = us1.m(c8184uS0, z4, z3, os0);
            if (objM == xu) {
                return xu;
            }
            return AS0.a((AS0) objM, i3, list2, 9);
        } catch (Throwable th) {
            FS0 fs0A5 = FS0.a((FS0) c2544Yl2.getValue(), false, false, 0, 0, null, 0L, null, 0L, 254);
            c2544Yl2.getClass();
            c2544Yl2.j(null, fs0A5);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0368  */
    /* JADX WARN: Code duplicated, block: B:103:0x036a  */
    /* JADX WARN: Code duplicated, block: B:104:0x036d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0370  */
    /* JADX WARN: Code duplicated, block: B:106:0x0373  */
    /* JADX WARN: Code duplicated, block: B:107:0x0376  */
    /* JADX WARN: Code duplicated, block: B:108:0x0379  */
    /* JADX WARN: Code duplicated, block: B:109:0x037c  */
    /* JADX WARN: Code duplicated, block: B:110:0x037f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0388  */
    /* JADX WARN: Code duplicated, block: B:114:0x038c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0392  */
    /* JADX WARN: Code duplicated, block: B:117:0x039a  */
    /* JADX WARN: Code duplicated, block: B:118:0x039d  */
    /* JADX WARN: Code duplicated, block: B:120:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:121:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:123:0x03af  */
    /* JADX WARN: Code duplicated, block: B:126:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:128:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:130:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:133:0x040e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0412  */
    /* JADX WARN: Code duplicated, block: B:138:0x0447  */
    /* JADX WARN: Code duplicated, block: B:67:0x022a A[Catch: all -> 0x026a, TryCatch #0 {all -> 0x026a, blocks: (B:78:0x02c9, B:65:0x0218, B:67:0x022a, B:69:0x0233, B:71:0x0252, B:74:0x026f, B:51:0x01c0, B:53:0x01c9, B:55:0x01d6, B:57:0x01e1, B:61:0x01f2, B:47:0x01ab), top: B:142:0x01ab }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0233 A[Catch: all -> 0x026a, TryCatch #0 {all -> 0x026a, blocks: (B:78:0x02c9, B:65:0x0218, B:67:0x022a, B:69:0x0233, B:71:0x0252, B:74:0x026f, B:51:0x01c0, B:53:0x01c9, B:55:0x01d6, B:57:0x01e1, B:61:0x01f2, B:47:0x01ab), top: B:142:0x01ab }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0252 A[Catch: all -> 0x026a, TryCatch #0 {all -> 0x026a, blocks: (B:78:0x02c9, B:65:0x0218, B:67:0x022a, B:69:0x0233, B:71:0x0252, B:74:0x026f, B:51:0x01c0, B:53:0x01c9, B:55:0x01d6, B:57:0x01e1, B:61:0x01f2, B:47:0x01ab), top: B:142:0x01ab }] */
    /* JADX WARN: Code duplicated, block: B:76:0x02c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0311  */
    /* JADX WARN: Code duplicated, block: B:84:0x0313  */
    /* JADX WARN: Code duplicated, block: B:86:0x0317  */
    /* JADX WARN: Code duplicated, block: B:87:0x0321  */
    /* JADX WARN: Code duplicated, block: B:89:0x0329  */
    /* JADX WARN: Code duplicated, block: B:90:0x032c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0334  */
    /* JADX WARN: Code duplicated, block: B:93:0x0336  */
    /* JADX WARN: Code duplicated, block: B:95:0x033a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0345  */
    /* JADX WARN: Code duplicated, block: B:99:0x0360  */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0233, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0252, please report this as an issue */
    public final Object m(C8184uS0 c8184uS0, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        PS0 ps0;
        C2544Yl2 c2544Yl2;
        InterfaceC4174fU interfaceC4174fU2;
        C2544Yl2 c2544Yl3;
        String str;
        Set set;
        C8988xS0 c8988xS0;
        XU xu;
        C5730lH1 c5730lH1;
        Object obj;
        C4975iT0 c4975iT0;
        String str2;
        FW1 fw1;
        US0 us0;
        boolean z3;
        boolean z4;
        C8184uS0 c8184uS1;
        SF1 sf1;
        String str3;
        String str4;
        Set set2;
        C8184uS0 c8184uS2;
        US0 us1;
        C5730lH1 c5730lH2;
        String str5;
        C4975iT0 c4975iT1;
        AbstractC9331yi3 abstractC9331yi3C;
        int i2;
        int i3;
        Set set3;
        C4975iT0 c4975iT2;
        int i4;
        String str6;
        US0 us2;
        C8184uS0 c8184uS3;
        Object objJ;
        C8184uS0 c8184uS4;
        boolean z5;
        C4975iT0 c4975iT3;
        C2544Yl2 c2544Yl4;
        boolean z6;
        C8988xS0 c8988xS1;
        AbstractC7188qi3 c9524zS0;
        C4513gj1 c4513gj1;
        String str7;
        String lowerCase;
        String str8;
        String str9 = "resend after turn_left seq=";
        if (interfaceC4174fU instanceof PS0) {
            ps0 = (PS0) interfaceC4174fU;
            int i5 = ps0.b0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ps0.b0 = i5 - Integer.MIN_VALUE;
            } else {
                ps0 = new PS0(this, interfaceC4174fU);
            }
        } else {
            ps0 = new PS0(this, interfaceC4174fU);
        }
        Object obj2 = ps0.Z;
        XU xu2 = XU.O;
        int i6 = ps0.b0;
        C8988xS0 c8988xS2 = C8988xS0.c;
        Set set4 = n;
        C2544Yl2 c2544Yl5 = i;
        String str10 = "#";
        try {
            if (i6 != 0) {
                if (i6 == 1) {
                    boolean z7 = ps0.Y;
                    z4 = ps0.X;
                    C4975iT0 c4975iT4 = (C4975iT0) ps0.W;
                    fw1 = (FW1) ps0.V;
                    str2 = ps0.U;
                    C5730lH1 c5730lH3 = (C5730lH1) ps0.T;
                    C8184uS0 c8184uS5 = ps0.S;
                    US0 us3 = ps0.R;
                    Gg3.i(obj2);
                    c2544Yl3 = c2544Yl5;
                    set = set4;
                    str = " turn=";
                    c8988xS0 = c8988xS2;
                    xu = xu2;
                    interfaceC4174fU2 = null;
                    obj = obj2;
                    c4975iT0 = c4975iT4;
                    us0 = us3;
                    z3 = z7;
                    c5730lH1 = c5730lH3;
                    c8184uS1 = c8184uS5;
                } else {
                    if (i6 == 2) {
                        boolean z8 = ps0.Y;
                        z4 = ps0.X;
                        SF1 sf2 = (SF1) ps0.W;
                        c4975iT1 = (C4975iT0) ps0.V;
                        str5 = ps0.U;
                        C5730lH1 c5730lH4 = (C5730lH1) ps0.T;
                        C8184uS0 c8184uS6 = ps0.S;
                        US0 us4 = ps0.R;
                        Gg3.i(obj2);
                        z3 = z8;
                        str9 = "resend after turn_left seq=";
                        c2544Yl3 = c2544Yl5;
                        set = set4;
                        str = " turn=";
                        c8988xS0 = c8988xS2;
                        xu = xu2;
                        c8184uS2 = c8184uS6;
                        us1 = us4;
                        sf1 = sf2;
                        str10 = "#";
                        c5730lH2 = c5730lH4;
                        abstractC9331yi3C = Ji3.c((FW1) c5730lH2.i.O.getValue(), str5, c8184uS2, z4);
                        if (abstractC9331yi3C instanceof C4975iT0) {
                            i2 = ((C4975iT0) abstractC9331yi3C).b;
                            i3 = c4975iT1.b;
                            if (i2 == i3) {
                                set3 = set;
                                set3.remove(c4975iT1.a + str10 + i3);
                                c4975iT2 = (C4975iT0) abstractC9331yi3C;
                                i4 = c4975iT2.b;
                                if (z3) {
                                    set3.add(c4975iT2.a + str10 + i4);
                                }
                                String str11 = c4975iT2.f;
                                StringBuilder sb = new StringBuilder(str9);
                                sb.append(i4);
                                String str12 = str;
                                sb.append(str12);
                                sb.append(str11);
                                String string = sb.toString();
                                us1.getClass();
                                p(string);
                                String str13 = c4975iT2.a;
                                int i7 = c4975iT2.b;
                                String str14 = c4975iT2.c;
                                String str15 = c4975iT2.d;
                                boolean z9 = c4975iT2.h;
                                C4513gj1 c4513gj2 = c4975iT2.e;
                                str3 = str10;
                                String str16 = c4975iT2.f;
                                ps0.R = us1;
                                ps0.S = c8184uS2;
                                ps0.T = c4975iT2;
                                ps0.U = null;
                                ps0.V = null;
                                ps0.W = null;
                                ps0.X = z4;
                                ps0.Y = z3;
                                ps0.b0 = 3;
                                str6 = str12;
                                set2 = set3;
                                us2 = us1;
                                c8184uS3 = c8184uS2;
                                objJ = c5730lH2.J(str13, i7, str14, str15, z9, c4513gj2, str16, ps0);
                                if (objJ == xu) {
                                    return xu;
                                }
                                c8184uS4 = c8184uS3;
                                z5 = z3;
                                c4975iT3 = c4975iT2;
                            }
                            FS0 fs0A = FS0.a((FS0) c2544Yl3.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                            c2544Yl3.getClass();
                            c2544Yl4 = c2544Yl3;
                            c2544Yl4.j(null, fs0A);
                            z6 = sf1 instanceof QF1;
                            c8988xS1 = C8988xS0.d;
                            if (z6) {
                                c9524zS0 = null;
                            } else if (sf1 instanceof OF1) {
                                c9524zS0 = new C9524zS0(((OF1) sf1).a);
                            } else if (AbstractC2894ag3.b(sf1, PF1.a)) {
                                c9524zS0 = c8988xS0;
                            } else if (AbstractC2894ag3.b(sf1, PF1.b)) {
                                c9524zS0 = c8988xS1;
                            } else {
                                if (!(sf1 instanceof RF1)) {
                                    throw new C6288nN();
                                }
                                c9524zS0 = new C9524zS0(((RF1) sf1).a);
                            }
                            if (c9524zS0 == null) {
                                FS0 fs0A2 = FS0.a((FS0) c2544Yl4.getValue(), false, false, 0, -1, null, 0L, null, 0L, 179);
                                c2544Yl4.getClass();
                                c2544Yl4.j(null, fs0A2);
                                if (z3) {
                                    k.b();
                                }
                                us0.getClass();
                                c(false);
                                int i8 = c4975iT0.b;
                                c4513gj1 = c4975iT0.e;
                                if (c4513gj1 != null || (str7 = c4513gj1.b) == null) {
                                    str7 = "-";
                                }
                                StringBuilder sbH = AbstractC6079mb1.h("move sent seq=", i8, str4);
                                sbH.append(c4975iT0.f);
                                sbH.append(" by_maya=");
                                sbH.append(z4);
                                sbH.append(" end=");
                                sbH.append(str7);
                                p(sbH.toString());
                                return new AS0((AbstractC7188qi3) null, c8184uS1.a, Q50.O, Collections.singletonList(c4975iT0.g));
                            }
                            StringBuilder sbI = AbstractC6079mb1.i(c4975iT0.a, str3);
                            int i9 = c4975iT0.b;
                            sbI.append(i9);
                            set2.remove(sbI.toString());
                            us0.getClass();
                            if (c9524zS0 instanceof C9256yS0) {
                                switch (((C9256yS0) c9524zS0).b) {
                                    case 1:
                                        str8 = "NO_ROOM";
                                        break;
                                    case 2:
                                        str8 = "NOT_IN_ROOM";
                                        break;
                                    case 3:
                                        str8 = "NOT_PLAYING";
                                        break;
                                    case 4:
                                        str8 = "NOT_YOUR_TURN";
                                        break;
                                    case 5:
                                        str8 = "ROLL_FIRST";
                                        break;
                                    case 6:
                                        str8 = "ILLEGAL";
                                        break;
                                    case 7:
                                        str8 = "BAD_HISTORY";
                                        break;
                                    case 8:
                                        str8 = "RATED";
                                        break;
                                    default:
                                        throw null;
                                }
                                lowerCase = str8.toLowerCase(Locale.ROOT);
                            } else if (c9524zS0 instanceof C9524zS0) {
                                lowerCase = ((C9524zS0) c9524zS0).b;
                            } else if (c9524zS0.equals(c8988xS0)) {
                                lowerCase = "offline";
                            } else if (c9524zS0.equals(c8988xS1)) {
                                lowerCase = "timeout";
                            } else {
                                if (!c9524zS0.equals(C8988xS0.b)) {
                                    throw new C6288nN();
                                }
                                lowerCase = "no_dice";
                            }
                            p("move refused " + lowerCase + " seq=" + i9);
                            return e(c9524zS0);
                        }
                        str3 = str10;
                        set2 = set;
                        c4975iT0 = c4975iT1;
                        us0 = us1;
                        c8184uS1 = c8184uS2;
                        str4 = str;
                        FS0 fs0A3 = FS0.a((FS0) c2544Yl3.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                        c2544Yl3.getClass();
                        c2544Yl4 = c2544Yl3;
                        c2544Yl4.j(null, fs0A3);
                        z6 = sf1 instanceof QF1;
                        c8988xS1 = C8988xS0.d;
                        if (z6) {
                            c9524zS0 = null;
                        } else if (sf1 instanceof OF1) {
                            c9524zS0 = new C9524zS0(((OF1) sf1).a);
                        } else if (AbstractC2894ag3.b(sf1, PF1.a)) {
                            c9524zS0 = c8988xS0;
                        } else if (AbstractC2894ag3.b(sf1, PF1.b)) {
                            c9524zS0 = c8988xS1;
                        } else {
                            if (!(sf1 instanceof RF1)) {
                                throw new C6288nN();
                            }
                            c9524zS0 = new C9524zS0(((RF1) sf1).a);
                        }
                        if (c9524zS0 == null) {
                            FS0 fs0A4 = FS0.a((FS0) c2544Yl4.getValue(), false, false, 0, -1, null, 0L, null, 0L, 179);
                            c2544Yl4.getClass();
                            c2544Yl4.j(null, fs0A4);
                            if (z3) {
                                k.b();
                            }
                            us0.getClass();
                            c(false);
                            int i10 = c4975iT0.b;
                            c4513gj1 = c4975iT0.e;
                            if (c4513gj1 != null) {
                                str7 = "-";
                            } else {
                                str7 = "-";
                            }
                            StringBuilder sbH2 = AbstractC6079mb1.h("move sent seq=", i10, str4);
                            sbH2.append(c4975iT0.f);
                            sbH2.append(" by_maya=");
                            sbH2.append(z4);
                            sbH2.append(" end=");
                            sbH2.append(str7);
                            p(sbH2.toString());
                            return new AS0((AbstractC7188qi3) null, c8184uS1.a, Q50.O, Collections.singletonList(c4975iT0.g));
                        }
                        StringBuilder sbI2 = AbstractC6079mb1.i(c4975iT0.a, str3);
                        int i11 = c4975iT0.b;
                        sbI2.append(i11);
                        set2.remove(sbI2.toString());
                        us0.getClass();
                        if (c9524zS0 instanceof C9256yS0) {
                            switch (((C9256yS0) c9524zS0).b) {
                                case 1:
                                    str8 = "NO_ROOM";
                                    break;
                                case 2:
                                    str8 = "NOT_IN_ROOM";
                                    break;
                                case 3:
                                    str8 = "NOT_PLAYING";
                                    break;
                                case 4:
                                    str8 = "NOT_YOUR_TURN";
                                    break;
                                case 5:
                                    str8 = "ROLL_FIRST";
                                    break;
                                case 6:
                                    str8 = "ILLEGAL";
                                    break;
                                case 7:
                                    str8 = "BAD_HISTORY";
                                    break;
                                case 8:
                                    str8 = "RATED";
                                    break;
                                default:
                                    throw null;
                            }
                            lowerCase = str8.toLowerCase(Locale.ROOT);
                        } else if (c9524zS0 instanceof C9524zS0) {
                            lowerCase = ((C9524zS0) c9524zS0).b;
                        } else if (c9524zS0.equals(c8988xS0)) {
                            lowerCase = "offline";
                        } else if (c9524zS0.equals(c8988xS1)) {
                            lowerCase = "timeout";
                        } else {
                            if (!c9524zS0.equals(C8988xS0.b)) {
                                throw new C6288nN();
                            }
                            lowerCase = "no_dice";
                        }
                        p("move refused " + lowerCase + " seq=" + i11);
                        return e(c9524zS0);
                    }
                    if (i6 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z5 = ps0.Y;
                    boolean z10 = ps0.X;
                    C4975iT0 c4975iT5 = (C4975iT0) ps0.T;
                    c8184uS4 = ps0.S;
                    US0 us5 = ps0.R;
                    Gg3.i(obj2);
                    us2 = us5;
                    str3 = "#";
                    c2544Yl3 = c2544Yl5;
                    set2 = set4;
                    c8988xS0 = c8988xS2;
                    objJ = obj2;
                    c4975iT3 = c4975iT5;
                    z4 = z10;
                    str6 = " turn=";
                }
                sf1 = (SF1) objJ;
                c4975iT0 = c4975iT3;
                us0 = us2;
                z3 = z5;
                str4 = str6;
                c8184uS1 = c8184uS4;
                FS0 fs0A5 = FS0.a((FS0) c2544Yl3.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                c2544Yl3.getClass();
                c2544Yl4 = c2544Yl3;
                c2544Yl4.j(null, fs0A5);
                z6 = sf1 instanceof QF1;
                c8988xS1 = C8988xS0.d;
                if (z6) {
                    c9524zS0 = null;
                } else if (sf1 instanceof OF1) {
                    c9524zS0 = new C9524zS0(((OF1) sf1).a);
                } else if (AbstractC2894ag3.b(sf1, PF1.a)) {
                    c9524zS0 = c8988xS0;
                } else if (AbstractC2894ag3.b(sf1, PF1.b)) {
                    c9524zS0 = c8988xS1;
                } else {
                    if (!(sf1 instanceof RF1)) {
                        throw new C6288nN();
                    }
                    c9524zS0 = new C9524zS0(((RF1) sf1).a);
                }
                if (c9524zS0 == null) {
                    FS0 fs0A6 = FS0.a((FS0) c2544Yl4.getValue(), false, false, 0, -1, null, 0L, null, 0L, 179);
                    c2544Yl4.getClass();
                    c2544Yl4.j(null, fs0A6);
                    if (z3) {
                        k.b();
                    }
                    us0.getClass();
                    c(false);
                    int i12 = c4975iT0.b;
                    c4513gj1 = c4975iT0.e;
                    if (c4513gj1 != null) {
                        str7 = "-";
                    } else {
                        str7 = "-";
                    }
                    StringBuilder sbH3 = AbstractC6079mb1.h("move sent seq=", i12, str4);
                    sbH3.append(c4975iT0.f);
                    sbH3.append(" by_maya=");
                    sbH3.append(z4);
                    sbH3.append(" end=");
                    sbH3.append(str7);
                    p(sbH3.toString());
                    return new AS0((AbstractC7188qi3) null, c8184uS1.a, Q50.O, Collections.singletonList(c4975iT0.g));
                }
                StringBuilder sbI3 = AbstractC6079mb1.i(c4975iT0.a, str3);
                int i13 = c4975iT0.b;
                sbI3.append(i13);
                set2.remove(sbI3.toString());
                us0.getClass();
                if (c9524zS0 instanceof C9256yS0) {
                    switch (((C9256yS0) c9524zS0).b) {
                        case 1:
                            str8 = "NO_ROOM";
                            break;
                        case 2:
                            str8 = "NOT_IN_ROOM";
                            break;
                        case 3:
                            str8 = "NOT_PLAYING";
                            break;
                        case 4:
                            str8 = "NOT_YOUR_TURN";
                            break;
                        case 5:
                            str8 = "ROLL_FIRST";
                            break;
                        case 6:
                            str8 = "ILLEGAL";
                            break;
                        case 7:
                            str8 = "BAD_HISTORY";
                            break;
                        case 8:
                            str8 = "RATED";
                            break;
                        default:
                            throw null;
                    }
                    lowerCase = str8.toLowerCase(Locale.ROOT);
                } else if (c9524zS0 instanceof C9524zS0) {
                    lowerCase = ((C9524zS0) c9524zS0).b;
                } else if (c9524zS0.equals(c8988xS0)) {
                    lowerCase = "offline";
                } else if (c9524zS0.equals(c8988xS1)) {
                    lowerCase = "timeout";
                } else {
                    if (!c9524zS0.equals(C8988xS0.b)) {
                        throw new C6288nN();
                    }
                    lowerCase = "no_dice";
                }
                p("move refused " + lowerCase + " seq=" + i13);
                return e(c9524zS0);
            }
            Gg3.i(obj2);
            C5730lH1 c5730lH1D = d();
            if (c5730lH1D == null) {
                return e(c8988xS2);
            }
            XI1 xi1 = ((C5998mH1) c5730lH1D.e.O.getValue()).a;
            String str17 = xi1 != null ? xi1.a : null;
            if (str17 == null) {
                str17 = "";
            }
            FW1 fw2 = (FW1) c5730lH1D.i.O.getValue();
            AbstractC9331yi3 abstractC9331yi3C2 = Ji3.c(fw2, str17, c8184uS0, z);
            if (abstractC9331yi3C2 instanceof C5241jT0) {
                return e(new C9256yS0(((C5241jT0) abstractC9331yi3C2).a));
            }
            C4975iT0 c4975iT6 = (C4975iT0) abstractC9331yi3C2;
            FS0 fs0A7 = FS0.a((FS0) c2544Yl5.getValue(), false, true, 0, 0, null, 0L, null, 0L, 253);
            c2544Yl5.getClass();
            c2544Yl5.j(null, fs0A7);
            if (z2) {
                set4.add(c4975iT6.a + "#" + c4975iT6.b);
            }
            String str18 = c4975iT6.a;
            int i14 = c4975iT6.b;
            String str19 = c4975iT6.c;
            String str20 = c4975iT6.d;
            boolean z11 = c4975iT6.h;
            C4513gj1 c4513gj3 = c4975iT6.e;
            String str21 = c4975iT6.f;
            ps0.R = this;
            ps0.S = c8184uS0;
            ps0.T = c5730lH1D;
            ps0.U = str17;
            ps0.V = fw2;
            ps0.W = c4975iT6;
            ps0.X = z;
            ps0.Y = z2;
            ps0.b0 = 1;
            String str22 = str17;
            interfaceC4174fU2 = null;
            c2544Yl3 = c2544Yl5;
            str = " turn=";
            set = set4;
            c8988xS0 = c8988xS2;
            xu = xu2;
            try {
                Object objJ2 = c5730lH1D.J(str18, i14, str19, str20, z11, c4513gj3, str21, ps0);
                if (objJ2 == xu) {
                    return xu;
                }
                c5730lH1 = c5730lH1D;
                obj = objJ2;
                c4975iT0 = c4975iT6;
                str2 = str22;
                fw1 = fw2;
                us0 = this;
                z3 = z2;
                z4 = z;
                c8184uS1 = c8184uS0;
            } catch (Throwable th) {
                th = th;
                c2544Yl2 = c2544Yl3;
                FS0 fs0A8 = FS0.a((FS0) c2544Yl2.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                c2544Yl2.getClass();
                c2544Yl2.j(null, fs0A8);
                throw th;
            }
            sf1 = (SF1) obj;
            us0.getClass();
            if (sf1 instanceof OF1) {
                OF1 of1 = (OF1) sf1;
                if (AbstractC2894ag3.b(of1.a, "bad_request") && (AbstractC2894ag3.b(of1.c, "turn_left") || AbstractC2894ag3.b(of1.b, "turn_left"))) {
                    RS0 rs0 = new RS0(c5730lH1, fw1, interfaceC4174fU2);
                    ps0.R = us0;
                    ps0.S = c8184uS1;
                    ps0.T = c5730lH1;
                    ps0.U = str2;
                    ps0.V = c4975iT0;
                    ps0.W = sf1;
                    ps0.X = z4;
                    ps0.Y = z3;
                    ps0.b0 = 2;
                    if (AbstractC6885pb3.q(2000L, rs0, ps0) == xu) {
                        return xu;
                    }
                    c8184uS2 = c8184uS1;
                    us1 = us0;
                    c5730lH2 = c5730lH1;
                    str5 = str2;
                    c4975iT1 = c4975iT0;
                    abstractC9331yi3C = Ji3.c((FW1) c5730lH2.i.O.getValue(), str5, c8184uS2, z4);
                    if (abstractC9331yi3C instanceof C4975iT0) {
                        i2 = ((C4975iT0) abstractC9331yi3C).b;
                        i3 = c4975iT1.b;
                        if (i2 == i3) {
                            set3 = set;
                            set3.remove(c4975iT1.a + str10 + i3);
                            c4975iT2 = (C4975iT0) abstractC9331yi3C;
                            i4 = c4975iT2.b;
                            if (z3) {
                                set3.add(c4975iT2.a + str10 + i4);
                            }
                            String str110 = c4975iT2.f;
                            StringBuilder sb2 = new StringBuilder(str9);
                            sb2.append(i4);
                            String str111 = str;
                            sb2.append(str111);
                            sb2.append(str110);
                            String string2 = sb2.toString();
                            us1.getClass();
                            p(string2);
                            String str112 = c4975iT2.a;
                            int i15 = c4975iT2.b;
                            String str113 = c4975iT2.c;
                            String str114 = c4975iT2.d;
                            boolean z12 = c4975iT2.h;
                            C4513gj1 c4513gj4 = c4975iT2.e;
                            str3 = str10;
                            String str115 = c4975iT2.f;
                            ps0.R = us1;
                            ps0.S = c8184uS2;
                            ps0.T = c4975iT2;
                            ps0.U = null;
                            ps0.V = null;
                            ps0.W = null;
                            ps0.X = z4;
                            ps0.Y = z3;
                            ps0.b0 = 3;
                            str6 = str111;
                            set2 = set3;
                            us2 = us1;
                            c8184uS3 = c8184uS2;
                            objJ = c5730lH2.J(str112, i15, str113, str114, z12, c4513gj4, str115, ps0);
                            if (objJ == xu) {
                                return xu;
                            }
                            c8184uS4 = c8184uS3;
                            z5 = z3;
                            c4975iT3 = c4975iT2;
                            sf1 = (SF1) objJ;
                            c4975iT0 = c4975iT3;
                            us0 = us2;
                            z3 = z5;
                            str4 = str6;
                            c8184uS1 = c8184uS4;
                        }
                    }
                    str3 = str10;
                    set2 = set;
                    c4975iT0 = c4975iT1;
                    us0 = us1;
                    c8184uS1 = c8184uS2;
                    str4 = str;
                }
                FS0 fs0A9 = FS0.a((FS0) c2544Yl3.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
                c2544Yl3.getClass();
                c2544Yl4 = c2544Yl3;
                c2544Yl4.j(null, fs0A9);
                z6 = sf1 instanceof QF1;
                c8988xS1 = C8988xS0.d;
                if (z6) {
                    c9524zS0 = null;
                } else if (sf1 instanceof OF1) {
                    c9524zS0 = new C9524zS0(((OF1) sf1).a);
                } else if (AbstractC2894ag3.b(sf1, PF1.a)) {
                    c9524zS0 = c8988xS0;
                } else if (AbstractC2894ag3.b(sf1, PF1.b)) {
                    c9524zS0 = c8988xS1;
                } else {
                    if (!(sf1 instanceof RF1)) {
                        throw new C6288nN();
                    }
                    c9524zS0 = new C9524zS0(((RF1) sf1).a);
                }
                if (c9524zS0 == null) {
                    FS0 fs0A10 = FS0.a((FS0) c2544Yl4.getValue(), false, false, 0, -1, null, 0L, null, 0L, 179);
                    c2544Yl4.getClass();
                    c2544Yl4.j(null, fs0A10);
                    if (z3) {
                        k.b();
                    }
                    us0.getClass();
                    c(false);
                    int i16 = c4975iT0.b;
                    c4513gj1 = c4975iT0.e;
                    if (c4513gj1 != null) {
                        str7 = "-";
                    } else {
                        str7 = "-";
                    }
                    StringBuilder sbH4 = AbstractC6079mb1.h("move sent seq=", i16, str4);
                    sbH4.append(c4975iT0.f);
                    sbH4.append(" by_maya=");
                    sbH4.append(z4);
                    sbH4.append(" end=");
                    sbH4.append(str7);
                    p(sbH4.toString());
                    return new AS0((AbstractC7188qi3) null, c8184uS1.a, Q50.O, Collections.singletonList(c4975iT0.g));
                }
                StringBuilder sbI4 = AbstractC6079mb1.i(c4975iT0.a, str3);
                int i17 = c4975iT0.b;
                sbI4.append(i17);
                set2.remove(sbI4.toString());
                us0.getClass();
                if (c9524zS0 instanceof C9256yS0) {
                    switch (((C9256yS0) c9524zS0).b) {
                        case 1:
                            str8 = "NO_ROOM";
                            break;
                        case 2:
                            str8 = "NOT_IN_ROOM";
                            break;
                        case 3:
                            str8 = "NOT_PLAYING";
                            break;
                        case 4:
                            str8 = "NOT_YOUR_TURN";
                            break;
                        case 5:
                            str8 = "ROLL_FIRST";
                            break;
                        case 6:
                            str8 = "ILLEGAL";
                            break;
                        case 7:
                            str8 = "BAD_HISTORY";
                            break;
                        case 8:
                            str8 = "RATED";
                            break;
                        default:
                            throw null;
                    }
                    lowerCase = str8.toLowerCase(Locale.ROOT);
                } else if (c9524zS0 instanceof C9524zS0) {
                    lowerCase = ((C9524zS0) c9524zS0).b;
                } else if (c9524zS0.equals(c8988xS0)) {
                    lowerCase = "offline";
                } else if (c9524zS0.equals(c8988xS1)) {
                    lowerCase = "timeout";
                } else {
                    if (!c9524zS0.equals(C8988xS0.b)) {
                        throw new C6288nN();
                    }
                    lowerCase = "no_dice";
                }
                p("move refused " + lowerCase + " seq=" + i17);
                return e(c9524zS0);
            }
            str3 = str10;
            str4 = str;
            set2 = set;
            FS0 fs0A11 = FS0.a((FS0) c2544Yl3.getValue(), false, false, 0, 0, null, 0L, null, 0L, 253);
            c2544Yl3.getClass();
            c2544Yl4 = c2544Yl3;
            c2544Yl4.j(null, fs0A11);
            z6 = sf1 instanceof QF1;
            c8988xS1 = C8988xS0.d;
            if (z6) {
                c9524zS0 = null;
            } else if (sf1 instanceof OF1) {
                c9524zS0 = new C9524zS0(((OF1) sf1).a);
            } else if (AbstractC2894ag3.b(sf1, PF1.a)) {
                c9524zS0 = c8988xS0;
            } else if (AbstractC2894ag3.b(sf1, PF1.b)) {
                c9524zS0 = c8988xS1;
            } else {
                if (!(sf1 instanceof RF1)) {
                    throw new C6288nN();
                }
                c9524zS0 = new C9524zS0(((RF1) sf1).a);
            }
            if (c9524zS0 == null) {
                FS0 fs0A12 = FS0.a((FS0) c2544Yl4.getValue(), false, false, 0, -1, null, 0L, null, 0L, 179);
                c2544Yl4.getClass();
                c2544Yl4.j(null, fs0A12);
                if (z3) {
                    k.b();
                }
                us0.getClass();
                c(false);
                int i18 = c4975iT0.b;
                c4513gj1 = c4975iT0.e;
                if (c4513gj1 != null) {
                    str7 = "-";
                } else {
                    str7 = "-";
                }
                StringBuilder sbH5 = AbstractC6079mb1.h("move sent seq=", i18, str4);
                sbH5.append(c4975iT0.f);
                sbH5.append(" by_maya=");
                sbH5.append(z4);
                sbH5.append(" end=");
                sbH5.append(str7);
                p(sbH5.toString());
                return new AS0((AbstractC7188qi3) null, c8184uS1.a, Q50.O, Collections.singletonList(c4975iT0.g));
            }
            StringBuilder sbI5 = AbstractC6079mb1.i(c4975iT0.a, str3);
            int i19 = c4975iT0.b;
            sbI5.append(i19);
            set2.remove(sbI5.toString());
            us0.getClass();
            if (c9524zS0 instanceof C9256yS0) {
                switch (((C9256yS0) c9524zS0).b) {
                    case 1:
                        str8 = "NO_ROOM";
                        break;
                    case 2:
                        str8 = "NOT_IN_ROOM";
                        break;
                    case 3:
                        str8 = "NOT_PLAYING";
                        break;
                    case 4:
                        str8 = "NOT_YOUR_TURN";
                        break;
                    case 5:
                        str8 = "ROLL_FIRST";
                        break;
                    case 6:
                        str8 = "ILLEGAL";
                        break;
                    case 7:
                        str8 = "BAD_HISTORY";
                        break;
                    case 8:
                        str8 = "RATED";
                        break;
                    default:
                        throw null;
                }
                lowerCase = str8.toLowerCase(Locale.ROOT);
            } else if (c9524zS0 instanceof C9524zS0) {
                lowerCase = ((C9524zS0) c9524zS0).b;
            } else if (c9524zS0.equals(c8988xS0)) {
                lowerCase = "offline";
            } else if (c9524zS0.equals(c8988xS1)) {
                lowerCase = "timeout";
            } else {
                if (!c9524zS0.equals(C8988xS0.b)) {
                    throw new C6288nN();
                }
                lowerCase = "no_dice";
            }
            p("move refused " + lowerCase + " seq=" + i19);
            return e(c9524zS0);
        } catch (Throwable th2) {
            th = th2;
            c2544Yl2 = c2544Yl5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(InterfaceC4174fU interfaceC4174fU, Integer num, String str) {
        SS0 ss0;
        C0772Hk1 c0772Hk1;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Throwable th;
        Object ds0;
        int i2;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof SS0) {
            ss0 = (SS0) interfaceC4174fU;
            int i3 = ss0.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ss0.X = i3 - Integer.MIN_VALUE;
            } else {
                ss0 = new SS0(this, interfaceC4174fU);
            }
        } else {
            ss0 = new SS0(this, interfaceC4174fU);
        }
        Object obj = ss0.V;
        XU xu = XU.O;
        int i4 = ss0.X;
        try {
            if (i4 == 0) {
                Gg3.i(obj);
                ss0.R = str;
                ss0.S = num;
                C0772Hk1 c0772Hk2 = c;
                ss0.T = c0772Hk2;
                ss0.X = 1;
                Object objD = c0772Hk2.d(ss0, null);
                c0772Hk1 = c0772Hk2;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = ss0.U;
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) ss0.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek1 = interfaceC0460Ek1;
                        ds0 = new BS0(AS0.a((AS0) obj, i2, null, 13));
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return ds0;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk3 = ss0.T;
                Integer num2 = ss0.S;
                String str2 = (String) ss0.R;
                Gg3.i(obj);
                c0772Hk1 = c0772Hk3;
                num = num2;
                str = str2;
            }
            US0 us0 = a;
            C5730lH1 c5730lH1D = d();
            if (c5730lH1D == null) {
                ds0 = new DS0(1);
                interfaceC0460Ek2 = c0772Hk1;
            } else {
                XI1 xi1 = ((C5998mH1) c5730lH1D.e.O.getValue()).a;
                String str3 = xi1 != null ? xi1.a : null;
                if (str3 == null) {
                    str3 = "";
                }
                FW1 fw1 = (FW1) c5730lH1D.i.O.getValue();
                int iB = Ji3.b(fw1, str3);
                if (iB != 0) {
                    ds0 = new DS0(iB);
                    interfaceC0460Ek2 = c0772Hk1;
                } else {
                    C5509kT0 c5509kT0D = Ji3.d(fw1);
                    FT0 ft0 = c5509kT0D.a;
                    if (c5509kT0D.b) {
                        int i5 = i();
                        if (i5 == 0) {
                            ds0 = new DS0(5);
                            interfaceC0460Ek2 = c0772Hk1;
                        } else {
                            C6045mT0 c6045mT0 = (C6045mT0) g.getValue();
                            if (c6045mT0 != null) {
                                int i6 = c6045mT0.d;
                                List listH = ft0.h(i5);
                                List list = ET0.a;
                                AbstractC8292ur abstractC8292urA = ET0.a(str, ft0, i6, i5, listH);
                                if (!(abstractC8292urA instanceof DT0) && !(abstractC8292urA instanceof BT0) && num != null && new ZB0(1, 4, 1).e(num.intValue())) {
                                    abstractC8292urA = listH.contains(new Integer(num.intValue() - 1)) ? new DT0(num.intValue() - 1) : new BT0(num.intValue() - 1);
                                }
                                if (abstractC8292urA instanceof DT0) {
                                    C8184uS0 c8184uS0 = new C8184uS0(i5, ((DT0) abstractC8292urA).e, false);
                                    ss0.R = c0772Hk1;
                                    ss0.S = null;
                                    ss0.T = null;
                                    ss0.U = i5;
                                    ss0.X = 2;
                                    Object objM = us0.m(c8184uS0, false, true, ss0);
                                    if (objM == xu) {
                                        return xu;
                                    }
                                    interfaceC0460Ek1 = c0772Hk1;
                                    obj = objM;
                                    i2 = i5;
                                    ds0 = new BS0(AS0.a((AS0) obj, i2, null, 13));
                                    interfaceC0460Ek2 = interfaceC0460Ek1;
                                } else {
                                    ds0 = new CS0(abstractC8292urA, i5, listH);
                                    interfaceC0460Ek2 = c0772Hk1;
                                }
                            } else {
                                ds0 = new DS0(2);
                                interfaceC0460Ek2 = c0772Hk1;
                            }
                        }
                    } else {
                        ds0 = new DS0(7);
                        interfaceC0460Ek2 = c0772Hk1;
                    }
                }
            }
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return ds0;
        } catch (Throwable th3) {
            interfaceC0460Ek1 = c0772Hk1;
            th = th3;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    public final synchronized void o(String str, boolean z) {
        k.a(str, z);
        m = System.nanoTime();
        C2020Tk2 c2020Tk2 = l;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            l = AbstractC5030if3.f(b, null, 0, new TS0(2, null), 3);
        }
    }
}

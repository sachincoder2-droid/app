package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class HB {
    public static volatile boolean e;
    public static volatile Context f;
    public static final C2544Yl2 h;
    public static final ZN1 i;
    public static final C2544Yl2 j;
    public static final ZN1 k;
    public static final HC l;
    public static C2020Tk2 m;
    public static volatile long n;
    public static volatile long o;
    public static long p;
    public static final Set q;
    public static final ConcurrentHashMap r;
    public static String s;
    public static boolean t;
    public static final List u;
    public static long v;
    public static final HB a = new HB();
    public static final EnumC4366gB b = EnumC4366gB.HARD;
    public static final C3639dU c = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static final C0772Hk1 d = AbstractC9162y53.a();
    public static final XW2 g = AbstractC9048xf3.b(System.nanoTime());

    static {
        C2544Yl2 c2544Yl2A = U63.a(null);
        h = c2544Yl2A;
        i = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(new C7847tB());
        j = c2544Yl2A2;
        k = new ZN1(c2544Yl2A2);
        l = new HC();
        p = 1L;
        q = Collections.synchronizedSet(new HashSet());
        r = new ConcurrentHashMap();
        u = AbstractC6820pM.i("carrom_status", "carrom_play_for_me", "carrom_suggest");
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0250  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:129:0x0314 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x0316  */
    /* JADX WARN: Code duplicated, block: B:131:0x0318  */
    /* JADX WARN: Code duplicated, block: B:133:0x031c  */
    /* JADX WARN: Code duplicated, block: B:134:0x031e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0348  */
    public static final void a(TF1 tf1) {
        XI1 xi1;
        String str;
        FW1 fw1;
        String str2;
        String str3;
        String str4;
        String strE;
        Object next;
        C7147qa2 c7147qa2;
        Object nu1;
        C6879pa2 c6879pa2;
        Integer numA;
        int i2;
        int i3;
        HB hb = a;
        C5730lH1 c5730lH1D = d();
        if (c5730lH1D == null || (xi1 = ((C5998mH1) c5730lH1D.e.O.getValue()).a) == null || (str = xi1.a) == null) {
            return;
        }
        FW1 fw2 = tf1.b;
        C7147qa2 c7147qa3 = null;
        if (fw2 == null || !AbstractC2894ag3.b(fw2.b, "carrom")) {
            s = null;
            return;
        }
        C3834eC c3834eCD = Cg3.d(fw2, str);
        C8201uW1 c8201uW1 = c3834eCD.e;
        String str5 = c8201uW1 != null ? c8201uW1.b : null;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = "dost";
        if (!AbstractC2894ag3.b(s, fw2.a)) {
            HC hc = l;
            hc.c();
            r.clear();
            C2544Yl2 c2544Yl2 = j;
            C7847tB c7847tB = new C7847tB();
            c2544Yl2.getClass();
            c2544Yl2.j(null, c7847tB);
            if (c3834eCD.a()) {
                c(true);
            }
            if (c3834eCD.a() && (i3 = c3834eCD.q) != 0) {
                boolean z = i3 == 10;
                String string = AbstractC5868ln2.s0(str5).toString();
                if (string.length() == 0 || Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(string).find()) {
                    string = "dost";
                }
                hc.a("[SYSTEM EVENT - dost ke saath carrom] " + AbstractC7055qD2.k(string, " ke phone pe Carrom ka ", z ? "naya" : "purana", " version hai: ye game is phone pe nahi khel sakte, dono phone pe shot ka hisaab alag aayega (koi shot nahi gaya). Dono phone update karo, phir dobara khelo.") + " Boss ko seedhe shabdon me batao. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Koi tool mat chalao.", false);
                hb.k();
                String str7 = fw2.a;
                String lowerCase = AbstractC1329Mu.n(c3834eCD.q).toLowerCase(Locale.ROOT);
                String strP0 = AbstractC5868ln2.p0(60, fw2.d);
                StringBuilder sbN = AbstractC0094Ax.n("room ", str7, " refused: ", lowerCase, " (");
                sbN.append(strP0);
                sbN.append(")");
                m(sbN.toString());
            }
        }
        Qg3 qg3 = tf1.a;
        if (!(qg3 instanceof C8469vW1)) {
            fw2 = fw2;
            if (qg3 instanceof AW1 ? true : qg3 instanceof C8737wW1) {
                fw1 = fw2;
                if (AbstractC2894ag3.b(s, fw1.a) && t && !c3834eCD.a() && c3834eCD.j != null) {
                    C7397rW1 c7397rW1 = (C7397rW1) AbstractC6552oM.S(fw1.g);
                    boolean z2 = (c7397rW1 != null ? c7397rW1.f : null) != null;
                    if (c3834eCD.q != 0) {
                        HC hc2 = l;
                        String string2 = AbstractC5868ln2.s0(str5).toString();
                        if (string2.length() != 0 && !Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(string2).find()) {
                            str6 = string2;
                        }
                        hc2.a("[SYSTEM EVENT - dost ke saath carrom] Game ruk gayi, koi nahi jeeta: " + str6 + " ke phone pe Carrom ka alag version hai. Dono phone update karo, phir dobara khelo. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Koi tool mat chalao.", true);
                        hb.k();
                    } else if (!z2) {
                        String string3 = AbstractC5868ln2.s0(str5).toString();
                        if (string3.length() != 0 && !Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(string3).find()) {
                            str6 = string3;
                        }
                        int iC = AbstractC0094Ax.C(c3834eCD.j.a);
                        if (iC != 0) {
                            if (iC == 1) {
                                strE = AbstractC6079mb1.f("[SYSTEM EVENT - dost ke saath carrom] Game khatam: ", str6, " jeet gaye (", c3834eCD.j.b, "). Boss ko halki tasalli do. ");
                            } else if (iC == 2) {
                                str2 = c3834eCD.j.b;
                                str3 = "[SYSTEM EVENT - dost ke saath carrom] Game ruk gayi (";
                                str4 = "), koi nahi jeeta. ";
                            } else {
                                if (iC != 3) {
                                    throw new C6288nN();
                                }
                                str2 = c3834eCD.j.b;
                                str3 = "[SYSTEM EVENT - dost ke saath carrom] Game khatam (";
                                str4 = "). ";
                            }
                            l.a(AbstractC3708dj.j(strE, "Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Koi tool mat chalao."), true);
                            hb.k();
                        } else {
                            str2 = c3834eCD.j.b;
                            str3 = "[SYSTEM EVENT - dost ke saath carrom] Game khatam: Boss jeet gaye (";
                            str4 = "). Ek line me badhai do. ";
                        }
                        strE = AbstractC6079mb1.e(str3, str2, str4);
                        l.a(AbstractC3708dj.j(strE, "Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Koi tool mat chalao."), true);
                        hb.k();
                    }
                }
            }
            s = fw1.a;
            t = c3834eCD.a();
        }
        C7397rW1 c7397rW2 = ((C8469vW1) qg3).a;
        String strK = AbstractC6494o8.k(fw2.a, c7397rW2.a, "#");
        boolean zRemove = q.remove(strK);
        String str8 = c7397rW2.b;
        String string4 = str8 != null ? AbstractC5868ln2.s0(str8).toString() : null;
        boolean zB = AbstractC2894ag3.b(AbstractC2894ag3.b(string4, "0") ? 0 : AbstractC2894ag3.b(string4, "1") ? 1 : null, c3834eCD.c);
        if (!zB) {
            try {
                C9203yF c9203yF = C9203yF.a;
                InterfaceC0035Ai0 interfaceC0035Ai0 = C9203yF.y;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
            } catch (Throwable unused) {
            }
        }
        int i4 = c7397rW2.a;
        YB yb = (YB) r.remove(strK);
        Iterator it = fw2.g.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C7397rW1) next).a != i4);
        C7397rW1 c7397rW3 = (C7397rW1) next;
        if (c7397rW3 != null) {
            String str9 = c7397rW3.b;
            String string5 = str9 != null ? AbstractC5868ln2.s0(str9).toString() : null;
            Integer num = AbstractC2894ag3.b(string5, "0") ? 0 : AbstractC2894ag3.b(string5, "1") ? 1 : null;
            if (num != null) {
                int iIntValue = num.intValue();
                String str10 = c7397rW3.c;
                if (yb == null || !AbstractC2894ag3.b(yb.c, str10)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : fw2.g) {
                        if (((C7397rW1) obj).a < i4) {
                            arrayList.add(obj);
                        }
                    }
                    C3032bC c3032bCF = Bg3.f(fw2.a, arrayList);
                    if (c3032bCF.b) {
                        try {
                            nu1 = new JSONObject(str10);
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        JSONObject jSONObject = (JSONObject) nu1;
                        if (jSONObject == null || (numA = AbstractC9331yi3.a("x", jSONObject)) == null) {
                            c6879pa2 = null;
                        } else {
                            int iIntValue2 = numA.intValue();
                            Integer numA2 = AbstractC9331yi3.a("angle", jSONObject);
                            if (numA2 != null) {
                                int iIntValue3 = numA2.intValue();
                                Integer numA3 = AbstractC9331yi3.a("power", jSONObject);
                                if (numA3 != null) {
                                    c6879pa2 = new C6879pa2(iIntValue2, iIntValue3, numA3.intValue());
                                    if (!c6879pa2.a()) {
                                        c6879pa2 = null;
                                    }
                                } else {
                                    c6879pa2 = null;
                                }
                            } else {
                                c6879pa2 = null;
                            }
                        }
                        if (c6879pa2 != null) {
                            List list = C4906iC.a;
                            AbstractC4638hC abstractC4638hCA = C4906iC.a(c3032bCF.a, iIntValue, c6879pa2, true);
                            C4102fC c4102fC = abstractC4638hCA instanceof C4102fC ? (C4102fC) abstractC4638hCA : null;
                            if (c4102fC != null) {
                                long j2 = p;
                                p = 1 + j2;
                                C7414ra2 c7414ra2 = c4102fC.b;
                                C6879pa2 c6879pa3 = c7414ra2.b;
                                C8711wQ c8711wQ = c4102fC.c;
                                c7147qa3 = new C7147qa2(j2, iIntValue, c6879pa3, (ArrayList) ((List) c8711wQ.g), (ArrayList) ((List) c8711wQ.h), (ArrayList) ((List) c8711wQ.e), (ArrayList) ((List) c8711wQ.f), c7414ra2, c7397rW3.e, (List) c8711wQ.i);
                            }
                        }
                    }
                    hb = hb;
                    fw2 = fw2;
                    c7147qa2 = null;
                } else {
                    long j3 = p;
                    p = j3 + 1;
                    C4102fC c4102fC2 = yb.g;
                    C7414ra2 c7414ra3 = c4102fC2.b;
                    C6879pa2 c6879pa4 = c7414ra3.b;
                    C8711wQ c8711wQ2 = c4102fC2.c;
                    c7147qa2 = new C7147qa2(j3, iIntValue, c6879pa4, (ArrayList) ((List) c8711wQ2.g), (ArrayList) ((List) c8711wQ2.h), (ArrayList) ((List) c8711wQ2.e), (ArrayList) ((List) c8711wQ2.f), c7414ra3, c7397rW3.e, (List) c8711wQ2.i);
                    hb = hb;
                    fw2 = fw2;
                }
            } else {
                hb = hb;
                fw2 = fw2;
                c7147qa2 = null;
            }
            if (c7147qa2 != null) {
                C2544Yl2 c2544Yl3 = j;
                c2544Yl3.j(null, C7847tB.a((C7847tB) c2544Yl3.getValue(), false, false, null, 0, null, c7147qa2, 31));
                o = c7147qa2.a() + System.currentTimeMillis();
                if (!zRemove) {
                    if (!zB) {
                        i2 = 4;
                    } else if (c7397rW2.e) {
                        i2 = 3;
                    } else {
                        i2 = 1;
                    }
                    l.b(Gg3.f(Gg3.j(i2, str5), c7147qa2.h), Gg3.g(c3834eCD.f, c3834eCD.b(), str5), c3834eCD.f.b(), true);
                    hb.k();
                }
            }
            if (c3834eCD.a()) {
                c(false);
            }
        }
        c7147qa2 = c7147qa3;
        if (c7147qa2 != null) {
            C2544Yl2 c2544Yl4 = j;
            c2544Yl4.j(null, C7847tB.a((C7847tB) c2544Yl4.getValue(), false, false, null, 0, null, c7147qa2, 31));
            o = c7147qa2.a() + System.currentTimeMillis();
            if (!zRemove) {
                if (!zB) {
                    i2 = 4;
                } else if (c7397rW2.e) {
                    i2 = 3;
                } else {
                    i2 = 1;
                }
                l.b(Gg3.f(Gg3.j(i2, str5), c7147qa2.h), Gg3.g(c3834eCD.f, c3834eCD.b(), str5), c3834eCD.f.b(), true);
                hb.k();
            }
        }
        if (c3834eCD.a()) {
            c(false);
        }
        fw1 = fw2;
        s = fw1.a;
        t = c3834eCD.a();
    }

    public static boolean b() {
        C3834eC c3834eC = (C3834eC) h.getValue();
        return c3834eC != null && c3834eC.a();
    }

    public static void c(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - v >= 60000) {
            v = jCurrentTimeMillis;
            try {
                C7051qC2 c7051qC2 = C7051qC2.a;
                C7051qC2.a(u);
            } catch (Throwable unused) {
            }
        }
    }

    public static C5730lH1 d() {
        Context context = f;
        if (context != null) {
            return C5730lH1.Y.k(context);
        }
        return null;
    }

    public static C7579sB e(AbstractC9321yg3 abstractC9321yg3, YB yb) {
        C2544Yl2 c2544Yl2 = j;
        C7847tB c7847tBA = C7847tB.a((C7847tB) c2544Yl2.getValue(), false, false, null, 0, abstractC9321yg3, null, 47);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c7847tBA);
        return new C7579sB(abstractC9321yg3, yb);
    }

    public static Object i(String str, InterfaceC4174fU interfaceC4174fU) {
        C5730lH1 c5730lH1D = d();
        if (c5730lH1D == null) {
            return PF1.a;
        }
        FW1 fw1 = (FW1) c5730lH1D.i.O.getValue();
        return fw1 == null ? new OF1("room_closed") : c5730lH1D.K(str, fw1.a, interfaceC4174fU);
    }

    public static void m(String str) {
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("PLAY carrom " + str);
        } catch (Throwable unused) {
        }
    }

    public final void f(Context context) {
        if (e) {
            return;
        }
        synchronized (this) {
            if (e) {
                return;
            }
            e = true;
            f = context.getApplicationContext();
            LH1.a.a("carrom", C4634hB.b);
            C5730lH1 c5730lH1K = C5730lH1.Y.k(context.getApplicationContext());
            C3639dU c3639dU = c;
            AbstractC5030if3.f(c3639dU, null, 0, new C8919xB(c5730lH1K, null), 3);
            AbstractC5030if3.f(c3639dU, null, 0, new C9187yB(c5730lH1K, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(C6879pa2 c6879pa2, boolean z, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9455zB c9455zB;
        C0772Hk1 c0772Hk1;
        boolean z2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        if (interfaceC4174fU instanceof C9455zB) {
            c9455zB = (C9455zB) interfaceC4174fU;
            int i2 = c9455zB.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9455zB.X = i2 - Integer.MIN_VALUE;
            } else {
                c9455zB = new C9455zB(this, interfaceC4174fU);
            }
        } else {
            c9455zB = new C9455zB(this, interfaceC4174fU);
        }
        Object obj = c9455zB.V;
        XU xu = XU.O;
        int i3 = c9455zB.X;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                c9455zB.R = c6879pa2;
                c0772Hk1 = d;
                c9455zB.S = c0772Hk1;
                z2 = false;
                c9455zB.T = false;
                c9455zB.U = z;
                c9455zB.X = 1;
                if (c0772Hk1.d(c9455zB, null) == xu) {
                    return xu;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c9455zB.R;
                    try {
                        Gg3.i(obj);
                        C7579sB c7579sB = (C7579sB) obj;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return c7579sB;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                z = c9455zB.U;
                boolean z3 = c9455zB.T;
                C0772Hk1 c0772Hk2 = c9455zB.S;
                C6879pa2 c6879pa3 = (C6879pa2) c9455zB.R;
                Gg3.i(obj);
                c0772Hk1 = c0772Hk2;
                z2 = z3;
                c6879pa2 = c6879pa3;
            }
            HB hb = a;
            c9455zB.R = c0772Hk1;
            c9455zB.S = null;
            c9455zB.X = 2;
            Object objH = hb.h(c6879pa2, z2, z, c9455zB);
            if (objH == xu) {
                return xu;
            }
            C0772Hk1 c0772Hk3 = c0772Hk1;
            obj = objH;
            interfaceC0460Ek1 = c0772Hk3;
            C7579sB c7579sB2 = (C7579sB) obj;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return c7579sB2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek1 = c0772Hk1;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x016e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0170  */
    /* JADX WARN: Code duplicated, block: B:55:0x0174  */
    /* JADX WARN: Code duplicated, block: B:56:0x017e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0186  */
    /* JADX WARN: Code duplicated, block: B:59:0x0188  */
    /* JADX WARN: Code duplicated, block: B:61:0x0190  */
    /* JADX WARN: Code duplicated, block: B:62:0x0192  */
    /* JADX WARN: Code duplicated, block: B:64:0x0196  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01df  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x020c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x023d  */
    /* JADX WARN: Code duplicated, block: B:93:0x026a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [Yl2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [Yl2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [Yl2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    public final Object h(C6879pa2 c6879pa2, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        AB ab;
        ?? r13;
        C5730lH1 c5730lH1;
        HB hb;
        boolean z3;
        YB yb;
        HB hb2;
        SF1 sf1;
        boolean z4;
        C6776pB c6776pB;
        AbstractC9321yg3 c7311rB;
        C4513gj1 c4513gj1;
        String str;
        String lowerCase;
        if (interfaceC4174fU instanceof AB) {
            ab = (AB) interfaceC4174fU;
            int i2 = ab.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ab.W = i2 - Integer.MIN_VALUE;
            } else {
                ab = new AB(this, interfaceC4174fU);
            }
        } else {
            ab = new AB(this, interfaceC4174fU);
        }
        AB ab2 = ab;
        Object obj = ab2.U;
        XU xu = XU.O;
        int i3 = ab2.W;
        C6776pB c6776pB2 = C6776pB.b;
        Set set = q;
        ?? r10 = j;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    z3 = ab2.T;
                    c5730lH1 = (C5730lH1) ab2.S;
                    HB hb3 = ab2.R;
                    Gg3.i(obj);
                    hb = hb3;
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    yb = (YB) ab2.S;
                    hb2 = ab2.R;
                    Gg3.i(obj);
                    r13 = r10;
                    r10 = r10;
                }
                sf1 = (SF1) obj;
                C7847tB c7847tBA = C7847tB.a((C7847tB) r13.getValue(), false, false, null, 0, null, null, 62);
                r13.getClass();
                r13.j(null, c7847tBA);
                z4 = sf1 instanceof QF1;
                c6776pB = C6776pB.c;
                if (z4) {
                    c7311rB = null;
                } else if (sf1 instanceof OF1) {
                    c7311rB = new C7311rB(((OF1) sf1).a);
                } else if (AbstractC2894ag3.b(sf1, PF1.a)) {
                    c7311rB = c6776pB2;
                } else if (AbstractC2894ag3.b(sf1, PF1.b)) {
                    c7311rB = c6776pB;
                } else {
                    if (sf1 instanceof RF1) {
                        throw new C6288nN();
                    }
                    c7311rB = new C7311rB(((RF1) sf1).a);
                }
                if (c7311rB != null) {
                    C7847tB c7847tBA2 = C7847tB.a((C7847tB) r13.getValue(), false, false, null, -1, null, null, 35);
                    r13.getClass();
                    r13.j(null, c7847tBA2);
                    hb2.getClass();
                    c(false);
                    int i4 = yb.b;
                    c4513gj1 = yb.e;
                    if (c4513gj1 != null || (str = c4513gj1.b) == null) {
                        str = "-";
                    }
                    StringBuilder sbH = AbstractC6079mb1.h("shot sent seq=", i4, " turn=");
                    sbH.append(yb.f);
                    sbH.append(" by_maya=");
                    sbH.append(yb.h);
                    sbH.append(" end=");
                    sbH.append(str);
                    m(sbH.toString());
                    return new C7579sB(null, yb);
                }
                StringBuilder sbI = AbstractC6079mb1.i(yb.a, "#");
                int i5 = yb.b;
                sbI.append(i5);
                set.remove(sbI.toString());
                hb2.getClass();
                if (c7311rB instanceof C7044qB) {
                    lowerCase = AbstractC1329Mu.n(((C7044qB) c7311rB).a).toLowerCase(Locale.ROOT);
                } else if (c7311rB instanceof C7311rB) {
                    lowerCase = ((C7311rB) c7311rB).a;
                } else if (c7311rB.equals(c6776pB2)) {
                    lowerCase = "offline";
                } else if (c7311rB.equals(c6776pB)) {
                    lowerCase = "timeout";
                } else {
                    if (c7311rB.equals(C6776pB.a)) {
                        throw new C6288nN();
                    }
                    lowerCase = "bot";
                }
                StringBuilder sbL = AbstractC1329Mu.l("shot refused ", i5, lowerCase, " seq=", " by_maya=");
                sbL.append(yb.h);
                m(sbL.toString());
                return e(c7311rB, yb);
            }
            Gg3.i(obj);
            C5730lH1 c5730lH1D = d();
            if (c5730lH1D == null) {
                return e(c6776pB2, null);
            }
            XI1 xi1 = ((C5998mH1) c5730lH1D.e.O.getValue()).a;
            String str2 = xi1 != null ? xi1.a : null;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            FW1 fw1 = (FW1) c5730lH1D.i.O.getValue();
            AX ax = AbstractC5651l00.a;
            BB bb = new BB(fw1, str3, c6879pa2, z, null);
            ab2.R = this;
            ab2.S = c5730lH1D;
            ab2.T = z2;
            ab2.W = 1;
            Object objH = AbstractC5030if3.h(ax, bb, ab2);
            if (objH == xu) {
                return xu;
            }
            c5730lH1 = c5730lH1D;
            hb = this;
            obj = objH;
            z3 = z2;
            AbstractC2764aC abstractC2764aC = (AbstractC2764aC) obj;
            if (abstractC2764aC instanceof ZB) {
                C7044qB c7044qB = new C7044qB(((ZB) abstractC2764aC).a);
                hb.getClass();
                return e(c7044qB, null);
            }
            YB yb2 = (YB) abstractC2764aC;
            C7847tB c7847tBA3 = C7847tB.a((C7847tB) r10.getValue(), true, false, null, 0, null, null, 62);
            r10.getClass();
            r10.j(null, c7847tBA3);
            int i6 = yb2.b;
            String str4 = yb2.a;
            if (z3) {
                set.add(str4 + "#" + i6);
            }
            r.put(str4 + "#" + i6, yb2);
            String str5 = yb2.a;
            int i7 = yb2.b;
            String str6 = yb2.c;
            String str7 = yb2.d;
            boolean z5 = yb2.h;
            C4513gj1 c4513gj2 = yb2.e;
            String str8 = yb2.f;
            ab2.R = hb;
            ab2.S = yb2;
            ab2.W = 2;
            HB hb4 = hb;
            r13 = r10;
            String str9 = str8;
            try {
                Object objJ = c5730lH1.J(str5, i7, str6, str7, z5, c4513gj2, str9, ab2);
                if (objJ == xu) {
                    return xu;
                }
                yb = yb2;
                hb2 = hb4;
                obj = objJ;
                r10 = str9;
                r13 = r13;
                sf1 = (SF1) obj;
                C7847tB c7847tBA4 = C7847tB.a((C7847tB) r13.getValue(), false, false, null, 0, null, null, 62);
                r13.getClass();
                r13.j(null, c7847tBA4);
                z4 = sf1 instanceof QF1;
                c6776pB = C6776pB.c;
                if (z4) {
                    c7311rB = null;
                } else if (sf1 instanceof OF1) {
                    c7311rB = new C7311rB(((OF1) sf1).a);
                } else if (AbstractC2894ag3.b(sf1, PF1.a)) {
                    c7311rB = c6776pB2;
                } else if (AbstractC2894ag3.b(sf1, PF1.b)) {
                    c7311rB = c6776pB;
                } else {
                    if (sf1 instanceof RF1) {
                        throw new C6288nN();
                    }
                    c7311rB = new C7311rB(((RF1) sf1).a);
                }
                if (c7311rB != null) {
                    C7847tB c7847tBA5 = C7847tB.a((C7847tB) r13.getValue(), false, false, null, -1, null, null, 35);
                    r13.getClass();
                    r13.j(null, c7847tBA5);
                    hb2.getClass();
                    c(false);
                    int i8 = yb.b;
                    c4513gj1 = yb.e;
                    if (c4513gj1 != null) {
                        str = "-";
                    } else {
                        str = "-";
                    }
                    StringBuilder sbH2 = AbstractC6079mb1.h("shot sent seq=", i8, " turn=");
                    sbH2.append(yb.f);
                    sbH2.append(" by_maya=");
                    sbH2.append(yb.h);
                    sbH2.append(" end=");
                    sbH2.append(str);
                    m(sbH2.toString());
                    return new C7579sB(null, yb);
                }
                StringBuilder sbI2 = AbstractC6079mb1.i(yb.a, "#");
                int i9 = yb.b;
                sbI2.append(i9);
                set.remove(sbI2.toString());
                hb2.getClass();
                if (c7311rB instanceof C7044qB) {
                    lowerCase = AbstractC1329Mu.n(((C7044qB) c7311rB).a).toLowerCase(Locale.ROOT);
                } else if (c7311rB instanceof C7311rB) {
                    lowerCase = ((C7311rB) c7311rB).a;
                } else if (c7311rB.equals(c6776pB2)) {
                    lowerCase = "offline";
                } else if (c7311rB.equals(c6776pB)) {
                    lowerCase = "timeout";
                } else {
                    if (c7311rB.equals(C6776pB.a)) {
                        throw new C6288nN();
                    }
                    lowerCase = "bot";
                }
                StringBuilder sbL2 = AbstractC1329Mu.l("shot refused ", i9, lowerCase, " seq=", " by_maya=");
                sbL2.append(yb.h);
                m(sbL2.toString());
                return e(c7311rB, yb);
            } catch (Throwable th) {
                th = th;
                C7847tB c7847tBA6 = C7847tB.a((C7847tB) r13.getValue(), false, false, null, 0, null, null, 62);
                r13.getClass();
                r13.j(null, c7847tBA6);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            r13 = r10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00f9 A[Catch: all -> 0x005f, TryCatch #3 {all -> 0x005f, blocks: (B:27:0x005a, B:61:0x00ef, B:63:0x00f9, B:64:0x0104, B:66:0x0108, B:91:0x01b0, B:36:0x0080, B:38:0x0086, B:39:0x008e, B:41:0x009c, B:45:0x00a4, B:53:0x00c1, B:54:0x00cc, B:56:0x00e1, B:48:0x00b5), top: B:100:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0104 A[Catch: all -> 0x005f, TryCatch #3 {all -> 0x005f, blocks: (B:27:0x005a, B:61:0x00ef, B:63:0x00f9, B:64:0x0104, B:66:0x0108, B:91:0x01b0, B:36:0x0080, B:38:0x0086, B:39:0x008e, B:41:0x009c, B:45:0x00a4, B:53:0x00c1, B:54:0x00cc, B:56:0x00e1, B:48:0x00b5), top: B:100:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0108 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #3 {all -> 0x005f, blocks: (B:27:0x005a, B:61:0x00ef, B:63:0x00f9, B:64:0x0104, B:66:0x0108, B:91:0x01b0, B:36:0x0080, B:38:0x0086, B:39:0x008e, B:41:0x009c, B:45:0x00a4, B:53:0x00c1, B:54:0x00cc, B:56:0x00e1, B:48:0x00b5), top: B:100:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0143  */
    /* JADX WARN: Code duplicated, block: B:74:0x0165 A[Catch: all -> 0x016f, TryCatch #4 {all -> 0x016f, blocks: (B:72:0x0146, B:74:0x0165, B:78:0x0171), top: B:101:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0171 A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #4 {all -> 0x016f, blocks: (B:72:0x0146, B:74:0x0165, B:78:0x0171), top: B:101:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0180 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x0181  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b0 A[Catch: all -> 0x005f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x005f, blocks: (B:27:0x005a, B:61:0x00ef, B:63:0x00f9, B:64:0x0104, B:66:0x0108, B:91:0x01b0, B:36:0x0080, B:38:0x0086, B:39:0x008e, B:41:0x009c, B:45:0x00a4, B:53:0x00c1, B:54:0x00cc, B:56:0x00e1, B:48:0x00b5), top: B:100:0x002b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0060: MOVE (r1 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:30:0x0060 */
    /* JADX WARN: Type inference failed for: r0v5, types: [Ek1, Hk1] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r11v4, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [CB, fU] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [HB] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r6v5, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object j(boolean z, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        ?? cb;
        Object obj;
        boolean z2;
        ?? r11;
        Object objB;
        C7579sB c7579sBE;
        C3834eC c3834eC;
        Integer num;
        ?? r6;
        HA ha;
        boolean z3;
        ?? r1;
        ?? r12;
        if (interfaceC4174fU instanceof CB) {
            CB cb2 = (CB) interfaceC4174fU;
            int i2 = cb2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cb2.V = i2 - Integer.MIN_VALUE;
                cb = cb2;
            } else {
                cb = new CB(this, interfaceC4174fU);
            }
        } else {
            cb = new CB(this, interfaceC4174fU);
        }
        Object objH = cb.T;
        XU xu = XU.O;
        int i3 = cb.V;
        ?? r5 = a;
        try {
            try {
                if (i3 == 0) {
                    Gg3.i(objH);
                    ?? r0 = d;
                    cb.S = r0;
                    z2 = z;
                    cb.R = z2;
                    cb.V = 1;
                    if (r0.d(cb, null) == xu) {
                        return xu;
                    }
                    r11 = r0;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                z2 = cb.R;
                                r6 = cb.S;
                                try {
                                    Gg3.i(objH);
                                    r6 = r6;
                                    ha = (HA) objH;
                                    try {
                                        C2544Yl2 c2544Yl2 = j;
                                        C7847tB c7847tBA = C7847tB.a((C7847tB) c2544Yl2.getValue(), false, false, null, 0, null, null, 61);
                                        c2544Yl2.getClass();
                                        c2544Yl2.j(null, c7847tBA);
                                        if (ha == null) {
                                            c7579sBE = e(C6776pB.a, null);
                                            r12 = r6;
                                        } else {
                                            C6879pa2 c6879pa2 = ha.a;
                                            cb.S = r6;
                                            cb.R = z2;
                                            cb.V = 4;
                                            objH = r5.h(c6879pa2, true, z2, cb);
                                            if (objH == xu) {
                                                return xu;
                                            }
                                            z3 = z2;
                                            r1 = r6;
                                        }
                                        ((C0772Hk1) r12).f(null);
                                        return c7579sBE;
                                    } catch (Throwable th) {
                                        th = th;
                                        cb = r6;
                                        ((C0772Hk1) cb).f(null);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    C2544Yl2 c2544Yl3 = j;
                                    C7847tB c7847tBA2 = C7847tB.a((C7847tB) c2544Yl3.getValue(), false, false, null, 0, null, null, 61);
                                    c2544Yl3.getClass();
                                    c2544Yl3.j(null, c7847tBA2);
                                    throw th;
                                }
                            }
                            if (i3 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z3 = cb.R;
                            InterfaceC0460Ek1 interfaceC0460Ek1 = cb.S;
                            Gg3.i(objH);
                            r1 = interfaceC0460Ek1;
                            c7579sBE = (C7579sB) objH;
                            if (c7579sBE.a == null && z3) {
                                l.d();
                            }
                            r12 = r1;
                            ((C0772Hk1) r12).f(null);
                            return c7579sBE;
                        }
                        z2 = cb.R;
                        r11 = cb.S;
                        Gg3.i(objH);
                        c3834eC = (C3834eC) h.getValue();
                        if (c3834eC == null) {
                            c7579sBE = e(new C7044qB(1), null);
                            r12 = r11;
                        } else {
                            num = c3834eC.c;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                C2544Yl2 c2544Yl4 = j;
                                C7847tB c7847tBA3 = C7847tB.a((C7847tB) c2544Yl4.getValue(), false, true, null, 0, null, null, 61);
                                c2544Yl4.getClass();
                                c2544Yl4.j(null, c7847tBA3);
                                try {
                                    AX ax = AbstractC5651l00.a;
                                    DB db = new DB(c3834eC, iIntValue, null);
                                    cb.S = r11;
                                    cb.R = z2;
                                    cb.V = 3;
                                    objH = AbstractC5030if3.h(ax, db, cb);
                                    if (objH == xu) {
                                        return xu;
                                    }
                                    r6 = r11;
                                    ha = (HA) objH;
                                    C2544Yl2 c2544Yl5 = j;
                                    C7847tB c7847tBA4 = C7847tB.a((C7847tB) c2544Yl5.getValue(), false, false, null, 0, null, null, 61);
                                    c2544Yl5.getClass();
                                    c2544Yl5.j(null, c7847tBA4);
                                    if (ha == null) {
                                        c7579sBE = e(C6776pB.a, null);
                                        r12 = r6;
                                    } else {
                                        C6879pa2 c6879pa3 = ha.a;
                                        cb.S = r6;
                                        cb.R = z2;
                                        cb.V = 4;
                                        objH = r5.h(c6879pa3, true, z2, cb);
                                        if (objH == xu) {
                                            return xu;
                                        }
                                        z3 = z2;
                                        r1 = r6;
                                        c7579sBE = (C7579sB) objH;
                                        if (c7579sBE.a == null) {
                                            l.d();
                                        }
                                        r12 = r1;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    C2544Yl2 c2544Yl6 = j;
                                    C7847tB c7847tBA5 = C7847tB.a((C7847tB) c2544Yl6.getValue(), false, false, null, 0, null, null, 61);
                                    c2544Yl6.getClass();
                                    c2544Yl6.j(null, c7847tBA5);
                                    throw th;
                                }
                            } else {
                                c7579sBE = e(new C7044qB(2), null);
                                r12 = r11;
                            }
                        }
                        ((C0772Hk1) r12).f(null);
                        return c7579sBE;
                    }
                    z2 = cb.R;
                    InterfaceC0460Ek1 interfaceC0460Ek2 = cb.S;
                    Gg3.i(objH);
                    r11 = interfaceC0460Ek2;
                }
                C5730lH1 c5730lH1D = d();
                if (c5730lH1D == null) {
                    c7579sBE = e(C6776pB.b, null);
                    r12 = r11;
                } else {
                    XI1 xi1 = ((C5998mH1) c5730lH1D.e.O.getValue()).a;
                    String str = xi1 != null ? xi1.a : null;
                    if (str == null) {
                        str = "";
                    }
                    FW1 fw1 = (FW1) c5730lH1D.i.O.getValue();
                    int iD = Bg3.d(fw1, str);
                    if (iD == 0) {
                        iD = fw1.d() ? 8 : 0;
                    }
                    if (iD != 0) {
                        c7579sBE = e(new C7044qB(iD), null);
                        r12 = r11;
                    } else {
                        cb.S = r11;
                        cb.R = z2;
                        cb.V = 2;
                        long jCurrentTimeMillis = o - System.currentTimeMillis();
                        Object obj2 = UG2.a;
                        if (jCurrentTimeMillis > 0 && (objB = R03.b(jCurrentTimeMillis + ((long) 200), cb)) == xu) {
                            obj2 = objB;
                        }
                        if (obj2 == xu) {
                            return xu;
                        }
                        c3834eC = (C3834eC) h.getValue();
                        if (c3834eC == null) {
                            c7579sBE = e(new C7044qB(1), null);
                            r12 = r11;
                        } else {
                            num = c3834eC.c;
                            if (num != null) {
                                int iIntValue2 = num.intValue();
                                C2544Yl2 c2544Yl7 = j;
                                C7847tB c7847tBA6 = C7847tB.a((C7847tB) c2544Yl7.getValue(), false, true, null, 0, null, null, 61);
                                c2544Yl7.getClass();
                                c2544Yl7.j(null, c7847tBA6);
                                AX ax2 = AbstractC5651l00.a;
                                DB db2 = new DB(c3834eC, iIntValue2, null);
                                cb.S = r11;
                                cb.R = z2;
                                cb.V = 3;
                                objH = AbstractC5030if3.h(ax2, db2, cb);
                                if (objH == xu) {
                                    return xu;
                                }
                                r6 = r11;
                                ha = (HA) objH;
                                C2544Yl2 c2544Yl8 = j;
                                C7847tB c7847tBA7 = C7847tB.a((C7847tB) c2544Yl8.getValue(), false, false, null, 0, null, null, 61);
                                c2544Yl8.getClass();
                                c2544Yl8.j(null, c7847tBA7);
                                if (ha == null) {
                                    c7579sBE = e(C6776pB.a, null);
                                    r12 = r6;
                                } else {
                                    C6879pa2 c6879pa4 = ha.a;
                                    cb.S = r6;
                                    cb.R = z2;
                                    cb.V = 4;
                                    objH = r5.h(c6879pa4, true, z2, cb);
                                    if (objH == xu) {
                                        return xu;
                                    }
                                    z3 = z2;
                                    r1 = r6;
                                    c7579sBE = (C7579sB) objH;
                                    if (c7579sBE.a == null) {
                                        l.d();
                                    }
                                    r12 = r1;
                                }
                            } else {
                                c7579sBE = e(new C7044qB(2), null);
                                r12 = r11;
                            }
                        }
                    }
                }
                ((C0772Hk1) r12).f(null);
                return c7579sBE;
            } catch (Throwable th4) {
                th = th4;
                cb = obj;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final synchronized void k() {
        n = System.nanoTime();
        C2020Tk2 c2020Tk2 = m;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            m = AbstractC5030if3.f(c, null, 0, new EB(2, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(InterfaceC4174fU interfaceC4174fU) {
        FB fb;
        C3834eC c3834eC;
        Integer num;
        C3834eC c3834eC2;
        if (interfaceC4174fU instanceof FB) {
            fb = (FB) interfaceC4174fU;
            int i2 = fb.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fb.U = i2 - Integer.MIN_VALUE;
            } else {
                fb = new FB(this, interfaceC4174fU);
            }
        } else {
            fb = new FB(this, interfaceC4174fU);
        }
        Object obj = fb.S;
        XU xu = XU.O;
        int i3 = fb.U;
        C2544Yl2 c2544Yl2 = j;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C5730lH1 c5730lH1D = d();
                if (c5730lH1D == null) {
                    return null;
                }
                XI1 xi1 = ((C5998mH1) c5730lH1D.e.O.getValue()).a;
                String str = xi1 != null ? xi1.a : null;
                if (str == null) {
                    str = "";
                }
                if (Bg3.d((FW1) c5730lH1D.i.O.getValue(), str) != 0 || (c3834eC = (C3834eC) h.getValue()) == null || (num = c3834eC.c) == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                if (!c3834eC.h) {
                    return null;
                }
                C7847tB c7847tBA = C7847tB.a((C7847tB) c2544Yl2.getValue(), false, true, null, 0, null, null, 61);
                c2544Yl2.getClass();
                c2544Yl2.j(null, c7847tBA);
                AX ax = AbstractC5651l00.a;
                GB gb = new GB(c3834eC, iIntValue, null);
                fb.R = c3834eC;
                fb.U = 1;
                Object objH = AbstractC5030if3.h(ax, gb, fb);
                if (objH == xu) {
                    return xu;
                }
                c3834eC2 = c3834eC;
                obj = objH;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3834eC2 = fb.R;
                Gg3.i(obj);
            }
            HA ha = (HA) obj;
            C7847tB c7847tBA2 = C7847tB.a((C7847tB) c2544Yl2.getValue(), false, false, null, 0, null, null, 61);
            c2544Yl2.getClass();
            c2544Yl2.j(null, c7847tBA2);
            if (ha != null) {
                C7847tB c7847tBA3 = C7847tB.a((C7847tB) c2544Yl2.getValue(), false, false, ha.b, c3834eC2.g.size(), null, null, 51);
                c2544Yl2.getClass();
                c2544Yl2.j(null, c7847tBA3);
            }
            return ha;
        } catch (Throwable th) {
            C7847tB c7847tBA4 = C7847tB.a((C7847tB) c2544Yl2.getValue(), false, false, null, 0, null, null, 61);
            c2544Yl2.getClass();
            c2544Yl2.j(null, c7847tBA4);
            throw th;
        }
    }
}

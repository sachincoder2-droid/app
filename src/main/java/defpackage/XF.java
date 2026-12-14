package defpackage;

import android.content.Context;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class XF {
    public static volatile boolean e;
    public static volatile Context f;
    public static final C2544Yl2 j;
    public static final ZN1 k;
    public static final C2544Yl2 l;
    public static final ZN1 m;
    public static final IW1 n;
    public static C2020Tk2 o;
    public static volatile long p;
    public static final Set q;
    public static C3315cG r;
    public static long s;
    public static final Set t;
    public static final HashMap u;
    public static final List v;
    public static final XF a = new XF();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static final C0772Hk1 c = AbstractC9162y53.a();
    public static final C0772Hk1 d = AbstractC9162y53.a();
    public static final C3208br2 g = new C3208br2(C2921an.e0);
    public static final C3208br2 h = new C3208br2(C2921an.f0);
    public static final XW2 i = AbstractC9048xf3.b(System.nanoTime());

    static {
        C2544Yl2 c2544Yl2A = U63.a(null);
        j = c2544Yl2A;
        k = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(new IF(false, false, 0, -1, null, 0L));
        l = c2544Yl2A2;
        m = new ZN1(c2544Yl2A2);
        n = new IW1();
        q = Collections.synchronizedSet(new HashSet());
        t = Collections.synchronizedSet(new HashSet());
        u = new HashMap();
        v = AbstractC6820pM.i("chess_move", "chess_status", "play_move_for_me", "play_suggest");
    }

    public static final void a(List list) {
        String str;
        XF xf = a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ED0 ed0 = (ED0) it.next();
            if (ed0.c) {
                String str2 = ed0.b;
                if (str2 == null) {
                    str2 = ed0.a;
                }
                if (((HD0) u.put(str2, ed0.f)) != ed0.f) {
                    Set set = t;
                    if (set.contains(ed0.a) || ((str = ed0.b) != null && set.contains(str))) {
                        if (ed0.f.P) {
                            set.remove(ed0.a);
                            String str3 = ed0.b;
                            if (str3 != null) {
                                set.remove(str3);
                            }
                            int iOrdinal = ed0.f.ordinal();
                            if (iOrdinal == 3) {
                                n.a(AbstractC6642og3.i(ed0.e, ed0.d.b, true), false);
                                xf.n();
                                Context context = f;
                                if (context != null) {
                                    AbstractC5030if3.f(b, null, 0, new QF(context, null), 3);
                                }
                            } else if (iOrdinal == 4 || iOrdinal == 5) {
                                n.a(AbstractC6642og3.i(ed0.e, ed0.d.b, false), false);
                                xf.n();
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01a6  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(TF1 tf1) {
        XI1 xi1;
        String str;
        byte b2;
        String strConcat;
        Object next;
        String strD;
        OJ1 oj1;
        int i2;
        XF xf = a;
        C5730lH1 c5730lH1F = f();
        if (c5730lH1F == null || (xi1 = ((C5998mH1) c5730lH1F.e.O.getValue()).a) == null || (str = xi1.a) == null) {
            return;
        }
        FW1 fw1 = tf1.b;
        aiC = null;
        aiC = null;
        aiC = null;
        AI aiC = null;
        if (fw1 == null || !AbstractC2894ag3.b(fw1.b, "chess")) {
            r = null;
            return;
        }
        C3315cG c3315cGE = AbstractC4773hh3.e(fw1, str);
        C3315cG c3315cG = r;
        if (c3315cG == null || !AbstractC2894ag3.b(c3315cG.a, c3315cGE.a)) {
            c3315cG = null;
        }
        if (c3315cG == null) {
            n.b();
            if (c3315cGE.a()) {
                e(true);
            }
        }
        C8201uW1 c8201uW1 = c3315cGE.f;
        String str2 = c8201uW1 != null ? c8201uW1.b : null;
        if (str2 == null) {
            str2 = "";
        }
        Qg3 qg3 = tf1.a;
        if (qg3 instanceof C8469vW1) {
            C7397rW1 c7397rW1 = ((C8469vW1) qg3).a;
            boolean zRemove = q.remove(AbstractC6494o8.k(fw1.a, c7397rW1.a, "#"));
            boolean zB = AbstractC2894ag3.b(c7397rW1.b, c3315cGE.c);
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
            if (!zRemove) {
                int iC = AbstractC0094Ax.C(zB ? c7397rW1.e ? 2 : 1 : 3);
                if (iC == 0) {
                    strConcat = "Boss ne";
                } else if (iC == 1) {
                    strConcat = "Tumne Boss ki jagah (engine ki chuni chaal)";
                } else {
                    if (iC != 2) {
                        throw new C6288nN();
                    }
                    strConcat = AbstractC5040ih3.c(str2).concat(" ne");
                }
                int i3 = c7397rW1.a;
                List list = fw1.g;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((C7397rW1) obj).a < i3) {
                        arrayList.add(obj);
                    }
                }
                C2780aG c2780aGE = AbstractC4505gh3.e(arrayList);
                if (c2780aGE.b) {
                    Iterator it = fw1.g.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((C7397rW1) next).a != i3);
                    C7397rW1 c7397rW2 = (C7397rW1) next;
                    if (c7397rW2 != null && (strD = AbstractC5575kh3.d(c7397rW2.c)) != null && (i2 = (oj1 = c2780aGE.a.b).i(strD)) != 0) {
                        List list2 = MI.a;
                        aiC = MI.c(oj1, i2);
                    }
                }
                if (aiC != null) {
                    IW1 iw1 = n;
                    String strG = AbstractC5843lh3.g(aiC);
                    String strF = AbstractC5040ih3.f(c3315cGE.m, c3315cGE.l, c3315cGE.i, str2, c3315cGE.o);
                    byte b3 = c3315cGE.o != null;
                    synchronized (iw1) {
                        try {
                            iw1.b.h(new C5911ly1(strConcat, strG));
                            while (true) {
                                C8791wi c8791wi = iw1.b;
                                if (c8791wi.Q <= iw1.a) {
                                    break;
                                } else {
                                    c8791wi.o();
                                }
                            }
                            iw1.c++;
                            iw1.d = strF;
                            if (b3 != false) {
                                iw1.e = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    xf.n();
                }
            }
            if (c3315cGE.a()) {
                e(false);
            }
        } else if ((qg3 instanceof AW1 ? true : qg3 instanceof C8737wW1) && c3315cG != null) {
            if (c3315cG.a() && !c3315cGE.a() && c3315cGE.o != null) {
                CW1 cw1 = fw1.o;
                if ((cw1 != null ? cw1.c : null) == null) {
                    b2 = false;
                } else {
                    C7397rW1 c7397rW3 = (C7397rW1) AbstractC6552oM.S(fw1.g);
                    if ((c7397rW3 != null ? c7397rW3.f : null) != null) {
                        b2 = true;
                    } else {
                        b2 = false;
                    }
                }
                if (b2 == false) {
                    n.a("[SYSTEM EVENT - dost ke saath chess] " + AbstractC5040ih3.b(c3315cGE.o, str2) + " Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Ek-do chhoti lines me Boss se baat karo. Koi tool mat chalao.", true);
                    xf.n();
                }
            }
            if (c3315cG.r != 3 && c3315cGE.r == 3) {
                n.a("[SYSTEM EVENT - dost ke saath chess] " + AbstractC5040ih3.c(str2) + " ne draw offer kiya hai. Screen pe Accept / Decline hai; faisla Boss ka hai, tum khud kuch mat chuno. Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Koi tool mat chalao.", false);
                xf.n();
            }
        }
        r = c3315cGE;
    }

    public static boolean c() {
        C3315cG c3315cG = (C3315cG) j.getValue();
        return c3315cG != null && c3315cG.a();
    }

    public static Object d(boolean z, InterfaceC4174fU interfaceC4174fU) {
        C5730lH1 c5730lH1F = f();
        if (c5730lH1F == null) {
            return PF1.a;
        }
        FW1 fw1 = (FW1) c5730lH1F.i.O.getValue();
        return fw1 == null ? new OF1("room_closed") : C5730lH1.i(c5730lH1F, 0L, new F4(fw1.a, 2, z), interfaceC4174fU, 3);
    }

    public static void e(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - s >= 60000) {
            s = jCurrentTimeMillis;
            try {
                C7051qC2 c7051qC2 = C7051qC2.a;
                C7051qC2.a(v);
            } catch (Throwable unused) {
            }
        }
    }

    public static C5730lH1 f() {
        Context context = f;
        if (context != null) {
            return C5730lH1.Y.k(context);
        }
        return null;
    }

    public static DF g(AbstractC3969eh3 abstractC3969eh3, YF yf, AI ai) {
        C2544Yl2 c2544Yl2 = l;
        IF ifA = IF.a((IF) c2544Yl2.getValue(), false, false, 0, 0, abstractC3969eh3, System.currentTimeMillis(), 15);
        c2544Yl2.getClass();
        c2544Yl2.j(null, ifA);
        return new DF(abstractC3969eh3, yf, ai);
    }

    public static Object l(String str, InterfaceC4174fU interfaceC4174fU) {
        C5730lH1 c5730lH1F = f();
        if (c5730lH1F == null) {
            return PF1.a;
        }
        FW1 fw1 = (FW1) c5730lH1F.i.O.getValue();
        return fw1 == null ? new OF1("room_closed") : c5730lH1F.K(str, fw1.a, interfaceC4174fU);
    }

    public static void p(String str) {
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("PLAY chess " + str);
        } catch (Throwable unused) {
        }
    }

    public final void h(Context context) {
        if (e) {
            return;
        }
        synchronized (this) {
            if (e) {
                return;
            }
            e = true;
            f = context.getApplicationContext();
            LH1.a.a("chess", C4634hB.c);
            C5730lH1 c5730lH1K = C5730lH1.Y.k(context.getApplicationContext());
            C3639dU c3639dU = b;
            AbstractC5030if3.f(c3639dU, null, 0, new LF(c5730lH1K, null), 3);
            AbstractC5030if3.f(c3639dU, null, 0, new MF(c5730lH1K, null), 3);
            AbstractC5030if3.f(c3639dU, null, 0, new NF(c5730lH1K, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0132 A[Catch: all -> 0x013c, TryCatch #3 {all -> 0x013c, blocks: (B:60:0x0114, B:62:0x0132, B:66:0x013e), top: B:88:0x0114 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x013e A[Catch: all -> 0x013c, TRY_LEAVE, TryCatch #3 {all -> 0x013c, blocks: (B:60:0x0114, B:62:0x0132, B:66:0x013e), top: B:88:0x0114 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x014d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [Ek1, Hk1] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v2, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [OF, fU] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [XF] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r8v4, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r8v5 */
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
    public final Object i(boolean z, InterfaceC4174fU interfaceC4174fU) {
        ?? of;
        boolean z2;
        ?? r11;
        ?? r8;
        DF dfG;
        C2579Yu1 c2579Yu1;
        boolean z3;
        ?? r1;
        ?? r12;
        if (interfaceC4174fU instanceof OF) {
            OF of2 = (OF) interfaceC4174fU;
            int i2 = of2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                of2.V = i2 - Integer.MIN_VALUE;
                of = of2;
            } else {
                of = new OF(this, interfaceC4174fU);
            }
        } else {
            of = new OF(this, interfaceC4174fU);
        }
        Object objH = of.T;
        XU xu = XU.O;
        int i3 = of.V;
        ?? r5 = a;
        C2544Yl2 c2544Yl2 = l;
        try {
            try {
                if (i3 == 0) {
                    Gg3.i(objH);
                    ?? r0 = c;
                    of.S = r0;
                    z2 = z;
                    of.R = z2;
                    of.V = 1;
                    if (r0.d(of, null) == xu) {
                        return xu;
                    }
                    r11 = r0;
                } else {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            z2 = of.R;
                            r8 = of.S;
                            try {
                                Gg3.i(objH);
                                r8 = r8;
                                c2579Yu1 = (C2579Yu1) objH;
                                try {
                                    IF ifA = IF.a((IF) c2544Yl2.getValue(), false, false, 0, 0, null, 0L, 61);
                                    c2544Yl2.getClass();
                                    c2544Yl2.j(null, ifA);
                                    if (c2579Yu1 == null) {
                                        dfG = g(AF.a, null, null);
                                        r12 = r8;
                                    } else {
                                        int i4 = c2579Yu1.a;
                                        of.S = r8;
                                        of.R = z2;
                                        of.V = 3;
                                        objH = r5.k(i4, true, z2, of);
                                        if (objH == xu) {
                                            return xu;
                                        }
                                        z3 = z2;
                                        r1 = r8;
                                    }
                                    ((C0772Hk1) r12).f(null);
                                    return dfG;
                                } catch (Throwable th) {
                                    th = th;
                                    of = r8;
                                    ((C0772Hk1) of).f(null);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                IF ifA2 = IF.a((IF) c2544Yl2.getValue(), false, false, 0, 0, null, 0L, 61);
                                c2544Yl2.getClass();
                                c2544Yl2.j(null, ifA2);
                                throw th;
                            }
                        }
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z3 = of.R;
                        InterfaceC0460Ek1 interfaceC0460Ek1 = of.S;
                        Gg3.i(objH);
                        r1 = interfaceC0460Ek1;
                        dfG = (DF) objH;
                        if (dfG.a == null && z3) {
                            n.c();
                        }
                        r12 = r1;
                        ((C0772Hk1) r12).f(null);
                        return dfG;
                    }
                    z2 = of.R;
                    InterfaceC0460Ek1 interfaceC0460Ek2 = of.S;
                    Gg3.i(objH);
                    r11 = interfaceC0460Ek2;
                }
                C5730lH1 c5730lH1F = f();
                if (c5730lH1F == null) {
                    dfG = g(AF.b, null, null);
                    r12 = r11;
                } else {
                    XI1 xi1 = ((C5998mH1) c5730lH1F.e.O.getValue()).a;
                    String str = xi1 != null ? xi1.a : null;
                    if (str == null) {
                        str = "";
                    }
                    FW1 fw1 = (FW1) c5730lH1F.i.O.getValue();
                    int iD = AbstractC4505gh3.d(fw1, str);
                    if (iD == 0) {
                        iD = fw1.d() ? 7 : 0;
                    }
                    if (iD != 0) {
                        dfG = g(new BF(iD), null, null);
                        r12 = r11;
                    } else {
                        C2780aG c2780aGE = AbstractC4505gh3.e(fw1.g);
                        if (c2780aGE.b) {
                            OJ1 oj1B = c2780aGE.a.b.b();
                            IF ifA3 = IF.a((IF) c2544Yl2.getValue(), false, true, 0, 0, null, 0L, 61);
                            c2544Yl2.getClass();
                            c2544Yl2.j(null, ifA3);
                            try {
                                AX ax = AbstractC5651l00.a;
                                PF pf = new PF(oj1B, null);
                                of.S = r11;
                                of.R = z2;
                                of.V = 2;
                                objH = AbstractC5030if3.h(ax, pf, of);
                                if (objH == xu) {
                                    return xu;
                                }
                                r8 = r11;
                                c2579Yu1 = (C2579Yu1) objH;
                                IF ifA4 = IF.a((IF) c2544Yl2.getValue(), false, false, 0, 0, null, 0L, 61);
                                c2544Yl2.getClass();
                                c2544Yl2.j(null, ifA4);
                                if (c2579Yu1 == null) {
                                    dfG = g(AF.a, null, null);
                                    r12 = r8;
                                } else {
                                    int i5 = c2579Yu1.a;
                                    of.S = r8;
                                    of.R = z2;
                                    of.V = 3;
                                    objH = r5.k(i5, true, z2, of);
                                    if (objH == xu) {
                                        return xu;
                                    }
                                    z3 = z2;
                                    r1 = r8;
                                    dfG = (DF) objH;
                                    if (dfG.a == null) {
                                        n.c();
                                    }
                                    r12 = r1;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                IF ifA5 = IF.a((IF) c2544Yl2.getValue(), false, false, 0, 0, null, 0L, 61);
                                c2544Yl2.getClass();
                                c2544Yl2.j(null, ifA5);
                                throw th;
                            }
                        } else {
                            dfG = g(new BF(6), null, null);
                            r12 = r11;
                        }
                    }
                }
                ((C0772Hk1) r12).f(null);
                return dfG;
            } catch (Throwable th4) {
                th = th4;
                of = r11;
                ((C0772Hk1) of).f(null);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(int i2, InterfaceC4174fU interfaceC4174fU, boolean z) throws Throwable {
        RF rf;
        boolean z2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof RF) {
            rf = (RF) interfaceC4174fU;
            int i3 = rf.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rf.X = i3 - Integer.MIN_VALUE;
            } else {
                rf = new RF(this, interfaceC4174fU);
            }
        } else {
            rf = new RF(this, interfaceC4174fU);
        }
        Object obj = rf.V;
        XU xu = XU.O;
        int i4 = rf.X;
        try {
            if (i4 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                rf.U = c0772Hk1;
                rf.R = i2;
                z2 = false;
                rf.S = false;
                rf.T = z;
                rf.X = 1;
                Object objD = c0772Hk1.d(rf, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = rf.U;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        DF df = (DF) obj;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return df;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                z = rf.T;
                boolean z3 = rf.S;
                int i5 = rf.R;
                InterfaceC0460Ek1 interfaceC0460Ek3 = rf.U;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek3;
                z2 = z3;
                i2 = i5;
            }
            XF xf = a;
            rf.U = interfaceC0460Ek1;
            rf.X = 2;
            Object objK = xf.k(i2, z2, z, rf);
            if (objK == xu) {
                return xu;
            }
            InterfaceC0460Ek1 interfaceC0460Ek4 = interfaceC0460Ek1;
            obj = objK;
            interfaceC0460Ek2 = interfaceC0460Ek4;
            DF df2 = (DF) obj;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return df2;
        } catch (Throwable th3) {
            InterfaceC0460Ek1 interfaceC0460Ek5 = interfaceC0460Ek1;
            th = th3;
            interfaceC0460Ek2 = interfaceC0460Ek5;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0172  */
    /* JADX WARN: Code duplicated, block: B:78:0x0181  */
    /* JADX WARN: Code duplicated, block: B:85:0x0197  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f9  */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x01bb, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [Yl2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [Yl2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [Yl2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final Object k(int i2, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        SF sf;
        ?? r15;
        int iD;
        AbstractC4237fh3 zf;
        YF yf;
        Object nu1;
        AI ai;
        boolean z3;
        Object objJ;
        XF xf;
        AbstractC3969eh3 cf;
        String str;
        String lowerCase;
        String str2;
        if (interfaceC4174fU instanceof SF) {
            sf = (SF) interfaceC4174fU;
            int i3 = sf.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sf.W = i3 - Integer.MIN_VALUE;
            } else {
                sf = new SF(this, interfaceC4174fU);
            }
        } else {
            sf = new SF(this, interfaceC4174fU);
        }
        SF sf2 = sf;
        Object obj = sf2.U;
        XU xu = XU.O;
        int i4 = sf2.W;
        AF af = AF.b;
        Set set = q;
        ?? r10 = l;
        try {
            if (i4 == 0) {
                Gg3.i(obj);
                C5730lH1 c5730lH1F = f();
                if (c5730lH1F == null) {
                    return g(af, null, null);
                }
                XI1 xi1 = ((C5998mH1) c5730lH1F.e.O.getValue()).a;
                String str3 = xi1 != null ? xi1.a : null;
                if (str3 == null) {
                    str3 = "";
                }
                FW1 fw1 = (FW1) c5730lH1F.i.O.getValue();
                List list = fw1 != null ? fw1.g : null;
                if (list == null) {
                    list = Q50.O;
                }
                OJ1 oj1B = AbstractC4505gh3.e(list).a.b.b();
                if (z) {
                    iD = AbstractC4505gh3.d(fw1, str3);
                    if (iD == 0) {
                        iD = fw1.d() ? 7 : 0;
                    }
                } else {
                    iD = AbstractC4505gh3.d(fw1, str3);
                }
                if (iD != 0) {
                    zf = new ZF(iD);
                } else {
                    String strJ = fw1.j(str3);
                    C2780aG c2780aGE = AbstractC4505gh3.e(fw1.g);
                    if (c2780aGE.b) {
                        Integer numA = AbstractC5575kh3.a(strJ);
                        if (numA != null) {
                            int iIntValue = numA.intValue();
                            C5850lj0 c5850lj0 = c2780aGE.a;
                            if (c5850lj0.b.b != iIntValue || AbstractC1258Mc0.b(c5850lj0.f())) {
                                zf = new ZF(AbstractC1258Mc0.b(c5850lj0.f()) ? 3 : 4);
                            } else if (i2 == 0 || !c5850lj0.a().contains(Integer.valueOf(i2))) {
                                zf = new ZF(5);
                            } else {
                                VI1 vi1B = c5850lj0.b(i2);
                                if (vi1B == null) {
                                    zf = new ZF(5);
                                } else {
                                    zf = new YF(fw1.a, fw1.f + 1, new JSONObject().put("uci", vi1B.c).toString(), AbstractC5575kh3.c(c5850lj0.b), AbstractC4505gh3.c(c5850lj0, strJ), vi1B, z, c5850lj0);
                                }
                            }
                        } else {
                            zf = new ZF(2);
                        }
                        if (zf instanceof ZF) {
                            return g(new BF(((ZF) zf).a), null, null);
                        }
                        yf = (YF) zf;
                        try {
                            List list2 = MI.a;
                            nu1 = MI.c(oj1B, i2);
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        ai = (AI) nu1;
                        IF ifA = IF.a((IF) r10.getValue(), true, false, 0, 0, null, 0L, 62);
                        r10.getClass();
                        r10.j(null, ifA);
                        if (z2) {
                            set.add(yf.a + "#" + yf.b);
                        }
                        String str4 = yf.a;
                        int i5 = yf.b;
                        String str5 = yf.c;
                        String str6 = yf.d;
                        boolean z4 = yf.g;
                        C4513gj1 c4513gj1 = yf.e;
                        sf2.R = this;
                        sf2.S = yf;
                        sf2.T = ai;
                        sf2.W = 1;
                        r15 = r10;
                        z3 = z4;
                        try {
                            objJ = c5730lH1F.J(str4, i5, str5, str6, z3, c4513gj1, null, sf2);
                            if (objJ == xu) {
                                return xu;
                            }
                            xf = this;
                            r10 = z3;
                            r15 = r15;
                        } catch (Throwable th2) {
                            th = th2;
                            IF ifA2 = IF.a((IF) r15.getValue(), false, false, 0, 0, null, 0L, 62);
                            r15.getClass();
                            r15.j(null, ifA2);
                            throw th;
                        }
                    } else {
                        zf = new ZF(6);
                    }
                }
                if (zf instanceof ZF) {
                    return g(new BF(((ZF) zf).a), null, null);
                }
                yf = (YF) zf;
                List list3 = MI.a;
                nu1 = MI.c(oj1B, i2);
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                ai = (AI) nu1;
                IF ifA3 = IF.a((IF) r10.getValue(), true, false, 0, 0, null, 0L, 62);
                r10.getClass();
                r10.j(null, ifA3);
                if (z2) {
                    set.add(yf.a + "#" + yf.b);
                }
                String str7 = yf.a;
                int i6 = yf.b;
                String str8 = yf.c;
                String str9 = yf.d;
                boolean z5 = yf.g;
                C4513gj1 c4513gj2 = yf.e;
                sf2.R = this;
                sf2.S = yf;
                sf2.T = ai;
                sf2.W = 1;
                r15 = r10;
                z3 = z5;
                objJ = c5730lH1F.J(str7, i6, str8, str9, z3, c4513gj2, null, sf2);
                if (objJ == xu) {
                    return xu;
                }
                xf = this;
                r10 = z3;
                r15 = r15;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ai = sf2.T;
                yf = sf2.S;
                XF xf2 = sf2.R;
                Gg3.i(obj);
                xf = xf2;
                r15 = r10;
                af = af;
                objJ = obj;
                r10 = r10;
            }
            SF1 sf1 = (SF1) objJ;
            IF ifA4 = IF.a((IF) r15.getValue(), false, false, 0, 0, null, 0L, 62);
            r15.getClass();
            r15.j(null, ifA4);
            boolean z6 = sf1 instanceof QF1;
            AF af2 = AF.c;
            if (z6) {
                cf = null;
            } else if (sf1 instanceof OF1) {
                cf = new CF(((OF1) sf1).a);
            } else if (AbstractC2894ag3.b(sf1, PF1.a)) {
                cf = af;
            } else if (AbstractC2894ag3.b(sf1, PF1.b)) {
                cf = af2;
            } else {
                if (!(sf1 instanceof RF1)) {
                    throw new C6288nN();
                }
                cf = new CF(((RF1) sf1).a);
            }
            if (cf == null) {
                IF ifA5 = IF.a((IF) r15.getValue(), false, false, 0, -1, null, 0L, 35);
                r15.getClass();
                r15.j(null, ifA5);
                xf.getClass();
                e(false);
                int i7 = yf.b;
                C4513gj1 c4513gj3 = yf.e;
                if (c4513gj3 == null || (str = c4513gj3.b) == null) {
                    str = "-";
                }
                StringBuilder sbH = AbstractC6079mb1.h("move sent seq=", i7, " by_maya=");
                sbH.append(yf.g);
                sbH.append(" end=");
                sbH.append(str);
                p(sbH.toString());
                return new DF(null, yf, ai);
            }
            StringBuilder sbI = AbstractC6079mb1.i(yf.a, "#");
            int i8 = yf.b;
            sbI.append(i8);
            set.remove(sbI.toString());
            xf.getClass();
            if (cf instanceof BF) {
                switch (((BF) cf).a) {
                    case 1:
                        str2 = "NO_ROOM";
                        break;
                    case 2:
                        str2 = "NOT_IN_ROOM";
                        break;
                    case 3:
                        str2 = "NOT_PLAYING";
                        break;
                    case 4:
                        str2 = "NOT_YOUR_TURN";
                        break;
                    case 5:
                        str2 = "ILLEGAL";
                        break;
                    case 6:
                        str2 = "BAD_HISTORY";
                        break;
                    case 7:
                        str2 = "RATED";
                        break;
                    default:
                        throw null;
                }
                lowerCase = str2.toLowerCase(Locale.ROOT);
            } else if (cf instanceof CF) {
                lowerCase = ((CF) cf).a;
            } else if (cf.equals(af)) {
                lowerCase = "offline";
            } else if (cf.equals(af2)) {
                lowerCase = "timeout";
            } else {
                if (!cf.equals(AF.a)) {
                    throw new C6288nN();
                }
                lowerCase = "engine";
            }
            StringBuilder sbL = AbstractC1329Mu.l("move refused ", i8, lowerCase, " seq=", " by_maya=");
            sbL.append(yf.g);
            p(sbL.toString());
            return g(cf, yf, ai);
        } catch (Throwable th3) {
            th = th3;
            r15 = r10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dc A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002b, B:46:0x00d6, B:48:0x00dc, B:49:0x00e1), top: B:58:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, InterfaceC4174fU interfaceC4174fU) {
        TF tf;
        C0772Hk1 c0772Hk1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Object ef;
        Object gf;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        DF df;
        if (interfaceC4174fU instanceof TF) {
            tf = (TF) interfaceC4174fU;
            int i2 = tf.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tf.V = i2 - Integer.MIN_VALUE;
            } else {
                tf = new TF(this, interfaceC4174fU);
            }
        } else {
            tf = new TF(this, interfaceC4174fU);
        }
        Object obj = tf.T;
        XU xu = XU.O;
        int i3 = tf.V;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                tf.R = str;
                C0772Hk1 c0772Hk2 = c;
                tf.S = c0772Hk2;
                tf.V = 1;
                Object objD = c0772Hk2.d(tf, null);
                c0772Hk1 = c0772Hk2;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) tf.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek1 = interfaceC0460Ek1;
                        df = (DF) obj;
                        if (df.a == null) {
                            n.c();
                        }
                        ef = new FF(df);
                        interfaceC0460Ek3 = interfaceC0460Ek1;
                        gf = ef;
                        interfaceC0460Ek2 = interfaceC0460Ek3;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return gf;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk3 = tf.S;
                String str2 = (String) tf.R;
                Gg3.i(obj);
                c0772Hk1 = c0772Hk3;
                str = str2;
            }
            XF xf = a;
            C5730lH1 c5730lH1F = f();
            if (c5730lH1F == null) {
                gf = new GF(1);
                interfaceC0460Ek2 = c0772Hk1;
            } else {
                XI1 xi1 = ((C5998mH1) c5730lH1F.e.O.getValue()).a;
                String str3 = xi1 != null ? xi1.a : null;
                if (str3 == null) {
                    str3 = "";
                }
                FW1 fw1 = (FW1) c5730lH1F.i.O.getValue();
                int iD = AbstractC4505gh3.d(fw1, str3);
                if (iD != 0) {
                    gf = new GF(iD);
                    interfaceC0460Ek2 = c0772Hk1;
                } else {
                    C2780aG c2780aGE = AbstractC4505gh3.e(fw1.g);
                    if (c2780aGE.b) {
                        FU0 fu0 = C8267uk2.a;
                        C5850lj0 c5850lj0 = c2780aGE.a;
                        AbstractC7731sk2 abstractC7731sk2F = C8267uk2.f(c5850lj0.b, str, AbstractC1258Mc0.b(c5850lj0.f()));
                        if (abstractC7731sk2F instanceof C7463rk2) {
                            int i4 = ((C7463rk2) abstractC7731sk2F).a;
                            tf.R = c0772Hk1;
                            tf.S = null;
                            tf.V = 2;
                            Object objK = xf.k(i4, false, true, tf);
                            if (objK == xu) {
                                return xu;
                            }
                            C0772Hk1 c0772Hk4 = c0772Hk1;
                            obj = objK;
                            interfaceC0460Ek1 = c0772Hk4;
                            df = (DF) obj;
                            if (df.a == null) {
                                n.c();
                            }
                            ef = new FF(df);
                            interfaceC0460Ek3 = interfaceC0460Ek1;
                        } else {
                            ef = new EF(abstractC7731sk2F);
                            interfaceC0460Ek3 = c0772Hk1;
                        }
                        gf = ef;
                        interfaceC0460Ek2 = interfaceC0460Ek3;
                    } else {
                        gf = new GF(6);
                        interfaceC0460Ek2 = c0772Hk1;
                    }
                }
            }
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return gf;
        } catch (Throwable th3) {
            C0772Hk1 c0772Hk5 = c0772Hk1;
            th = th3;
            interfaceC0460Ek1 = c0772Hk5;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    public final synchronized void n() {
        p = System.nanoTime();
        C2020Tk2 c2020Tk2 = o;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            o = AbstractC5030if3.f(b, null, 0, new UF(2, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable o(InterfaceC4174fU interfaceC4174fU) {
        VF vf;
        C2780aG c2780aG;
        if (interfaceC4174fU instanceof VF) {
            vf = (VF) interfaceC4174fU;
            int i2 = vf.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vf.U = i2 - Integer.MIN_VALUE;
            } else {
                vf = new VF(this, interfaceC4174fU);
            }
        } else {
            vf = new VF(this, interfaceC4174fU);
        }
        Object obj = vf.S;
        XU xu = XU.O;
        int i3 = vf.U;
        if (i3 == 0) {
            Gg3.i(obj);
            C5730lH1 c5730lH1F = f();
            if (c5730lH1F == null) {
                return null;
            }
            XI1 xi1 = ((C5998mH1) c5730lH1F.e.O.getValue()).a;
            String str = xi1 != null ? xi1.a : null;
            if (str == null) {
                str = "";
            }
            FW1 fw1 = (FW1) c5730lH1F.i.O.getValue();
            if (AbstractC4505gh3.d(fw1, str) != 0) {
                return null;
            }
            C2780aG c2780aGE = AbstractC4505gh3.e(fw1.g);
            if (!c2780aGE.b) {
                return null;
            }
            OJ1 oj1B = c2780aGE.a.b.b();
            AX ax = AbstractC5651l00.a;
            WF wf = new WF(oj1B, null);
            vf.R = c2780aGE;
            vf.U = 1;
            Object objH = AbstractC5030if3.h(ax, wf, vf);
            if (objH == xu) {
                return xu;
            }
            c2780aG = c2780aGE;
            obj = objH;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2780aG = vf.R;
            Gg3.i(obj);
        }
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue == 0) {
            return null;
        }
        C2544Yl2 c2544Yl2 = l;
        IF ifA = IF.a((IF) c2544Yl2.getValue(), false, false, iIntValue, c2780aG.c.size(), null, 0L, 51);
        c2544Yl2.getClass();
        c2544Yl2.j(null, ifA);
        Integer num = new Integer(iIntValue);
        List list = MI.a;
        return new C5911ly1(num, MI.c(c2780aG.a.b, iIntValue));
    }
}

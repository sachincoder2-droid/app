package defpackage;

import android.content.Context;
import java.io.File;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: yF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9203yF {
    public static volatile InterfaceC0035Ai0 A;
    public static volatile long B;
    public static final C6385nj C;
    public static C2020Tk2 D;
    public static volatile long E;
    public static final C9203yF a = new C9203yF();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static final C0772Hk1 c = AbstractC9162y53.a();
    public static final C2544Yl2 d;
    public static final ZN1 e;
    public static final C2544Yl2 f;
    public static volatile int g;
    public static EG h;
    public static HE i;
    public static C5850lj0 j;
    public static C5850lj0 k;
    public static int l;
    public static LE m;
    public static ME n;
    public static boolean o;
    public static NE p;
    public static long q;
    public static C2020Tk2 r;
    public static AbstractC3702dh3 s;
    public static long t;
    public static final C3208br2 u;
    public static final C3208br2 v;
    public static final XW2 w;
    public static volatile InterfaceC0139Bi0 x;
    public static volatile InterfaceC0035Ai0 y;
    public static C2020Tk2 z;

    static {
        C2544Yl2 c2544Yl2A = U63.a(new PE(false, null, null, null, null, null, 0L, 0L, 2097151));
        d = c2544Yl2A;
        e = new ZN1(c2544Yl2A);
        f = U63.a(new C5911ly1(0, 0));
        i = new HE();
        s = JE.a;
        u = new C3208br2(C2921an.d0);
        v = new C3208br2(C2921an.c0);
        w = AbstractC9048xf3.b(System.nanoTime());
        C6385nj c6385nj = new C6385nj();
        c6385nj.O = 6;
        c6385nj.Q = new C8791wi();
        C = c6385nj;
    }

    public static boolean E(String str) {
        Object nu1;
        try {
            InterfaceC0139Bi0 interfaceC0139Bi0 = x;
            nu1 = Boolean.valueOf(interfaceC0139Bi0 != null ? ((Boolean) interfaceC0139Bi0.k(str)).booleanValue() : false);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(AbstractC3702dh3 abstractC3702dh3, InterfaceC4174fU interfaceC4174fU) {
        C7327rF c7327rF;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof C7327rF) {
            c7327rF = (C7327rF) interfaceC4174fU;
            int i2 = c7327rF.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7327rF.U = i2 - Integer.MIN_VALUE;
            } else {
                c7327rF = new C7327rF(interfaceC4174fU);
            }
        } else {
            c7327rF = new C7327rF(interfaceC4174fU);
        }
        Object obj = c7327rF.T;
        Object obj2 = XU.O;
        int i3 = c7327rF.U;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                c7327rF.R = abstractC3702dh3;
                c0772Hk1 = c;
                c7327rF.S = c0772Hk1;
                c7327rF.U = 1;
                if (c0772Hk1.d(c7327rF, null) != obj2) {
                }
                return obj2;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C0772Hk1 c0772Hk2 = c7327rF.S;
            AbstractC3702dh3 abstractC3702dh4 = c7327rF.R;
            Gg3.i(obj);
            c0772Hk1 = c0772Hk2;
            abstractC3702dh3 = abstractC3702dh4;
            s = abstractC3702dh3;
            a.x();
            obj2 = UG2.a;
            return obj2;
        } finally {
            c0772Hk1.f(null);
        }
    }

    public static void b(Long l2) {
        C2020Tk2 c2020Tk2 = r;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        r = AbstractC5030if3.f(b, null, 0, new RE(l2, null), 3);
    }

    public static OE d(C5850lj0 c5850lj0, int i2) {
        int i3;
        int iF = c5850lj0.f();
        int iG = c5850lj0.g();
        OJ1 oj1 = c5850lj0.b;
        boolean zE = oj1.e();
        int i4 = oj1.b;
        PX1 px1 = i.b;
        if (px1 != null) {
            i3 = px1.c;
        } else {
            ME me = n;
            i3 = me != null ? me.c : 0;
        }
        return new OE(i2, iF, iG, zE, i4, i3, 6206);
    }

    public static ME g(C5850lj0 c5850lj0) {
        Long lValueOf;
        int i2;
        HE he = i;
        PX1 px1 = he.b;
        int i3 = he.a.a;
        int iG = c5850lj0.g();
        boolean zA = AbstractC1258Mc0.a(c5850lj0.f());
        int i4 = px1.c;
        double d2 = zA ? 0.5d : iG == i4 ? 1.0d : 0.0d;
        double d3 = i3;
        int i5 = i.a.b < 20 ? 40 : 20;
        int i6 = px1.d;
        PX1 px2 = px1;
        int iRound = (int) Math.round(((d2 - (1.0d / (Math.pow(10.0d, ((double) (i6 - i3)) / 400.0d) + 1.0d))) * ((double) i5)) + d3);
        if (iRound < 100) {
            iRound = 100;
        }
        List list = i.c;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            lValueOf = Long.valueOf(((C1159Ld0) it.next()).a);
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((C1159Ld0) it.next()).a);
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
        } else {
            lValueOf = null;
        }
        long jLongValue = (lValueOf != null ? lValueOf.longValue() : 0L) + 1;
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            hashSet.add(Long.valueOf(((C1159Ld0) it2.next()).a));
        }
        long j2 = jLongValue;
        while (true) {
            if (!hashSet.contains(Long.valueOf(j2)) && j2 > 0) {
                break;
            }
            j2++;
            iG = iG;
            px2 = px2;
        }
        C5911ly1 c5911ly1 = i4 == 0 ? new C5911ly1("Player", "Maya") : new C5911ly1("Maya", "Player");
        String str = new SimpleDateFormat("yyyy.MM.dd", Locale.US).format(new Date());
        C5911ly1 c5911ly2 = new C5911ly1("Event", "Chess with Maya");
        C5911ly1 c5911ly3 = new C5911ly1("Date", str);
        C5911ly1 c5911ly4 = new C5911ly1("White", c5911ly1.O);
        C5911ly1 c5911ly5 = new C5911ly1("Black", c5911ly1.P);
        C5911ly1 c5911ly6 = new C5911ly1("WhiteElo", String.valueOf(i4 == 0 ? i3 : i6));
        if (i4 == 1) {
            i6 = i3;
        }
        Map mapG = PU0.g(c5911ly2, c5911ly3, c5911ly4, c5911ly5, c5911ly6, new C5911ly1("BlackElo", String.valueOf(i6)));
        LinkedHashMap linkedHashMapE = PU0.e(new C5911ly1("Event", "?"), new C5911ly1("Site", "?"), new C5911ly1("Date", "????.??.??"), new C5911ly1("Round", "-"), new C5911ly1("White", "?"), new C5911ly1("Black", "?"), new C5911ly1("Result", c5850lj0.e()));
        linkedHashMapE.putAll(mapG);
        linkedHashMapE.put("Result", c5850lj0.e());
        String str2 = c5850lj0.a;
        if (!AbstractC2894ag3.b(str2, "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1")) {
            linkedHashMapE.put("SetUp", "1");
            linkedHashMapE.put("FEN", str2);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it3 = linkedHashMapE.entrySet().iterator();
        while (true) {
            i2 = 0;
            if (!it3.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            sb.append('[');
            sb.append(str3);
            sb.append(" \"");
            sb.append(AbstractC8011tn2.r(str4, "\"", "'", false));
            sb.append("\"]\n");
        }
        sb.append('\n');
        OJ1 oj1A = AbstractC7163qd3.a(str2);
        int i7 = oj1A.f;
        boolean z2 = oj1A.b == 0;
        ArrayList<String> arrayList = new ArrayList();
        ArrayList<VI1> arrayList2 = c5850lj0.c;
        for (VI1 vi1 : arrayList2) {
            int i8 = i2 + 1;
            if (z2) {
                arrayList.add(i7 + ". " + vi1.b);
            } else if (i2 == 0) {
                arrayList.add(i7 + "... " + vi1.b);
            } else {
                arrayList.add(vi1.b);
            }
            if (!z2) {
                i7++;
            }
            z2 = !z2;
            i2 = i8;
        }
        arrayList.add(c5850lj0.e());
        StringBuilder sb2 = new StringBuilder();
        for (String str5 : arrayList) {
            if (sb2.length() > 0) {
                if (str5.length() + sb2.length() + 1 > 80) {
                    sb.append((CharSequence) sb2);
                    sb.append('\n');
                    sb2 = new StringBuilder();
                }
            }
            if (sb2.length() > 0) {
                sb2.append(' ');
            }
            sb2.append(str5);
        }
        sb.append((CharSequence) sb2);
        sb.append('\n');
        String string = sb.toString();
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((VI1) it4.next()).c);
        }
        PX1 px3 = px2;
        C1159Ld0 c1159Ld0 = new C1159Ld0(j2, string, arrayList3, c5850lj0.a, c5850lj0.e(), AbstractC1258Mc0.c(c5850lj0.f()), System.currentTimeMillis(), px3.c, px3.d, i3, iRound);
        C9471zF c9471zF = i.a;
        i = new HE(C9471zF.a(c9471zF, iRound, c9471zF.b + 1, false, 0, false, null, null, null, 252), null, AbstractC6552oM.m0(50, AbstractC6552oM.d0(c1159Ld0, i.c)));
        k = c5850lj0;
        j = null;
        ME me = new ME(c5850lj0.f(), iG, px3.c, i3, iRound, c5850lj0.e(), j2);
        n = me;
        return me;
    }

    public static void i(InterfaceC0139Bi0 interfaceC0139Bi0) {
        AbstractC5030if3.f(b, null, 0, new ZE(interfaceC0139Bi0, null), 3);
    }

    public static NE p(C9203yF c9203yF, DI di, LI li, int i2, int i3) {
        if ((i3 & 2) != 0) {
            li = null;
        }
        LI li2 = li;
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        int i4 = i2;
        c9203yF.getClass();
        OJ1 oj1A = AbstractC7163qd3.a(di.b);
        KI ki = KI.a;
        if (i4 != 0 && AbstractC2894ag3.b(li2, ki)) {
            oj1A.h(i4);
        }
        int[] iArr = oj1A.a;
        return new NE(di, Arrays.copyOf(iArr, iArr.length), oj1A.b, AbstractC2894ag3.b(li2, ki) ? Q50.O : oj1A.g(), li2, i4, false);
    }

    public static /* synthetic */ Object t(C9203yF c9203yF, String str, String str2, InterfaceC4174fU interfaceC4174fU, int i2) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return c9203yF.s(str, str2, interfaceC4174fU);
    }

    public static Object v(AbstractC4710hU abstractC4710hU) {
        EG eg = h;
        UG2 ug2 = UG2.a;
        if (eg == null) {
            return ug2;
        }
        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C5720lF(eg, i, null), abstractC4710hU);
        return objH == XU.O ? objH : ug2;
    }

    public static OE z(C5850lj0 c5850lj0, AbstractC7731sk2 abstractC7731sk2, VI1 vi1, VI1 vi2, AI ai, LE le, ME me, AI ai2) {
        int i2;
        int iF = c5850lj0.f();
        int iG = c5850lj0.g();
        OJ1 oj1 = c5850lj0.b;
        boolean zE = oj1.e();
        int i3 = oj1.b;
        PX1 px1 = i.b;
        if (px1 != null) {
            i2 = px1.c;
        } else {
            i2 = me != null ? me.c : 0;
        }
        return new OE(0, abstractC7731sk2, vi1, ai2, vi2, ai, iF, iG, zE, i3, i2, le, me);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object A(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7060qF c7060qF;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        ME me;
        C5850lj0 c5850lj0;
        OE oeD;
        if (interfaceC4174fU instanceof C7060qF) {
            c7060qF = (C7060qF) interfaceC4174fU;
            int i2 = c7060qF.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7060qF.W = i2 - Integer.MIN_VALUE;
            } else {
                c7060qF = new C7060qF(this, interfaceC4174fU);
            }
        } else {
            c7060qF = new C7060qF(this, interfaceC4174fU);
        }
        Object obj = c7060qF.U;
        XU xu = XU.O;
        int i3 = c7060qF.W;
        C9203yF c9203yF = a;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                c7060qF.R = c0772Hk1;
                c7060qF.W = 1;
                if (c0772Hk1.d(c7060qF, null) == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    me = c7060qF.T;
                    c5850lj0 = c7060qF.S;
                    interfaceC0460Ek2 = c7060qF.R;
                    try {
                        Gg3.i(obj);
                        c9203yF.x();
                        oeD = OE.a(d(c5850lj0, 0), null, me, 4095);
                        interfaceC0460Ek1 = interfaceC0460Ek2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return oeD;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                interfaceC0460Ek1 = c7060qF.R;
                Gg3.i(obj);
            }
            C5850lj0 c5850lj1 = j;
            int i4 = 1;
            if (c5850lj1 == null) {
                oeD = new OE(i4, 0, 0, false, 0, 0, 8190);
            } else {
                PX1 px1 = i.b;
                if (px1 == null) {
                    oeD = new OE(i4, 0, 0, false, 0, 0, 8190);
                } else if (AbstractC1258Mc0.b(c5850lj1.f())) {
                    oeD = d(c5850lj1, 3);
                } else {
                    c5850lj1.d(px1.c);
                    ME meG = g(c5850lj1);
                    c7060qF.R = interfaceC0460Ek1;
                    c7060qF.S = c5850lj1;
                    c7060qF.T = meG;
                    c7060qF.W = 2;
                    if (v(c7060qF) == xu) {
                        return xu;
                    }
                    interfaceC0460Ek2 = interfaceC0460Ek1;
                    me = meG;
                    c5850lj0 = c5850lj1;
                    c9203yF.x();
                    oeD = OE.a(d(c5850lj0, 0), null, me, 4095);
                    interfaceC0460Ek1 = interfaceC0460Ek2;
                }
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return oeD;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    public final synchronized void B(AbstractC3702dh3 abstractC3702dh3) {
        s = abstractC3702dh3;
        t++;
        C2544Yl2 c2544Yl2 = d;
        PE peA = PE.a((PE) c2544Yl2.getValue(), abstractC3702dh3, t);
        c2544Yl2.getClass();
        c2544Yl2.j(null, peA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object C(Boolean bool, Integer num, Boolean bool2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7595sF c7595sF;
        Boolean bool3;
        Integer num2;
        C0772Hk1 c0772Hk1;
        Boolean bool4;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        C9471zF c9471zF;
        if (interfaceC4174fU instanceof C7595sF) {
            c7595sF = (C7595sF) interfaceC4174fU;
            int i2 = c7595sF.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7595sF.X = i2 - Integer.MIN_VALUE;
            } else {
                c7595sF = new C7595sF(this, interfaceC4174fU);
            }
        } else {
            c7595sF = new C7595sF(this, interfaceC4174fU);
        }
        Object obj = c7595sF.V;
        XU xu = XU.O;
        int i3 = c7595sF.X;
        C9203yF c9203yF = a;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                bool3 = bool;
                c7595sF.R = bool3;
                num2 = num;
                c7595sF.S = num2;
                c7595sF.T = bool2;
                c0772Hk1 = c;
                c7595sF.U = c0772Hk1;
                c7595sF.X = 1;
                if (c0772Hk1.d(c7595sF, null) == xu) {
                    return xu;
                }
                bool4 = bool2;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9471zF = (C9471zF) c7595sF.S;
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c7595sF.R;
                    try {
                        Gg3.i(obj);
                        c9203yF.x();
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return c9471zF;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk2 = c7595sF.U;
                bool4 = c7595sF.T;
                Integer num3 = (Integer) c7595sF.S;
                Boolean bool5 = (Boolean) c7595sF.R;
                Gg3.i(obj);
                bool3 = bool5;
                c0772Hk1 = c0772Hk2;
                num2 = num3;
            }
            C9471zF c9471zFA = i.a;
            if (num2 != null) {
                List list = O60.k;
                c9471zFA = C9471zF.a(c9471zFA, 0, 0, false, F63.d(num2.intValue()), false, null, null, null, 243);
            }
            C9471zF c9471zFA2 = c9471zFA;
            if (bool3 != null) {
                c9471zFA2 = C9471zF.a(c9471zFA2, 0, 0, bool3.booleanValue(), 0, false, null, null, null, 251);
            }
            C9471zF c9471zFA3 = c9471zFA2;
            if (bool4 != null) {
                c9471zFA3 = C9471zF.a(c9471zFA3, 0, 0, false, 0, bool4.booleanValue(), null, null, null, 239);
            }
            HE heA = HE.a(i, c9471zFA3, null, 6);
            i = heA;
            PX1 px1 = heA.b;
            C5850lj0 c5850lj0 = j;
            if (px1 != null && c5850lj0 != null) {
                ArrayList arrayList = c5850lj0.c;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((VI1) it.next()).e == px1.c) {
                            }
                        }
                    }
                }
                HE he = i;
                boolean z2 = c9471zFA3.c;
                int i4 = c9471zFA3.d;
                int i5 = c9471zFA3.a;
                List list2 = O60.k;
                if (z2) {
                    i4 = i5;
                }
                i = HE.a(he, null, PX1.a(px1, null, F63.d(i4), 0, 119), 5);
            }
            c7595sF.R = c0772Hk1;
            c7595sF.S = c9471zFA3;
            c7595sF.T = null;
            c7595sF.U = null;
            c7595sF.X = 2;
            if (v(c7595sF) == xu) {
                return xu;
            }
            interfaceC0460Ek1 = c0772Hk1;
            c9471zF = c9471zFA3;
            c9203yF.x();
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return c9471zF;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek1 = c0772Hk1;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(InterfaceC4174fU interfaceC4174fU) {
        C7863tF c7863tF;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof C7863tF) {
            c7863tF = (C7863tF) interfaceC4174fU;
            int i2 = c7863tF.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7863tF.U = i2 - Integer.MIN_VALUE;
            } else {
                c7863tF = new C7863tF(this, interfaceC4174fU);
            }
        } else {
            c7863tF = new C7863tF(this, interfaceC4174fU);
        }
        Object obj = c7863tF.S;
        XU xu = XU.O;
        int i3 = c7863tF.U;
        if (i3 == 0) {
            Gg3.i(obj);
            C0772Hk1 c0772Hk2 = c;
            c7863tF.R = c0772Hk2;
            c7863tF.U = 1;
            if (c0772Hk2.d(c7863tF, null) == xu) {
                return xu;
            }
            c0772Hk1 = c0772Hk2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0772Hk1 = c7863tF.R;
            Gg3.i(obj);
        }
        try {
            return (PE) d.getValue();
        } finally {
            c0772Hk1.f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object F(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C8399vF c8399vF;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        int i2;
        C5850lj0 c5850lj0;
        VI1 vi1;
        OE oeD;
        if (interfaceC4174fU instanceof C8399vF) {
            c8399vF = (C8399vF) interfaceC4174fU;
            int i3 = c8399vF.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8399vF.V = i3 - Integer.MIN_VALUE;
            } else {
                c8399vF = new C8399vF(this, interfaceC4174fU);
            }
        } else {
            c8399vF = new C8399vF(this, interfaceC4174fU);
        }
        Object obj = c8399vF.T;
        XU xu = XU.O;
        int i4 = c8399vF.V;
        C9203yF c9203yF = a;
        try {
            if (i4 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                c8399vF.R = c0772Hk1;
                c8399vF.V = 1;
                if (c0772Hk1.d(c8399vF, null) == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5850lj0 = c8399vF.S;
                    interfaceC0460Ek2 = c8399vF.R;
                    try {
                        Gg3.i(obj);
                        c9203yF.x();
                        oeD = d(c5850lj0, 0);
                        interfaceC0460Ek1 = interfaceC0460Ek2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return oeD;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                interfaceC0460Ek1 = c8399vF.R;
                Gg3.i(obj);
            }
            C5850lj0 c5850lj1 = j;
            int i5 = 1;
            if (c5850lj1 == null) {
                oeD = new OE(i5, 0, 0, false, 0, 0, 8190);
            } else {
                ArrayList arrayList = c5850lj1.c;
                PX1 px1 = i.b;
                if (px1 == null) {
                    oeD = new OE(i5, 0, 0, false, 0, 0, 8190);
                } else {
                    int i6 = px1.c;
                    if (AbstractC1258Mc0.b(c5850lj1.f())) {
                        oeD = d(c5850lj1, 3);
                    } else if (i.a.e) {
                        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                            i2 = 0;
                        } else {
                            Iterator it = arrayList.iterator();
                            i2 = 0;
                            while (it.hasNext()) {
                                if (((VI1) it.next()).e == i6 && (i2 = i2 + 1) < 0) {
                                    AbstractC6820pM.p();
                                    throw null;
                                }
                            }
                        }
                        if (i2 == 0) {
                            oeD = d(c5850lj1, 4);
                        } else {
                            boolean z2 = false;
                            while (arrayList.size() > 0 && !z2) {
                                if (c5850lj1.d >= 0) {
                                    c5850lj1.d = -1;
                                }
                                if (arrayList.isEmpty()) {
                                    vi1 = null;
                                } else {
                                    vi1 = (VI1) arrayList.remove(arrayList.size() - 1);
                                    c5850lj1.b.m();
                                }
                                if (vi1 == null) {
                                    break;
                                }
                                if (vi1.e == i6) {
                                    z2 = true;
                                }
                            }
                            l = 0;
                            m = null;
                            HE he = i;
                            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((VI1) it2.next()).c);
                            }
                            i = HE.a(he, null, PX1.a(px1, arrayList2, 0, 0, 125), 5);
                            c8399vF.R = interfaceC0460Ek1;
                            c8399vF.S = c5850lj1;
                            c8399vF.V = 2;
                            if (v(c8399vF) == xu) {
                                return xu;
                            }
                            c5850lj0 = c5850lj1;
                            interfaceC0460Ek2 = interfaceC0460Ek1;
                            c9203yF.x();
                            oeD = d(c5850lj0, 0);
                            interfaceC0460Ek1 = interfaceC0460Ek2;
                        }
                    } else {
                        oeD = d(c5850lj1, 6);
                    }
                }
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return oeD;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[Catch: all -> 0x008b, TRY_LEAVE, TryCatch #2 {all -> 0x008b, blocks: (B:33:0x0084, B:35:0x0088), top: B:74:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0099 A[Catch: all -> 0x009e, TryCatch #3 {all -> 0x009e, blocks: (B:38:0x0091, B:40:0x0099, B:44:0x00a1, B:46:0x00a5, B:48:0x00ab, B:49:0x00b3, B:51:0x00bd, B:52:0x00c1, B:54:0x00cc), top: B:76:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[Catch: all -> 0x009e, TryCatch #3 {all -> 0x009e, blocks: (B:38:0x0091, B:40:0x0099, B:44:0x00a1, B:46:0x00a5, B:48:0x00ab, B:49:0x00b3, B:51:0x00bd, B:52:0x00c1, B:54:0x00cc), top: B:76:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd A[Catch: all -> 0x009e, LOOP:0: B:49:0x00b3->B:51:0x00bd, LOOP_END, TryCatch #3 {all -> 0x009e, blocks: (B:38:0x0091, B:40:0x0099, B:44:0x00a1, B:46:0x00a5, B:48:0x00ab, B:49:0x00b3, B:51:0x00bd, B:52:0x00c1, B:54:0x00cc), top: B:76:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #3 {all -> 0x009e, blocks: (B:38:0x0091, B:40:0x0099, B:44:0x00a1, B:46:0x00a5, B:48:0x00ab, B:49:0x00b3, B:51:0x00bd, B:52:0x00c1, B:54:0x00cc), top: B:76:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00c1 A[EDGE_INSN: B:78:0x00c1->B:52:0x00c1 BREAK  A[LOOP:0: B:49:0x00b3->B:51:0x00bd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G(int i2, QE qe, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C8667wF c8667wF;
        C9203yF c9203yF;
        QE qe2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        QE qe3;
        C9203yF c9203yF2;
        OE oe;
        C6385nj c6385nj;
        AI ai;
        String strG;
        AI ai2;
        String strG2;
        C8791wi c8791wi;
        LE le;
        C2020Tk2 c2020Tk2;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        if (interfaceC4174fU instanceof C8667wF) {
            c8667wF = (C8667wF) interfaceC4174fU;
            int i3 = c8667wF.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8667wF.X = i3 - Integer.MIN_VALUE;
            } else {
                c8667wF = new C8667wF(this, interfaceC4174fU);
            }
        } else {
            c8667wF = new C8667wF(this, interfaceC4174fU);
        }
        Object objW = c8667wF.V;
        XU xu = XU.O;
        int i4 = c8667wF.X;
        try {
            if (i4 == 0) {
                Gg3.i(objW);
                C0772Hk1 c0772Hk1 = c;
                c8667wF.R = this;
                c8667wF.S = qe;
                c8667wF.T = c0772Hk1;
                c8667wF.U = i2;
                c8667wF.X = 1;
                if (c0772Hk1.d(c8667wF, null) == xu) {
                    return xu;
                }
                c9203yF = this;
                qe2 = qe;
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = c8667wF.T;
                    qe3 = c8667wF.S;
                    c9203yF2 = c8667wF.R;
                    try {
                        Gg3.i(objW);
                        oe = (OE) objW;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        if (qe3 == QE.O && oe.a == 0) {
                            try {
                                interfaceC0035Ai0 = y;
                                if (interfaceC0035Ai0 != null) {
                                    interfaceC0035Ai0.a();
                                }
                            } catch (Throwable unused) {
                            }
                            c9203yF2.getClass();
                            c6385nj = C;
                            synchronized (c6385nj) {
                                try {
                                    C8791wi c8791wi2 = (C8791wi) c6385nj.Q;
                                    ai = oe.d;
                                    if (ai != null) {
                                        strG = AbstractC5843lh3.g(ai);
                                    } else {
                                        strG = null;
                                    }
                                    ai2 = oe.f;
                                    if (ai2 != null) {
                                        strG2 = AbstractC5843lh3.g(ai2);
                                    } else {
                                        strG2 = null;
                                    }
                                    c8791wi2.h(new C5078ir(strG, strG2));
                                    while (true) {
                                        c8791wi = (C8791wi) c6385nj.Q;
                                        if (c8791wi.Q > c6385nj.O) {
                                            break;
                                        }
                                        c8791wi.o();
                                    }
                                    c6385nj.P++;
                                    c6385nj.R = oe;
                                    le = oe.l;
                                    if (le != null) {
                                        c6385nj.S = le;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            E = System.nanoTime();
                            c2020Tk2 = D;
                            if (c2020Tk2 != null || !c2020Tk2.c()) {
                                D = AbstractC5030if3.f(b, null, 0, new TE(2, null), 3);
                            }
                        }
                        return oe;
                    } catch (Throwable th3) {
                        th = th3;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                i2 = c8667wF.U;
                interfaceC0460Ek1 = c8667wF.T;
                qe2 = c8667wF.S;
                c9203yF = c8667wF.R;
                Gg3.i(objW);
            }
            C9203yF c9203yF3 = a;
            c8667wF.R = c9203yF;
            c8667wF.S = qe2;
            c8667wF.T = interfaceC0460Ek1;
            c8667wF.X = 2;
            objW = c9203yF3.w(i2, null, qe2, c8667wF);
            if (objW == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            qe3 = qe2;
            c9203yF2 = c9203yF;
            oe = (OE) objW;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            if (qe3 == QE.O) {
                interfaceC0035Ai0 = y;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
                c9203yF2.getClass();
                c6385nj = C;
                synchronized (c6385nj) {
                    C8791wi c8791wi3 = (C8791wi) c6385nj.Q;
                    ai = oe.d;
                    if (ai != null) {
                        strG = AbstractC5843lh3.g(ai);
                    } else {
                        strG = null;
                    }
                    ai2 = oe.f;
                    if (ai2 != null) {
                        strG2 = AbstractC5843lh3.g(ai2);
                    } else {
                        strG2 = null;
                    }
                    c8791wi3.h(new C5078ir(strG, strG2));
                    while (true) {
                        c8791wi = (C8791wi) c6385nj.Q;
                        if (c8791wi.Q > c6385nj.O) {
                            break;
                            break;
                        }
                        c8791wi.o();
                    }
                    c6385nj.P++;
                    c6385nj.R = oe;
                    le = oe.l;
                    if (le != null) {
                        c6385nj.S = le;
                    }
                    E = System.nanoTime();
                    c2020Tk2 = D;
                    if (c2020Tk2 != null) {
                        D = AbstractC5030if3.f(b, null, 0, new TE(2, null), 3);
                    } else {
                        D = AbstractC5030if3.f(b, null, 0, new TE(2, null), 3);
                    }
                }
            }
            return oe;
        } catch (Throwable th4) {
            InterfaceC0460Ek1 interfaceC0460Ek3 = interfaceC0460Ek1;
            th = th4;
            interfaceC0460Ek2 = interfaceC0460Ek3;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d0 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0031, B:45:0x00c9, B:47:0x00d0, B:48:0x00d5), top: B:57:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object H(String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C8935xF c8935xF;
        String str2;
        C0772Hk1 c0772Hk1;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        OE oeA;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof C8935xF) {
            c8935xF = (C8935xF) interfaceC4174fU;
            int i2 = c8935xF.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8935xF.V = i2 - Integer.MIN_VALUE;
            } else {
                c8935xF = new C8935xF(this, interfaceC4174fU);
            }
        } else {
            c8935xF = new C8935xF(this, interfaceC4174fU);
        }
        Object objW = c8935xF.T;
        XU xu = XU.O;
        int i3 = c8935xF.V;
        try {
            if (i3 == 0) {
                Gg3.i(objW);
                str2 = str;
                c8935xF.R = str2;
                C0772Hk1 c0772Hk2 = c;
                c8935xF.S = c0772Hk2;
                c8935xF.V = 1;
                Object objD = c0772Hk2.d(c8935xF, null);
                c0772Hk1 = c0772Hk2;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c8935xF.R;
                    try {
                        Gg3.i(objW);
                        interfaceC0460Ek1 = interfaceC0460Ek1;
                        if (((OE) objW).a == 0) {
                            C.b();
                        }
                        oeA = (OE) objW;
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return oeA;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk3 = c8935xF.S;
                String str3 = (String) c8935xF.R;
                Gg3.i(objW);
                str2 = str3;
                c0772Hk1 = c0772Hk3;
            }
            C5850lj0 c5850lj0 = j;
            int i4 = 1;
            if (c5850lj0 == null) {
                oeA = new OE(i4, 0, 0, false, 0, 0, 8190);
                interfaceC0460Ek2 = c0772Hk1;
            } else {
                PX1 px1 = i.b;
                if (px1 == null) {
                    oeA = new OE(i4, 0, 0, false, 0, 0, 8190);
                    interfaceC0460Ek2 = c0772Hk1;
                } else {
                    boolean zB = AbstractC1258Mc0.b(c5850lj0.f());
                    C9203yF c9203yF = a;
                    if (zB) {
                        oeA = d(c5850lj0, 3);
                        interfaceC0460Ek2 = c0772Hk1;
                    } else {
                        OJ1 oj1 = c5850lj0.b;
                        if (oj1.b != px1.c) {
                            oeA = d(c5850lj0, 2);
                            interfaceC0460Ek2 = c0772Hk1;
                        } else {
                            AbstractC7731sk2 abstractC7731sk2F = C8267uk2.f(oj1, str2, false);
                            if (abstractC7731sk2F instanceof C7463rk2) {
                                int i5 = ((C7463rk2) abstractC7731sk2F).a;
                                QE qe = QE.P;
                                c8935xF.R = c0772Hk1;
                                c8935xF.S = null;
                                c8935xF.V = 2;
                                objW = c9203yF.w(i5, abstractC7731sk2F, qe, c8935xF);
                                if (objW == xu) {
                                    return xu;
                                }
                                interfaceC0460Ek1 = c0772Hk1;
                                if (((OE) objW).a == 0) {
                                    C.b();
                                }
                                oeA = (OE) objW;
                                interfaceC0460Ek2 = interfaceC0460Ek1;
                            } else {
                                oeA = OE.a(d(c5850lj0, 5), abstractC7731sk2F, null, 8189);
                                interfaceC0460Ek2 = c0772Hk1;
                            }
                        }
                    }
                }
            }
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return oeA;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek1 = c0772Hk1;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(InterfaceC4174fU interfaceC4174fU) {
        SE se;
        if (interfaceC4174fU instanceof SE) {
            se = (SE) interfaceC4174fU;
            int i2 = se.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                se.T = i2 - Integer.MIN_VALUE;
            } else {
                se = new SE(this, interfaceC4174fU);
            }
        } else {
            se = new SE(this, interfaceC4174fU);
        }
        Object obj = se.R;
        XU xu = XU.O;
        int i3 = se.T;
        if (i3 == 0) {
            Gg3.i(obj);
            b(null);
            C2020Tk2 c2020Tk2 = r;
            if (c2020Tk2 != null) {
                se.T = 1;
                if (c2020Tk2.O(se) == xu) {
                    return xu;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC3702dh3 abstractC3702dh3 = s;
        IE ie = abstractC3702dh3 instanceof IE ? (IE) abstractC3702dh3 : null;
        if (ie != null) {
            return new C5911ly1(ie.a, new Integer(ie.b));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        UE ue;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof UE) {
            ue = (UE) interfaceC4174fU;
            int i2 = ue.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ue.U = i2 - Integer.MIN_VALUE;
            } else {
                ue = new UE(this, interfaceC4174fU);
            }
        } else {
            ue = new UE(this, interfaceC4174fU);
        }
        Object obj = ue.S;
        XU xu = XU.O;
        int i3 = ue.U;
        C9203yF c9203yF = a;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                ue.R = c0772Hk1;
                ue.U = 1;
                if (c0772Hk1.d(ue, null) == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = ue.R;
                    try {
                        Gg3.i(obj);
                        c9203yF.x();
                        UG2 ug2 = UG2.a;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return ug2;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                interfaceC0460Ek1 = ue.R;
                Gg3.i(obj);
            }
            p = null;
            HE he = i;
            i = HE.a(he, C9471zF.a(he.a, 0, 0, false, 0, false, null, null, "", 127), null, 6);
            ue.R = interfaceC0460Ek1;
            ue.U = 2;
            if (v(ue) == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            c9203yF.x();
            UG2 ug3 = UG2.a;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return ug3;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00af A[Catch: all -> 0x0036, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0031, B:34:0x00a3, B:37:0x00af, B:38:0x00b5, B:39:0x00ba, B:40:0x00be, B:42:0x00c4, B:49:0x00da, B:52:0x00e7, B:54:0x00f1, B:55:0x00fa, B:47:0x00d5), top: B:65:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0031, B:34:0x00a3, B:37:0x00af, B:38:0x00b5, B:39:0x00ba, B:40:0x00be, B:42:0x00c4, B:49:0x00da, B:52:0x00e7, B:54:0x00f1, B:55:0x00fa, B:47:0x00d5), top: B:65:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0031, B:34:0x00a3, B:37:0x00af, B:38:0x00b5, B:39:0x00ba, B:40:0x00be, B:42:0x00c4, B:49:0x00da, B:52:0x00e7, B:54:0x00f1, B:55:0x00fa, B:47:0x00d5), top: B:65:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0031, B:34:0x00a3, B:37:0x00af, B:38:0x00b5, B:39:0x00ba, B:40:0x00be, B:42:0x00c4, B:49:0x00da, B:52:0x00e7, B:54:0x00f1, B:55:0x00fa, B:47:0x00d5), top: B:65:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(Context context, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        VE ve;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        EG eg;
        PX1 px1;
        C9471zF c9471zF;
        C5850lj0 c5850lj0;
        boolean z2;
        C9203yF c9203yF;
        DI diJ;
        int i2;
        Iterator it;
        if (interfaceC4174fU instanceof VE) {
            ve = (VE) interfaceC4174fU;
            int i3 = ve.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ve.V = i3 - Integer.MIN_VALUE;
            } else {
                ve = new VE(this, interfaceC4174fU);
            }
        } else {
            ve = new VE(this, interfaceC4174fU);
        }
        Object obj = ve.T;
        XU xu = XU.O;
        int i4 = ve.V;
        UG2 ug2 = UG2.a;
        try {
            if (i4 == 0) {
                Gg3.i(obj);
                if (((PE) d.getValue()).a) {
                    return ug2;
                }
                ve.R = context;
                C0772Hk1 c0772Hk1 = c;
                ve.S = c0772Hk1;
                ve.V = 1;
                Object objD = c0772Hk1.d(ve, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eg = (EG) ve.S;
                    interfaceC0460Ek2 = (InterfaceC0460Ek1) ve.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        HE he = (HE) obj;
                        h = eg;
                        i = he;
                        px1 = he.b;
                        c9471zF = he.a;
                        if (px1 != null) {
                            String str = px1.a;
                            List list = px1.b;
                            i2 = px1.e;
                            try {
                                c5850lj0 = new C5850lj0(str);
                                it = list.iterator();
                                while (it.hasNext() && c5850lj0.c((String) it.next()) != null) {
                                }
                                if (i2 != 0 || i2 == 1) {
                                    c5850lj0.d(i2);
                                }
                            } catch (Exception unused) {
                                c5850lj0 = null;
                            }
                        } else {
                            c5850lj0 = null;
                        }
                        j = c5850lj0;
                        z2 = !AbstractC8011tn2.o(c9471zF.h);
                        c9203yF = a;
                        if (z2) {
                            List list2 = MI.a;
                            diJ = MI.j(c9471zF.h);
                            if (diJ != null) {
                                p = p(c9203yF, diJ, null, 0, 14);
                            }
                        }
                        c9203yF.x();
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return ug2;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) ve.S;
                Context context2 = (Context) ve.R;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek3;
                context = context2;
            }
            if (h != null) {
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                return ug2;
            }
            EG eg2 = new EG(new File(context.getApplicationContext().getFilesDir(), "chess.json"));
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            WE we = new WE(eg2, null);
            ve.R = interfaceC0460Ek1;
            ve.S = eg2;
            ve.V = 2;
            Object objH = AbstractC5030if3.h(executorC8203uX, we, ve);
            if (objH == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            obj = objH;
            eg = eg2;
            HE he2 = (HE) obj;
            h = eg;
            i = he2;
            px1 = he2.b;
            c9471zF = he2.a;
            if (px1 != null) {
                String str2 = px1.a;
                List list3 = px1.b;
                i2 = px1.e;
                c5850lj0 = new C5850lj0(str2);
                it = list3.iterator();
                while (it.hasNext()) {
                }
                if (i2 != 0) {
                    c5850lj0.d(i2);
                } else {
                    c5850lj0.d(i2);
                }
            } else {
                c5850lj0 = null;
            }
            j = c5850lj0;
            z2 = !AbstractC8011tn2.o(c9471zF.h);
            c9203yF = a;
            if (z2) {
                List list4 = MI.a;
                diJ = MI.j(c9471zF.h);
                if (diJ != null) {
                    p = p(c9203yF, diJ, null, 0, 14);
                }
            }
            c9203yF.x();
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return ug2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b1 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:39:0x00a9, B:41:0x00b1, B:43:0x00bd), top: B:52:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bd A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:39:0x00a9, B:41:0x00b1, B:43:0x00bd), top: B:52:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable h(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        XE xe;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Throwable th;
        PX1 px1;
        C5911ly1 c5911ly1;
        C5850lj0 c5850lj0;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        InterfaceC0460Ek1 interfaceC0460Ek4;
        int iIntValue;
        if (interfaceC4174fU instanceof XE) {
            xe = (XE) interfaceC4174fU;
            int i2 = xe.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xe.V = i2 - Integer.MIN_VALUE;
            } else {
                xe = new XE(this, interfaceC4174fU);
            }
        } else {
            xe = new XE(this, interfaceC4174fU);
        }
        Object obj = xe.T;
        XU xu = XU.O;
        int i3 = xe.V;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                xe.R = c0772Hk1;
                xe.V = 1;
                Object objD = c0772Hk1.d(xe, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5850lj0 = xe.S;
                    interfaceC0460Ek2 = xe.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek3 = interfaceC0460Ek2;
                        iIntValue = ((Number) obj).intValue();
                        if (iIntValue == 0) {
                            c5911ly1 = new C5911ly1(new Integer(0), null);
                        } else {
                            l = iIntValue;
                            a.x();
                            Integer num = new Integer(iIntValue);
                            List list = MI.a;
                            c5911ly1 = new C5911ly1(num, MI.c(c5850lj0.b, iIntValue));
                        }
                        interfaceC0460Ek4 = interfaceC0460Ek3;
                        ((C0772Hk1) interfaceC0460Ek4).f(null);
                        return c5911ly1;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                InterfaceC0460Ek1 interfaceC0460Ek5 = xe.R;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek5;
            }
            C5850lj0 c5850lj1 = j;
            if (c5850lj1 != null && (px1 = i.b) != null && !AbstractC1258Mc0.b(c5850lj1.f())) {
                OJ1 oj1 = c5850lj1.b;
                if (oj1.b == px1.c) {
                    OJ1 oj1B = oj1.b();
                    AX ax = AbstractC5651l00.a;
                    YE ye = new YE(oj1B, null);
                    xe.R = interfaceC0460Ek1;
                    xe.S = c5850lj1;
                    xe.V = 2;
                    Object objH = AbstractC5030if3.h(ax, ye, xe);
                    if (objH == xu) {
                        return xu;
                    }
                    c5850lj0 = c5850lj1;
                    interfaceC0460Ek3 = interfaceC0460Ek1;
                    obj = objH;
                    iIntValue = ((Number) obj).intValue();
                    if (iIntValue == 0) {
                        c5911ly1 = new C5911ly1(new Integer(0), null);
                    } else {
                        l = iIntValue;
                        a.x();
                        Integer num2 = new Integer(iIntValue);
                        List list2 = MI.a;
                        c5911ly1 = new C5911ly1(num2, MI.c(c5850lj0.b, iIntValue));
                    }
                    interfaceC0460Ek4 = interfaceC0460Ek3;
                    ((C0772Hk1) interfaceC0460Ek4).f(null);
                    return c5911ly1;
                }
            }
            c5911ly1 = new C5911ly1(new Integer(0), null);
            interfaceC0460Ek4 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek4).f(null);
            return c5911ly1;
        } catch (Throwable th3) {
            interfaceC0460Ek2 = interfaceC0460Ek1;
            th = th3;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(int i2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C2776aF c2776aF;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        LI li;
        InterfaceC0460Ek1 interfaceC0460Ek4;
        if (interfaceC4174fU instanceof C2776aF) {
            c2776aF = (C2776aF) interfaceC4174fU;
            int i3 = c2776aF.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2776aF.W = i3 - Integer.MIN_VALUE;
            } else {
                c2776aF = new C2776aF(this, interfaceC4174fU);
            }
        } else {
            c2776aF = new C2776aF(this, interfaceC4174fU);
        }
        Object obj = c2776aF.U;
        XU xu = XU.O;
        int i4 = c2776aF.W;
        try {
            if (i4 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                c2776aF.S = c0772Hk1;
                c2776aF.R = i2;
                c2776aF.W = 1;
                Object objD = c0772Hk1.d(c2776aF, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    li = c2776aF.T;
                    interfaceC0460Ek2 = c2776aF.S;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek3 = interfaceC0460Ek2;
                        interfaceC0460Ek4 = interfaceC0460Ek3;
                        ((C0772Hk1) interfaceC0460Ek4).f(null);
                        return li;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                i2 = c2776aF.R;
                InterfaceC0460Ek1 interfaceC0460Ek5 = c2776aF.S;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek5;
            }
            NE ne = p;
            if (ne == null) {
                li = null;
                interfaceC0460Ek4 = interfaceC0460Ek1;
            } else {
                List list = MI.a;
                LI liA = MI.a(ne.a, i2);
                C9203yF c9203yF = a;
                c2776aF.S = interfaceC0460Ek1;
                c2776aF.T = liA;
                c2776aF.W = 2;
                if (c9203yF.y(ne, liA, i2, c2776aF) == xu) {
                    return xu;
                }
                interfaceC0460Ek3 = interfaceC0460Ek1;
                li = liA;
                interfaceC0460Ek4 = interfaceC0460Ek3;
            }
            ((C0772Hk1) interfaceC0460Ek4).f(null);
            return li;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(int i2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C3044bF c3044bF;
        C9203yF c9203yF;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        OJ1 oj1;
        NE ne;
        C9203yF c9203yF2;
        LI li;
        C2020Tk2 c2020Tk2;
        if (interfaceC4174fU instanceof C3044bF) {
            c3044bF = (C3044bF) interfaceC4174fU;
            int i3 = c3044bF.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3044bF.X = i3 - Integer.MIN_VALUE;
            } else {
                c3044bF = new C3044bF(this, interfaceC4174fU);
            }
        } else {
            c3044bF = new C3044bF(this, interfaceC4174fU);
        }
        Object obj = c3044bF.V;
        XU xu = XU.O;
        int i4 = c3044bF.X;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    i2 = c3044bF.U;
                    InterfaceC0460Ek1 interfaceC0460Ek2 = (InterfaceC0460Ek1) c3044bF.S;
                    c9203yF = c3044bF.R;
                    Gg3.i(obj);
                    interfaceC0460Ek1 = interfaceC0460Ek2;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c3044bF.U;
                    oj1 = c3044bF.T;
                    ne = (NE) c3044bF.S;
                    c9203yF2 = c3044bF.R;
                    Gg3.i(obj);
                }
                li = (LI) obj;
                if (li == null) {
                    return null;
                }
                if (oj1 != null && oj1.g().contains(new Integer(i2))) {
                    DI di = ne.a;
                    List list = MI.a;
                    String strE = AbstractC5843lh3.e(di, AbstractC5843lh3.g(MI.c(oj1, i2)), li);
                    c9203yF2.getClass();
                    c2020Tk2 = z;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    z = AbstractC5030if3.f(b, null, 0, new C8131uF(strE, null), 3);
                }
                return li;
            }
            Gg3.i(obj);
            c3044bF.R = this;
            C0772Hk1 c0772Hk1 = c;
            c3044bF.S = c0772Hk1;
            c3044bF.U = i2;
            c3044bF.X = 1;
            if (c0772Hk1.d(c3044bF, null) == xu) {
                return xu;
            }
            c9203yF = this;
            interfaceC0460Ek1 = c0772Hk1;
            NE ne2 = p;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            if (ne2 == null) {
                return null;
            }
            OJ1 oj1A = AbstractC7163qd3.a(ne2.a.b);
            c3044bF.R = c9203yF;
            c3044bF.S = ne2;
            c3044bF.T = oj1A;
            c3044bF.U = i2;
            c3044bF.X = 2;
            Object objJ = c9203yF.j(i2, c3044bF);
            if (objJ == xu) {
                return xu;
            }
            oj1 = oj1A;
            ne = ne2;
            obj = objJ;
            c9203yF2 = c9203yF;
            li = (LI) obj;
            if (li == null) {
                return null;
            }
            if (oj1 != null) {
                DI di2 = ne.a;
                List list2 = MI.a;
                String strE2 = AbstractC5843lh3.e(di2, AbstractC5843lh3.g(MI.c(oj1, i2)), li);
                c9203yF2.getClass();
                c2020Tk2 = z;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                z = AbstractC5030if3.f(b, null, 0, new C8131uF(strE2, null), 3);
            }
            return li;
        } catch (Throwable th) {
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(InterfaceC4174fU interfaceC4174fU) {
        C3311cF c3311cF;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof C3311cF) {
            c3311cF = (C3311cF) interfaceC4174fU;
            int i2 = c3311cF.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3311cF.U = i2 - Integer.MIN_VALUE;
            } else {
                c3311cF = new C3311cF(this, interfaceC4174fU);
            }
        } else {
            c3311cF = new C3311cF(this, interfaceC4174fU);
        }
        Object obj = c3311cF.S;
        XU xu = XU.O;
        int i3 = c3311cF.U;
        if (i3 == 0) {
            Gg3.i(obj);
            C0772Hk1 c0772Hk2 = c;
            c3311cF.R = c0772Hk2;
            c3311cF.U = 1;
            if (c0772Hk2.d(c3311cF, null) == xu) {
                return xu;
            }
            c0772Hk1 = c0772Hk2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0772Hk1 = c3311cF.R;
            Gg3.i(obj);
        }
        try {
            NE ne = p;
            C9203yF c9203yF = a;
            if (ne != null) {
                p = p(c9203yF, ne.a, null, 0, 14);
            }
            c9203yF.x();
            return UG2.a;
        } finally {
            c0772Hk1.f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2, types: [dF, fU] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2, types: [Hk1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [yF] */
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
    public final Serializable m(String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        ?? c3579dF;
        ?? r13;
        AbstractC7731sk2 abstractC7731sk2;
        ?? r0;
        LI li;
        C5911ly1 c5911ly1;
        LI liB;
        ?? r1;
        ?? r2;
        LI li2;
        ?? r14;
        ?? r3;
        if (interfaceC4174fU instanceof C3579dF) {
            C3579dF c3579dF2 = (C3579dF) interfaceC4174fU;
            int i2 = c3579dF2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3579dF2.W = i2 - Integer.MIN_VALUE;
                c3579dF = c3579dF2;
            } else {
                c3579dF = new C3579dF(this, interfaceC4174fU);
            }
        } else {
            c3579dF = new C3579dF(this, interfaceC4174fU);
        }
        Object obj = c3579dF.U;
        XU xu = XU.O;
        int i3 = c3579dF.W;
        try {
            try {
                if (i3 == 0) {
                    Gg3.i(obj);
                    c3579dF.R = str;
                    ?? r15 = c;
                    c3579dF.S = r15;
                    c3579dF.W = 1;
                    Object objD = r15.d(c3579dF, null);
                    r13 = r15;
                    if (objD == xu) {
                        return xu;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            li2 = (LI) c3579dF.S;
                            InterfaceC0460Ek1 interfaceC0460Ek1 = (InterfaceC0460Ek1) c3579dF.R;
                            Gg3.i(obj);
                            r2 = interfaceC0460Ek1;
                            liB = li2;
                            r1 = r2;
                            c5911ly1 = new C5911ly1(liB, null);
                            r3 = r1;
                            r14 = r3;
                            ((C0772Hk1) r14).f(null);
                            return c5911ly1;
                        }
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        li = c3579dF.T;
                        abstractC7731sk2 = (AbstractC7731sk2) c3579dF.S;
                        InterfaceC0460Ek1 interfaceC0460Ek2 = (InterfaceC0460Ek1) c3579dF.R;
                        Gg3.i(obj);
                        r0 = interfaceC0460Ek2;
                        c5911ly1 = new C5911ly1(li, abstractC7731sk2);
                        r3 = r0;
                        r14 = r3;
                        ((C0772Hk1) r14).f(null);
                        return c5911ly1;
                    }
                    InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) c3579dF.S;
                    String str2 = (String) c3579dF.R;
                    Gg3.i(obj);
                    r13 = interfaceC0460Ek3;
                    str = str2;
                }
                NE ne = p;
                if (ne == null) {
                    c5911ly1 = null;
                    r14 = r13;
                } else {
                    DI di = ne.a;
                    boolean z2 = di.c instanceof II;
                    ?? r9 = a;
                    if (z2) {
                        FU0 fu0 = C8267uk2.a;
                        int iH = C8267uk2.h(str);
                        if (iH < 0) {
                            liB = new JI(9);
                        } else {
                            List list = MI.a;
                            liB = MI.b(di, iH);
                        }
                        if (iH >= 0) {
                            c3579dF.R = r13;
                            c3579dF.S = liB;
                            c3579dF.W = 2;
                            if (r9.y(ne, liB, 0, c3579dF) == xu) {
                                return xu;
                            }
                            r2 = r13;
                            li2 = liB;
                            liB = li2;
                            r1 = r2;
                        } else {
                            r1 = r13;
                        }
                        c5911ly1 = new C5911ly1(liB, null);
                        r3 = r1;
                        r14 = r3;
                    } else {
                        FU0 fu1 = C8267uk2.a;
                        AbstractC7731sk2 abstractC7731sk2F = C8267uk2.f(AbstractC7163qd3.a(di.b), str, false);
                        if (abstractC7731sk2F instanceof C7463rk2) {
                            List list2 = MI.a;
                            LI liA = MI.a(di, ((C7463rk2) abstractC7731sk2F).a);
                            int i4 = ((C7463rk2) abstractC7731sk2F).a;
                            c3579dF.R = r13;
                            c3579dF.S = abstractC7731sk2F;
                            c3579dF.T = liA;
                            c3579dF.W = 3;
                            if (r9.y(ne, liA, i4, c3579dF) == xu) {
                                return xu;
                            }
                            abstractC7731sk2 = abstractC7731sk2F;
                            r0 = r13;
                            li = liA;
                            c5911ly1 = new C5911ly1(li, abstractC7731sk2);
                            r3 = r0;
                            r14 = r3;
                        } else {
                            c5911ly1 = new C5911ly1(new JI(1), abstractC7731sk2F);
                            r14 = r13;
                        }
                    }
                }
                ((C0772Hk1) r14).f(null);
                return c5911ly1;
            } catch (Throwable th) {
                th = th;
                c3579dF = r13;
                ((C0772Hk1) c3579dF).f(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(int i2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C3846eF c3846eF;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        LI liB;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        InterfaceC0460Ek1 interfaceC0460Ek4;
        if (interfaceC4174fU instanceof C3846eF) {
            c3846eF = (C3846eF) interfaceC4174fU;
            int i3 = c3846eF.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3846eF.W = i3 - Integer.MIN_VALUE;
            } else {
                c3846eF = new C3846eF(this, interfaceC4174fU);
            }
        } else {
            c3846eF = new C3846eF(this, interfaceC4174fU);
        }
        Object obj = c3846eF.U;
        XU xu = XU.O;
        int i4 = c3846eF.W;
        try {
            if (i4 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                c3846eF.S = c0772Hk1;
                c3846eF.R = i2;
                c3846eF.W = 1;
                Object objD = c0772Hk1.d(c3846eF, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    liB = c3846eF.T;
                    interfaceC0460Ek2 = c3846eF.S;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek3 = interfaceC0460Ek2;
                        interfaceC0460Ek4 = interfaceC0460Ek3;
                        ((C0772Hk1) interfaceC0460Ek4).f(null);
                        return liB;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                i2 = c3846eF.R;
                InterfaceC0460Ek1 interfaceC0460Ek5 = c3846eF.S;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek5;
            }
            NE ne = p;
            if (ne == null) {
                liB = null;
                interfaceC0460Ek4 = interfaceC0460Ek1;
            } else {
                List list = MI.a;
                liB = MI.b(ne.a, i2);
                C9203yF c9203yF = a;
                c3846eF.S = interfaceC0460Ek1;
                c3846eF.T = liB;
                c3846eF.W = 2;
                if (c9203yF.y(ne, liB, 0, c3846eF) == xu) {
                    return xu;
                }
                interfaceC0460Ek3 = interfaceC0460Ek1;
                interfaceC0460Ek4 = interfaceC0460Ek3;
            }
            ((C0772Hk1) interfaceC0460Ek4).f(null);
            return liB;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x007d, please report this as an issue */
    public final Object o(int i2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4114fF c4114fF;
        C9203yF c9203yF;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        NE ne;
        C9203yF c9203yF2;
        LI li;
        C2020Tk2 c2020Tk2;
        if (interfaceC4174fU instanceof C4114fF) {
            c4114fF = (C4114fF) interfaceC4174fU;
            int i3 = c4114fF.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4114fF.W = i3 - Integer.MIN_VALUE;
            } else {
                c4114fF = new C4114fF(this, interfaceC4174fU);
            }
        } else {
            c4114fF = new C4114fF(this, interfaceC4174fU);
        }
        Object obj = c4114fF.U;
        XU xu = XU.O;
        int i4 = c4114fF.W;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    i2 = c4114fF.T;
                    InterfaceC0460Ek1 interfaceC0460Ek2 = (InterfaceC0460Ek1) c4114fF.S;
                    c9203yF = c4114fF.R;
                    Gg3.i(obj);
                    interfaceC0460Ek1 = interfaceC0460Ek2;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c4114fF.T;
                    ne = (NE) c4114fF.S;
                    c9203yF2 = c4114fF.R;
                    Gg3.i(obj);
                }
                li = (LI) obj;
                if (li == null) {
                    return null;
                }
                DI di = ne.a;
                StringBuilder sb = new StringBuilder();
                sb.append((char) ((i2 & 7) + 97));
                sb.append((char) ((i2 >> 3) + 49));
                String strE = AbstractC5843lh3.e(di, sb.toString() + " ghar", li);
                c9203yF2.getClass();
                c2020Tk2 = z;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                z = AbstractC5030if3.f(b, null, 0, new C8131uF(strE, null), 3);
                return li;
            }
            Gg3.i(obj);
            c4114fF.R = this;
            C0772Hk1 c0772Hk1 = c;
            c4114fF.S = c0772Hk1;
            c4114fF.T = i2;
            c4114fF.W = 1;
            if (c0772Hk1.d(c4114fF, null) == xu) {
                return xu;
            }
            c9203yF = this;
            interfaceC0460Ek1 = c0772Hk1;
            NE ne2 = p;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            if (ne2 == null) {
                return null;
            }
            c4114fF.R = c9203yF;
            c4114fF.S = ne2;
            c4114fF.T = i2;
            c4114fF.W = 2;
            Object objN = c9203yF.n(i2, c4114fF);
            if (objN == xu) {
                return xu;
            }
            ne = ne2;
            obj = objN;
            c9203yF2 = c9203yF;
            li = (LI) obj;
            if (li == null) {
                return null;
            }
            DI di2 = ne.a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append((char) ((i2 & 7) + 97));
            sb2.append((char) ((i2 >> 3) + 49));
            String strE2 = AbstractC5843lh3.e(di2, sb2.toString() + " ghar", li);
            c9203yF2.getClass();
            c2020Tk2 = z;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            z = AbstractC5030if3.f(b, null, 0, new C8131uF(strE2, null), 3);
            return li;
        } catch (Throwable th) {
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0223 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:15:0x0046, B:92:0x026c, B:82:0x0236, B:84:0x023a, B:88:0x0254, B:75:0x0207, B:77:0x0223), top: B:97:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0233 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0234  */
    /* JADX WARN: Code duplicated, block: B:82:0x0236 A[Catch: all -> 0x0050, PHI: r0 r1 r2 r5
  0x0236: PHI (r0v12 ??) = (r0v21 ??), (r0v22 ??) binds: [B:76:0x0221, B:81:0x0235] A[DONT_GENERATE, DONT_INLINE]
  0x0236: PHI (r1v18 Yu1) = (r1v15 Yu1), (r1v22 Yu1) binds: [B:76:0x0221, B:81:0x0235] A[DONT_GENERATE, DONT_INLINE]
  0x0236: PHI (r2v15 ??) = (r2v29 ??), (r2v16 ??) binds: [B:76:0x0221, B:81:0x0235] A[DONT_GENERATE, DONT_INLINE]
  0x0236: PHI (r5v8 lj0) = (r5v5 lj0), (r5v10 lj0) binds: [B:76:0x0221, B:81:0x0235] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0050, blocks: (B:15:0x0046, B:92:0x026c, B:82:0x0236, B:84:0x023a, B:88:0x0254, B:75:0x0207, B:77:0x0223), top: B:97:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:84:0x023a A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:15:0x0046, B:92:0x026c, B:82:0x0236, B:84:0x023a, B:88:0x0254, B:75:0x0207, B:77:0x0223), top: B:97:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:85:0x024e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0266 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x0267  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [gF, hU] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v5, types: [Hk1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [fU, gF] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [fU, gF] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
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
    public final Object q(Integer num, Boolean bool, Integer num2, Boolean bool2, boolean z2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        ?? c4382gF;
        Integer num3;
        Boolean bool3;
        boolean z3;
        Boolean bool4;
        Integer num4;
        ?? r5;
        C5850lj0 c5850lj0;
        ?? r2;
        long jNanoTime;
        Object objH;
        ?? r3;
        C5850lj0 c5850lj1;
        ?? r0;
        C2579Yu1 c2579Yu1;
        long jNanoTime2;
        long jG;
        ?? r10;
        ?? r1;
        AI ai;
        VI1 vi1B;
        ?? r4;
        ?? r6;
        AI ai2;
        VI1 vi1;
        C5850lj0 c5850lj2;
        ?? r7;
        ?? r8;
        ?? r9;
        if (interfaceC4174fU instanceof C4382gF) {
            C4382gF c4382gF2 = (C4382gF) interfaceC4174fU;
            int i2 = c4382gF2.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4382gF2.a0 = i2 - Integer.MIN_VALUE;
                c4382gF = c4382gF2;
            } else {
                c4382gF = new C4382gF(this, interfaceC4174fU);
            }
        } else {
            c4382gF = new C4382gF(this, interfaceC4174fU);
        }
        Object obj = c4382gF.Y;
        XU xu = XU.O;
        ?? r11 = c4382gF.a0;
        C9203yF c9203yF = a;
        try {
            try {
                if (r11 != 0) {
                    if (r11 == 1) {
                        boolean z4 = c4382gF.W;
                        C0772Hk1 c0772Hk1 = c4382gF.V;
                        bool3 = (Boolean) c4382gF.U;
                        Integer num5 = (Integer) c4382gF.T;
                        bool4 = (Boolean) c4382gF.S;
                        num4 = (Integer) c4382gF.R;
                        Gg3.i(obj);
                        z3 = z4;
                        r5 = c0772Hk1;
                        num3 = num5;
                    } else if (r11 == 2) {
                        jNanoTime = c4382gF.X;
                        C5850lj0 c5850lj3 = (C5850lj0) c4382gF.S;
                        InterfaceC0460Ek1 interfaceC0460Ek1 = (InterfaceC0460Ek1) c4382gF.R;
                        Gg3.i(obj);
                        objH = obj;
                        r0 = c4382gF;
                        r3 = interfaceC0460Ek1;
                        c5850lj1 = c5850lj3;
                        c2579Yu1 = (C2579Yu1) objH;
                        jNanoTime2 = (System.nanoTime() - jNanoTime) / ((long) 1000000);
                        jG = ((long) w.g(0, 500)) + 600;
                        r8 = r0;
                        r7 = r3;
                        if (jNanoTime2 < jG) {
                            r0.R = r3;
                            r0.S = c5850lj1;
                            r0.T = c2579Yu1;
                            r0.a0 = 3;
                            if (R03.b(jG - jNanoTime2, r0) == xu) {
                                return xu;
                            }
                            r10 = r3;
                            r9 = r0;
                            r7 = r10;
                            r8 = r9;
                            o = false;
                            if (c2579Yu1 != null) {
                                List list = MI.a;
                                AI aiC = MI.c(c5850lj1.b, c2579Yu1.a);
                                c5850lj0 = c5850lj1;
                                vi1B = c5850lj1.b(c2579Yu1.a);
                                ai = aiC;
                                r6 = r8;
                                r4 = r7;
                            } else {
                                c5850lj0 = c5850lj1;
                                r1 = r8;
                                r2 = r7;
                                ai = null;
                                vi1B = null;
                                r6 = r1;
                                r4 = r2;
                            }
                        } else {
                            o = false;
                            if (c2579Yu1 != null) {
                                List list2 = MI.a;
                                AI aiC2 = MI.c(c5850lj1.b, c2579Yu1.a);
                                c5850lj0 = c5850lj1;
                                vi1B = c5850lj1.b(c2579Yu1.a);
                                ai = aiC2;
                                r6 = r8;
                                r4 = r7;
                            } else {
                                c5850lj0 = c5850lj1;
                                r1 = r8;
                                r2 = r7;
                                ai = null;
                                vi1B = null;
                                r6 = r1;
                                r4 = r2;
                            }
                        }
                        r6.R = r4;
                        r6.S = c5850lj0;
                        r6.T = vi1B;
                        r6.U = ai;
                        r6.V = null;
                        r6.a0 = 4;
                        if (v(r6) == xu) {
                            return xu;
                        }
                        ai2 = ai;
                        vi1 = vi1B;
                        c5850lj2 = c5850lj0;
                        c4382gF = r4;
                    } else if (r11 == 3) {
                        c2579Yu1 = (C2579Yu1) c4382gF.T;
                        c5850lj1 = (C5850lj0) c4382gF.S;
                        InterfaceC0460Ek1 interfaceC0460Ek2 = (InterfaceC0460Ek1) c4382gF.R;
                        try {
                            Gg3.i(obj);
                            r9 = c4382gF;
                            r10 = interfaceC0460Ek2;
                            r7 = r10;
                            r8 = r9;
                            o = false;
                            if (c2579Yu1 != null) {
                                List list3 = MI.a;
                                AI aiC3 = MI.c(c5850lj1.b, c2579Yu1.a);
                                c5850lj0 = c5850lj1;
                                vi1B = c5850lj1.b(c2579Yu1.a);
                                ai = aiC3;
                                r6 = r8;
                                r4 = r7;
                            } else {
                                c5850lj0 = c5850lj1;
                                r1 = r8;
                                r2 = r7;
                                ai = null;
                                vi1B = null;
                                r6 = r1;
                                r4 = r2;
                            }
                            r6.R = r4;
                            r6.S = c5850lj0;
                            r6.T = vi1B;
                            r6.U = ai;
                            r6.V = null;
                            r6.a0 = 4;
                            if (v(r6) == xu) {
                                return xu;
                            }
                            ai2 = ai;
                            vi1 = vi1B;
                            c5850lj2 = c5850lj0;
                            c4382gF = r4;
                        } catch (Throwable th) {
                            th = th;
                            c4382gF = interfaceC0460Ek2;
                            ((C0772Hk1) c4382gF).f(null);
                            throw th;
                        }
                    } else {
                        if (r11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AI ai3 = (AI) c4382gF.U;
                        VI1 vi2 = (VI1) c4382gF.T;
                        C5850lj0 c5850lj4 = (C5850lj0) c4382gF.S;
                        InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) c4382gF.R;
                        Gg3.i(obj);
                        ai2 = ai3;
                        vi1 = vi2;
                        c5850lj2 = c5850lj4;
                        c4382gF = interfaceC0460Ek3;
                    }
                    c9203yF.x();
                    OE oeZ = z(c5850lj2, null, null, vi1, ai2, null, null, null);
                    ((C0772Hk1) c4382gF).f(null);
                    return oeZ;
                }
                Gg3.i(obj);
                ?? r12 = c;
                c4382gF.R = num;
                c4382gF.S = bool;
                num3 = num2;
                c4382gF.T = num3;
                bool3 = bool2;
                c4382gF.U = bool3;
                c4382gF.V = r12;
                z3 = z2;
                c4382gF.W = z3;
                c4382gF.a0 = 1;
                if (r12.d(c4382gF, null) == xu) {
                    return xu;
                }
                bool4 = bool;
                num4 = num;
                r5 = r12;
                B = z3 ? System.currentTimeMillis() : 0L;
                C9471zF c9471zFA = i.a;
                if (bool4 != null) {
                    c9471zFA = C9471zF.a(c9471zFA, 0, 0, bool4.booleanValue(), 0, false, null, null, null, 251);
                }
                C9471zF c9471zFA2 = c9471zFA;
                if (num3 != null) {
                    List list4 = O60.k;
                    c9471zFA2 = C9471zF.a(c9471zFA2, 0, 0, bool4 != null ? bool4.booleanValue() : false, F63.d(num3.intValue()), false, null, null, null, 243);
                }
                C9471zF c9471zFA3 = c9471zFA2;
                if (bool3 != null) {
                    c9471zFA3 = C9471zF.a(c9471zFA3, 0, 0, false, 0, bool3.booleanValue(), null, null, null, 239);
                }
                C9471zF c9471zF = c9471zFA3;
                int iIntValue = num4 != null ? num4.intValue() : w.b() ? 0 : 1;
                boolean z5 = c9471zF.c;
                int i3 = c9471zF.d;
                int i4 = c9471zF.a;
                List list5 = O60.k;
                if (z5) {
                    i3 = i4;
                }
                int iD = F63.d(i3);
                c5850lj0 = new C5850lj0();
                j = c5850lj0;
                k = null;
                l = 0;
                m = null;
                n = null;
                C.b();
                C2020Tk2 c2020Tk2 = r;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                s = JE.a;
                C0340Dg1 c0340Dg1 = (C0340Dg1) u.getValue();
                AbstractC0450Ei.x(c0340Dg1.b, 0L);
                AbstractC0450Ei.s(0, c0340Dg1.c);
                AbstractC0450Ei.s(0, c0340Dg1.d);
                AbstractC0450Ei.t(c0340Dg1.e);
                AbstractC0450Ei.t(c0340Dg1.f);
                for (int[] iArr : c0340Dg1.j) {
                    AbstractC0450Ei.s(0, iArr);
                }
                i = HE.a(i, c9471zF, new PX1("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1", Q50.O, iIntValue, iD, -1, System.currentTimeMillis(), 0), 4);
                if (iIntValue == 1) {
                    o = true;
                    c9203yF.x();
                    OJ1 oj1B = c5850lj0.b.b();
                    jNanoTime = System.nanoTime();
                    AX ax = AbstractC5651l00.a;
                    C4650hF c4650hF = new C4650hF(oj1B, iD, null);
                    c4382gF.R = r5;
                    c4382gF.S = c5850lj0;
                    c4382gF.T = null;
                    c4382gF.U = null;
                    c4382gF.V = null;
                    c4382gF.X = jNanoTime;
                    c4382gF.a0 = 2;
                    objH = AbstractC5030if3.h(ax, c4650hF, c4382gF);
                    if (objH == xu) {
                        return xu;
                    }
                    r3 = r5;
                    c5850lj1 = c5850lj0;
                    r0 = c4382gF;
                    c2579Yu1 = (C2579Yu1) objH;
                    jNanoTime2 = (System.nanoTime() - jNanoTime) / ((long) 1000000);
                    jG = ((long) w.g(0, 500)) + 600;
                    r8 = r0;
                    r7 = r3;
                    if (jNanoTime2 < jG) {
                        r0.R = r3;
                        r0.S = c5850lj1;
                        r0.T = c2579Yu1;
                        r0.a0 = 3;
                        if (R03.b(jG - jNanoTime2, r0) == xu) {
                            return xu;
                        }
                        r10 = r3;
                        r9 = r0;
                        r7 = r10;
                        r8 = r9;
                        o = false;
                        if (c2579Yu1 != null) {
                            List list6 = MI.a;
                            AI aiC4 = MI.c(c5850lj1.b, c2579Yu1.a);
                            c5850lj0 = c5850lj1;
                            vi1B = c5850lj1.b(c2579Yu1.a);
                            ai = aiC4;
                            r6 = r8;
                            r4 = r7;
                        } else {
                            c5850lj0 = c5850lj1;
                            r1 = r8;
                            r2 = r7;
                        }
                    } else {
                        o = false;
                        if (c2579Yu1 != null) {
                            List list7 = MI.a;
                            AI aiC5 = MI.c(c5850lj1.b, c2579Yu1.a);
                            c5850lj0 = c5850lj1;
                            vi1B = c5850lj1.b(c2579Yu1.a);
                            ai = aiC5;
                            r6 = r8;
                            r4 = r7;
                        } else {
                            c5850lj0 = c5850lj1;
                            r1 = r8;
                            r2 = r7;
                        }
                    }
                    r6.R = r4;
                    r6.S = c5850lj0;
                    r6.T = vi1B;
                    r6.U = ai;
                    r6.V = null;
                    r6.a0 = 4;
                    if (v(r6) == xu) {
                        return xu;
                    }
                    ai2 = ai;
                    vi1 = vi1B;
                    c5850lj2 = c5850lj0;
                    c4382gF = r4;
                    c9203yF.x();
                    OE oeZ2 = z(c5850lj2, null, null, vi1, ai2, null, null, null);
                    ((C0772Hk1) c4382gF).f(null);
                    return oeZ2;
                }
                r2 = r5;
                r1 = c4382gF;
                ai = null;
                vi1B = null;
                r6 = r1;
                r4 = r2;
                r6.R = r4;
                r6.S = c5850lj0;
                r6.T = vi1B;
                r6.U = ai;
                r6.V = null;
                r6.a0 = 4;
                if (v(r6) == xu) {
                    return xu;
                }
                ai2 = ai;
                vi1 = vi1B;
                c5850lj2 = c5850lj0;
                c4382gF = r4;
                c9203yF.x();
                OE oeZ3 = z(c5850lj2, null, null, vi1, ai2, null, null, null);
                ((C0772Hk1) c4382gF).f(null);
                return oeZ3;
            } catch (Throwable th2) {
                th = th2;
                c4382gF = r11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(InterfaceC4174fU interfaceC4174fU) {
        C4918iF c4918iF;
        C0772Hk1 c0772Hk1;
        C9203yF c9203yF;
        DI diH;
        DI di;
        if (interfaceC4174fU instanceof C4918iF) {
            c4918iF = (C4918iF) interfaceC4174fU;
            int i2 = c4918iF.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4918iF.V = i2 - Integer.MIN_VALUE;
            } else {
                c4918iF = new C4918iF(this, interfaceC4174fU);
            }
        } else {
            c4918iF = new C4918iF(this, interfaceC4174fU);
        }
        Object objT = c4918iF.T;
        XU xu = XU.O;
        int i3 = c4918iF.V;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    c0772Hk1 = c4918iF.S;
                    c9203yF = c4918iF.R;
                    Gg3.i(objT);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(objT);
                }
            }
            Gg3.i(objT);
            c4918iF.R = this;
            c0772Hk1 = c;
            c4918iF.S = c0772Hk1;
            c4918iF.V = 1;
            if (c0772Hk1.d(c4918iF, null) == xu) {
                return xu;
            }
            c9203yF = this;
            NE ne = p;
            String str = (ne == null || (di = ne.a) == null) ? null : di.a;
            c0772Hk1.f(null);
            if (str == null) {
                diH = null;
            } else {
                List list = MI.a;
                diH = MI.h(str);
            }
            if (diH == null && str != null) {
                return null;
            }
            String str2 = diH != null ? diH.a : null;
            c4918iF.R = null;
            c4918iF.S = null;
            c4918iF.V = 2;
            objT = t(c9203yF, null, str2, c4918iF, 1);
            return objT == xu ? xu : objT;
        } catch (Throwable th) {
            c0772Hk1.f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object s(String str, String str2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C5184jF c5184jF;
        String str3;
        String str4;
        C0772Hk1 c0772Hk1;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        DI diD;
        Object next;
        DI di;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof C5184jF) {
            c5184jF = (C5184jF) interfaceC4174fU;
            int i2 = c5184jF.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5184jF.W = i2 - Integer.MIN_VALUE;
            } else {
                c5184jF = new C5184jF(this, interfaceC4174fU);
            }
        } else {
            c5184jF = new C5184jF(this, interfaceC4174fU);
        }
        Object obj = c5184jF.U;
        XU xu = XU.O;
        int i3 = c5184jF.W;
        C9203yF c9203yF = a;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                str3 = str;
                c5184jF.R = str3;
                str4 = str2;
                c5184jF.S = str4;
                C0772Hk1 c0772Hk2 = c;
                c5184jF.T = c0772Hk2;
                c5184jF.W = 1;
                Object objD = c0772Hk2.d(c5184jF, null);
                c0772Hk1 = c0772Hk2;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    di = (DI) c5184jF.S;
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c5184jF.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek1 = interfaceC0460Ek1;
                        c9203yF.x();
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return di;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk3 = c5184jF.T;
                String str5 = (String) c5184jF.S;
                String str6 = (String) c5184jF.R;
                Gg3.i(obj);
                str3 = str6;
                c0772Hk1 = c0772Hk3;
                str4 = str5;
            }
            Set set = i.a.f;
            if (str4 != null) {
                List list = MI.a;
                diD = MI.j(str4);
            } else if (str3 != null) {
                List list2 = MI.a;
                BI biF = MI.f(str3);
                if (biF != null) {
                    List list3 = biF.c;
                    Iterator it = list3.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(!set.contains(((DI) next).a)));
                    DI di2 = (DI) next;
                    if (di2 == null) {
                        di2 = (DI) AbstractC6552oM.I(list3);
                    }
                    diD = di2;
                } else {
                    diD = null;
                }
            } else {
                List list4 = MI.a;
                diD = MI.d(set);
                if (diD == null) {
                    diD = (DI) AbstractC6552oM.I(((BI) AbstractC6552oM.I(MI.b)).c);
                }
            }
            if (diD == null) {
                di = null;
                interfaceC0460Ek2 = c0772Hk1;
            } else {
                p = p(c9203yF, diD, null, 0, 14);
                q = System.currentTimeMillis();
                HE he = i;
                i = HE.a(he, C9471zF.a(he.a, 0, 0, false, 0, false, null, null, diD.a, 127), null, 6);
                c5184jF.R = c0772Hk1;
                c5184jF.S = diD;
                c5184jF.T = null;
                c5184jF.W = 2;
                if (v(c5184jF) == xu) {
                    return xu;
                }
                di = diD;
                interfaceC0460Ek1 = c0772Hk1;
                c9203yF.x();
                interfaceC0460Ek2 = interfaceC0460Ek1;
            }
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return di;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek1 = c0772Hk1;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(String str, InterfaceC4174fU interfaceC4174fU) {
        C5452kF c5452kF;
        C0772Hk1 c0772Hk1;
        Object next;
        DI di;
        if (interfaceC4174fU instanceof C5452kF) {
            c5452kF = (C5452kF) interfaceC4174fU;
            int i2 = c5452kF.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5452kF.V = i2 - Integer.MIN_VALUE;
            } else {
                c5452kF = new C5452kF(this, interfaceC4174fU);
            }
        } else {
            c5452kF = new C5452kF(this, interfaceC4174fU);
        }
        Object obj = c5452kF.T;
        XU xu = XU.O;
        int i3 = c5452kF.V;
        if (i3 == 0) {
            Gg3.i(obj);
            c5452kF.R = str;
            c0772Hk1 = c;
            c5452kF.S = c0772Hk1;
            c5452kF.V = 1;
            if (c0772Hk1.d(c5452kF, null) == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C0772Hk1 c0772Hk2 = c5452kF.S;
            String str2 = c5452kF.R;
            Gg3.i(obj);
            c0772Hk1 = c0772Hk2;
            str = str2;
        }
        try {
            Iterator it = MI.a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((CI) next).a, str));
            CI ci = (CI) next;
            if (ci == null) {
                di = null;
            } else {
                di = new DI("puzzle." + ci.a, ci.b, EI.c);
                C9203yF c9203yF = a;
                p = p(c9203yF, di, null, 0, 14);
                q = System.currentTimeMillis();
                c9203yF.x();
            }
            return di;
        } finally {
            c0772Hk1.f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0337 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x0338  */
    /* JADX WARN: Code duplicated, block: B:70:0x020c  */
    /* JADX WARN: Code duplicated, block: B:72:0x023f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0240  */
    /* JADX WARN: Code duplicated, block: B:76:0x0265  */
    /* JADX WARN: Code duplicated, block: B:78:0x0272  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0281  */
    /* JADX WARN: Code duplicated, block: B:83:0x029e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x029f  */
    /* JADX WARN: Code duplicated, block: B:86:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:88:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:90:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:91:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ec A[LOOP:0: B:93:0x02e6->B:95:0x02ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0311  */
    public final Object w(int i2, AbstractC7731sk2 abstractC7731sk2, QE qe, InterfaceC4174fU interfaceC4174fU) {
        C5988mF c5988mF;
        C5850lj0 c5850lj0;
        PX1 px1;
        OJ1 oj1B;
        AI aiC;
        VI1 vi1B;
        AbstractC7731sk2 abstractC7731sk3;
        int i3;
        QE qe2;
        LE le;
        C9203yF c9203yF;
        VI1 vi1;
        VI1 vi2;
        AI ai;
        C5850lj0 c5850lj1;
        boolean z2;
        AI aiC2;
        LE le2;
        VI1 vi1B2;
        long jNanoTime;
        Object objH;
        PX1 px2;
        C9203yF c9203yF2;
        C5850lj0 c5850lj2;
        long j2;
        QE qe3;
        C2579Yu1 c2579Yu1;
        long jNanoTime2;
        QE qe4;
        XW2 xw2;
        long jG;
        long j3;
        long j4;
        C5850lj0 c5850lj3;
        AI ai2;
        PX1 px3;
        C5850lj0 c5850lj4;
        AbstractC7731sk2 abstractC7731sk4;
        ArrayList arrayList;
        Iterator it;
        ME meG;
        AI ai3;
        VI1 vi3;
        LE le3;
        VI1 vi4;
        AI ai4;
        C5850lj0 c5850lj5;
        ME me;
        AbstractC7731sk2 abstractC7731sk5;
        C9203yF c9203yF3;
        if (interfaceC4174fU instanceof C5988mF) {
            c5988mF = (C5988mF) interfaceC4174fU;
            int i4 = c5988mF.e0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c5988mF.e0 = i4 - Integer.MIN_VALUE;
            } else {
                c5988mF = new C5988mF(this, interfaceC4174fU);
            }
        } else {
            c5988mF = new C5988mF(this, interfaceC4174fU);
        }
        Object obj = c5988mF.c0;
        XU xu = XU.O;
        int i5 = c5988mF.e0;
        if (i5 == 0) {
            Gg3.i(obj);
            c5850lj0 = j;
            int i6 = 1;
            if (c5850lj0 == null) {
                return new OE(i6, 0, 0, false, 0, 0, 8190);
            }
            px1 = i.b;
            if (px1 == null) {
                return new OE(i6, 0, 0, false, 0, 0, 8190);
            }
            if (AbstractC1258Mc0.b(c5850lj0.f())) {
                return d(c5850lj0, 3);
            }
            OJ1 oj1 = c5850lj0.b;
            if (oj1.b != px1.c) {
                return d(c5850lj0, 2);
            }
            if (!c5850lj0.a().contains(new Integer(i2))) {
                return d(c5850lj0, 4);
            }
            oj1B = oj1.b();
            List list = MI.a;
            aiC = MI.c(oj1, i2);
            vi1B = c5850lj0.b(i2);
            if (vi1B == null) {
                return d(c5850lj0, 4);
            }
            l = 0;
            m = null;
            o = !AbstractC1258Mc0.b(c5850lj0.f());
            x();
            int i7 = px1.g + 1;
            if (i.a.e) {
                AX ax = AbstractC5651l00.a;
                C6524oF c6524oF = new C6524oF(oj1B, i2, c5850lj0, null);
                c5988mF.R = this;
                c5988mF.S = abstractC7731sk2;
                c5988mF.T = qe;
                c5988mF.U = c5850lj0;
                c5988mF.V = px1;
                c5988mF.W = oj1B;
                c5988mF.X = aiC;
                c5988mF.Y = vi1B;
                c5988mF.a0 = i7;
                c5988mF.e0 = 1;
                Object objH2 = AbstractC5030if3.h(ax, c6524oF, c5988mF);
                if (objH2 == xu) {
                    return xu;
                }
                abstractC7731sk3 = abstractC7731sk2;
                i3 = i7;
                vi1 = vi1B;
                obj = objH2;
                qe2 = qe;
                c9203yF = this;
            } else {
                abstractC7731sk3 = abstractC7731sk2;
                i3 = i7;
                qe2 = qe;
                le = null;
                c9203yF = this;
            }
            m = le;
            if (AbstractC1258Mc0.b(c5850lj0.f())) {
                vi2 = vi1B;
                ai = aiC;
                c5850lj1 = c5850lj0;
                z2 = false;
                aiC2 = null;
                le2 = le;
                vi1B2 = null;
            } else {
                jNanoTime = System.nanoTime();
                OJ1 oj1B2 = c5850lj0.b.b();
                AX ax2 = AbstractC5651l00.a;
                C6256nF c6256nF = new C6256nF(oj1B2, px1, null);
                c5988mF.R = c9203yF;
                c5988mF.S = abstractC7731sk3;
                c5988mF.T = qe2;
                c5988mF.U = c5850lj0;
                c5988mF.V = px1;
                c5988mF.W = aiC;
                c5988mF.X = vi1B;
                c5988mF.Y = le;
                c5988mF.a0 = i3;
                c5988mF.b0 = jNanoTime;
                c5988mF.e0 = 2;
                objH = AbstractC5030if3.h(ax2, c6256nF, c5988mF);
                xu = xu;
                if (objH == xu) {
                    return xu;
                }
                vi2 = vi1B;
                obj = objH;
                le2 = le;
                abstractC7731sk3 = abstractC7731sk3;
                px2 = px1;
                c9203yF2 = c9203yF;
                c5850lj2 = c5850lj0;
                j2 = jNanoTime;
                QE qe5 = qe2;
                ai = aiC;
                qe3 = qe5;
                c2579Yu1 = (C2579Yu1) obj;
                jNanoTime2 = (System.nanoTime() - j2) / ((long) 1000000);
                qe4 = QE.O;
                xw2 = w;
                if (qe3 == qe4) {
                    jG = xw2.g(0, 1500);
                    j3 = 1700;
                } else {
                    jG = xw2.g(0, 500);
                    j3 = 600;
                }
                j4 = jG + j3;
                if (jNanoTime2 < j4) {
                    c5988mF.R = c9203yF2;
                    c5988mF.S = abstractC7731sk3;
                    c5988mF.T = c5850lj2;
                    c5988mF.U = px2;
                    c5988mF.V = ai;
                    c5988mF.W = vi2;
                    c5988mF.X = le2;
                    c5988mF.Y = c2579Yu1;
                    c5988mF.a0 = i3;
                    c5988mF.e0 = 3;
                    if (R03.b(j4 - jNanoTime2, c5988mF) == xu) {
                        return xu;
                    }
                    ai2 = ai;
                    px3 = px2;
                    c5850lj4 = c5850lj2;
                    abstractC7731sk4 = abstractC7731sk3;
                    c9203yF = c9203yF2;
                    px1 = px3;
                    c5850lj3 = c5850lj4;
                    abstractC7731sk3 = abstractC7731sk4;
                    ai = ai2;
                } else {
                    c5850lj3 = c5850lj2;
                    c9203yF = c9203yF2;
                    px1 = px2;
                }
                if (c2579Yu1 != null) {
                    List list2 = MI.a;
                    OJ1 oj2 = c5850lj3.b;
                    int i8 = c2579Yu1.a;
                    aiC2 = MI.c(oj2, i8);
                    vi1B2 = c5850lj3.b(i8);
                } else {
                    aiC2 = null;
                    vi1B2 = null;
                }
                c5850lj1 = c5850lj3;
                z2 = false;
            }
            o = z2;
            HE he = i;
            ArrayList arrayList2 = c5850lj1.c;
            arrayList = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
            it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((VI1) it.next()).c);
            }
            meG = null;
            i = HE.a(he, null, PX1.a(px1, arrayList, 0, i3, 61), 5);
            if (AbstractC1258Mc0.b(c5850lj1.f())) {
                c9203yF.getClass();
                meG = g(c5850lj1);
            }
            c5988mF.R = c9203yF;
            c5988mF.S = abstractC7731sk3;
            c5988mF.T = c5850lj1;
            c5988mF.U = ai;
            c5988mF.V = vi2;
            c5988mF.W = le2;
            c5988mF.X = vi1B2;
            c5988mF.Y = aiC2;
            c5988mF.Z = meG;
            c5988mF.e0 = 4;
            c9203yF.getClass();
            if (v(c5988mF) == xu) {
                return xu;
            }
            ai3 = aiC2;
            vi3 = vi1B2;
            le3 = le2;
            vi4 = vi2;
            ai4 = ai;
            c5850lj5 = c5850lj1;
            me = meG;
            abstractC7731sk5 = abstractC7731sk3;
            c9203yF3 = c9203yF;
            c9203yF3.x();
            return z(c5850lj5, abstractC7731sk5, vi4, vi3, ai3, le3, me, ai4);
        }
        if (i5 == 1) {
            i3 = c5988mF.a0;
            vi1 = (VI1) c5988mF.Y;
            aiC = (AI) c5988mF.X;
            oj1B = (OJ1) c5988mF.W;
            px1 = (PX1) c5988mF.V;
            c5850lj0 = (C5850lj0) c5988mF.U;
            qe2 = (QE) c5988mF.T;
            abstractC7731sk3 = c5988mF.S;
            c9203yF = c5988mF.R;
            Gg3.i(obj);
        } else if (i5 == 2) {
            j2 = c5988mF.b0;
            i3 = c5988mF.a0;
            LE le4 = (LE) c5988mF.Y;
            VI1 vi5 = (VI1) c5988mF.X;
            ai = (AI) c5988mF.W;
            px2 = (PX1) c5988mF.V;
            c5850lj2 = (C5850lj0) c5988mF.U;
            qe3 = (QE) c5988mF.T;
            abstractC7731sk3 = c5988mF.S;
            c9203yF2 = c5988mF.R;
            Gg3.i(obj);
            vi2 = vi5;
            le2 = le4;
            c2579Yu1 = (C2579Yu1) obj;
            jNanoTime2 = (System.nanoTime() - j2) / ((long) 1000000);
            qe4 = QE.O;
            xw2 = w;
            if (qe3 == qe4) {
                jG = xw2.g(0, 1500);
                j3 = 1700;
            } else {
                jG = xw2.g(0, 500);
                j3 = 600;
            }
            j4 = jG + j3;
            if (jNanoTime2 < j4) {
                c5988mF.R = c9203yF2;
                c5988mF.S = abstractC7731sk3;
                c5988mF.T = c5850lj2;
                c5988mF.U = px2;
                c5988mF.V = ai;
                c5988mF.W = vi2;
                c5988mF.X = le2;
                c5988mF.Y = c2579Yu1;
                c5988mF.a0 = i3;
                c5988mF.e0 = 3;
                if (R03.b(j4 - jNanoTime2, c5988mF) == xu) {
                    return xu;
                }
                ai2 = ai;
                px3 = px2;
                c5850lj4 = c5850lj2;
                abstractC7731sk4 = abstractC7731sk3;
                c9203yF = c9203yF2;
                px1 = px3;
                c5850lj3 = c5850lj4;
                abstractC7731sk3 = abstractC7731sk4;
                ai = ai2;
            } else {
                c5850lj3 = c5850lj2;
                c9203yF = c9203yF2;
                px1 = px2;
            }
            if (c2579Yu1 != null) {
                List list3 = MI.a;
                OJ1 oj3 = c5850lj3.b;
                int i9 = c2579Yu1.a;
                aiC2 = MI.c(oj3, i9);
                vi1B2 = c5850lj3.b(i9);
            } else {
                aiC2 = null;
                vi1B2 = null;
            }
            c5850lj1 = c5850lj3;
            z2 = false;
            o = z2;
            HE he2 = i;
            ArrayList arrayList3 = c5850lj1.c;
            arrayList = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
            it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList.add(((VI1) it.next()).c);
            }
            meG = null;
            i = HE.a(he2, null, PX1.a(px1, arrayList, 0, i3, 61), 5);
            if (AbstractC1258Mc0.b(c5850lj1.f())) {
                c9203yF.getClass();
                meG = g(c5850lj1);
            }
            c5988mF.R = c9203yF;
            c5988mF.S = abstractC7731sk3;
            c5988mF.T = c5850lj1;
            c5988mF.U = ai;
            c5988mF.V = vi2;
            c5988mF.W = le2;
            c5988mF.X = vi1B2;
            c5988mF.Y = aiC2;
            c5988mF.Z = meG;
            c5988mF.e0 = 4;
            c9203yF.getClass();
            if (v(c5988mF) == xu) {
                return xu;
            }
            ai3 = aiC2;
            vi3 = vi1B2;
            le3 = le2;
            vi4 = vi2;
            ai4 = ai;
            c5850lj5 = c5850lj1;
            me = meG;
            abstractC7731sk5 = abstractC7731sk3;
            c9203yF3 = c9203yF;
        } else if (i5 == 3) {
            i3 = c5988mF.a0;
            c2579Yu1 = (C2579Yu1) c5988mF.Y;
            le2 = (LE) c5988mF.X;
            vi2 = (VI1) c5988mF.W;
            ai2 = (AI) c5988mF.V;
            px3 = (PX1) c5988mF.U;
            c5850lj4 = (C5850lj0) c5988mF.T;
            abstractC7731sk4 = c5988mF.S;
            c9203yF = c5988mF.R;
            Gg3.i(obj);
            px1 = px3;
            c5850lj3 = c5850lj4;
            abstractC7731sk3 = abstractC7731sk4;
            ai = ai2;
            if (c2579Yu1 != null) {
                List list4 = MI.a;
                OJ1 oj4 = c5850lj3.b;
                int i10 = c2579Yu1.a;
                aiC2 = MI.c(oj4, i10);
                vi1B2 = c5850lj3.b(i10);
            } else {
                aiC2 = null;
                vi1B2 = null;
            }
            c5850lj1 = c5850lj3;
            z2 = false;
            o = z2;
            HE he3 = i;
            ArrayList arrayList4 = c5850lj1.c;
            arrayList = new ArrayList(AbstractC7088qM.r(arrayList4, 10));
            it = arrayList4.iterator();
            while (it.hasNext()) {
                arrayList.add(((VI1) it.next()).c);
            }
            meG = null;
            i = HE.a(he3, null, PX1.a(px1, arrayList, 0, i3, 61), 5);
            if (AbstractC1258Mc0.b(c5850lj1.f())) {
                c9203yF.getClass();
                meG = g(c5850lj1);
            }
            c5988mF.R = c9203yF;
            c5988mF.S = abstractC7731sk3;
            c5988mF.T = c5850lj1;
            c5988mF.U = ai;
            c5988mF.V = vi2;
            c5988mF.W = le2;
            c5988mF.X = vi1B2;
            c5988mF.Y = aiC2;
            c5988mF.Z = meG;
            c5988mF.e0 = 4;
            c9203yF.getClass();
            if (v(c5988mF) == xu) {
                return xu;
            }
            ai3 = aiC2;
            vi3 = vi1B2;
            le3 = le2;
            vi4 = vi2;
            ai4 = ai;
            c5850lj5 = c5850lj1;
            me = meG;
            abstractC7731sk5 = abstractC7731sk3;
            c9203yF3 = c9203yF;
        } else {
            if (i5 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ME me2 = c5988mF.Z;
            AI ai5 = (AI) c5988mF.Y;
            VI1 vi6 = (VI1) c5988mF.X;
            LE le5 = (LE) c5988mF.W;
            VI1 vi7 = (VI1) c5988mF.V;
            AI ai6 = (AI) c5988mF.U;
            C5850lj0 c5850lj6 = (C5850lj0) c5988mF.T;
            AbstractC7731sk2 abstractC7731sk6 = c5988mF.S;
            c9203yF3 = c5988mF.R;
            Gg3.i(obj);
            me = me2;
            ai3 = ai5;
            vi3 = vi6;
            le3 = le5;
            vi4 = vi7;
            ai4 = ai6;
            c5850lj5 = c5850lj6;
            abstractC7731sk5 = abstractC7731sk6;
        }
        c9203yF3.x();
        return z(c5850lj5, abstractC7731sk5, vi4, vi3, ai3, le3, me, ai4);
        C4781hj1 c4781hj1 = (C4781hj1) obj;
        List list5 = MI.a;
        EnumC4245fj1 enumC4245fj1 = c4781hj1.d;
        int i11 = px1.g;
        int iOrdinal = enumC4245fj1.ordinal();
        if (iOrdinal == 2 ? i11 < 4 : !(iOrdinal == 3 || iOrdinal == 4)) {
            vi1B = vi1;
            le = null;
        } else {
            int i12 = oj1B.i(c4781hj1.g);
            LE le6 = new LE(c5850lj0.c.size() - 1, c4781hj1.d, c4781hj1.e, i12 != 0 ? AbstractC5843lh3.g(MI.c(oj1B, i12)) : c4781hj1.f, c4781hj1.g);
            vi1B = vi1;
            le = le6;
            i3 = 0;
        }
        m = le;
        if (AbstractC1258Mc0.b(c5850lj0.f())) {
            jNanoTime = System.nanoTime();
            OJ1 oj1B3 = c5850lj0.b.b();
            AX ax3 = AbstractC5651l00.a;
            C6256nF c6256nF2 = new C6256nF(oj1B3, px1, null);
            c5988mF.R = c9203yF;
            c5988mF.S = abstractC7731sk3;
            c5988mF.T = qe2;
            c5988mF.U = c5850lj0;
            c5988mF.V = px1;
            c5988mF.W = aiC;
            c5988mF.X = vi1B;
            c5988mF.Y = le;
            c5988mF.a0 = i3;
            c5988mF.b0 = jNanoTime;
            c5988mF.e0 = 2;
            objH = AbstractC5030if3.h(ax3, c6256nF2, c5988mF);
            xu = xu;
            if (objH == xu) {
                return xu;
            }
            vi2 = vi1B;
            obj = objH;
            le2 = le;
            abstractC7731sk3 = abstractC7731sk3;
            px2 = px1;
            c9203yF2 = c9203yF;
            c5850lj2 = c5850lj0;
            j2 = jNanoTime;
            QE qe6 = qe2;
            ai = aiC;
            qe3 = qe6;
            c2579Yu1 = (C2579Yu1) obj;
            jNanoTime2 = (System.nanoTime() - j2) / ((long) 1000000);
            qe4 = QE.O;
            xw2 = w;
            if (qe3 == qe4) {
                jG = xw2.g(0, 1500);
                j3 = 1700;
            } else {
                jG = xw2.g(0, 500);
                j3 = 600;
            }
            j4 = jG + j3;
            if (jNanoTime2 < j4) {
                c5988mF.R = c9203yF2;
                c5988mF.S = abstractC7731sk3;
                c5988mF.T = c5850lj2;
                c5988mF.U = px2;
                c5988mF.V = ai;
                c5988mF.W = vi2;
                c5988mF.X = le2;
                c5988mF.Y = c2579Yu1;
                c5988mF.a0 = i3;
                c5988mF.e0 = 3;
                if (R03.b(j4 - jNanoTime2, c5988mF) == xu) {
                    return xu;
                }
                ai2 = ai;
                px3 = px2;
                c5850lj4 = c5850lj2;
                abstractC7731sk4 = abstractC7731sk3;
                c9203yF = c9203yF2;
                px1 = px3;
                c5850lj3 = c5850lj4;
                abstractC7731sk3 = abstractC7731sk4;
                ai = ai2;
            } else {
                c5850lj3 = c5850lj2;
                c9203yF = c9203yF2;
                px1 = px2;
            }
            if (c2579Yu1 != null) {
                List list6 = MI.a;
                OJ1 oj5 = c5850lj3.b;
                int i13 = c2579Yu1.a;
                aiC2 = MI.c(oj5, i13);
                vi1B2 = c5850lj3.b(i13);
            } else {
                aiC2 = null;
                vi1B2 = null;
            }
            c5850lj1 = c5850lj3;
            z2 = false;
        } else {
            vi2 = vi1B;
            ai = aiC;
            c5850lj1 = c5850lj0;
            z2 = false;
            aiC2 = null;
            le2 = le;
            vi1B2 = null;
        }
        o = z2;
        HE he4 = i;
        ArrayList arrayList5 = c5850lj1.c;
        arrayList = new ArrayList(AbstractC7088qM.r(arrayList5, 10));
        it = arrayList5.iterator();
        while (it.hasNext()) {
            arrayList.add(((VI1) it.next()).c);
        }
        meG = null;
        i = HE.a(he4, null, PX1.a(px1, arrayList, 0, i3, 61), 5);
        if (AbstractC1258Mc0.b(c5850lj1.f())) {
            c9203yF.getClass();
            meG = g(c5850lj1);
        }
        c5988mF.R = c9203yF;
        c5988mF.S = abstractC7731sk3;
        c5988mF.T = c5850lj1;
        c5988mF.U = ai;
        c5988mF.V = vi2;
        c5988mF.W = le2;
        c5988mF.X = vi1B2;
        c5988mF.Y = aiC2;
        c5988mF.Z = meG;
        c5988mF.e0 = 4;
        c9203yF.getClass();
        if (v(c5988mF) == xu) {
            return xu;
        }
        ai3 = aiC2;
        vi3 = vi1B2;
        le3 = le2;
        vi4 = vi2;
        ai4 = ai;
        c5850lj5 = c5850lj1;
        me = meG;
        abstractC7731sk5 = abstractC7731sk3;
        c9203yF3 = c9203yF;
        c9203yF3.x();
        return z(c5850lj5, abstractC7731sk5, vi4, vi3, ai3, le3, me, ai4);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a A[Catch: all -> 0x0008, TryCatch #0 {all -> 0x0008, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000b, B:10:0x0012, B:16:0x001e, B:18:0x002a, B:42:0x00c0, B:19:0x0041, B:22:0x004c, B:24:0x005c, B:30:0x0072, B:32:0x0086, B:34:0x008c, B:36:0x0092, B:38:0x0096, B:41:0x00a0, B:40:0x009d, B:26:0x0060, B:28:0x006c, B:12:0x0016, B:14:0x001a), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[Catch: all -> 0x0008, TryCatch #0 {all -> 0x0008, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000b, B:10:0x0012, B:16:0x001e, B:18:0x002a, B:42:0x00c0, B:19:0x0041, B:22:0x004c, B:24:0x005c, B:30:0x0072, B:32:0x0086, B:34:0x008c, B:36:0x0092, B:38:0x0096, B:41:0x00a0, B:40:0x009d, B:26:0x0060, B:28:0x006c, B:12:0x0016, B:14:0x001a), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[Catch: all -> 0x0008, TryCatch #0 {all -> 0x0008, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000b, B:10:0x0012, B:16:0x001e, B:18:0x002a, B:42:0x00c0, B:19:0x0041, B:22:0x004c, B:24:0x005c, B:30:0x0072, B:32:0x0086, B:34:0x008c, B:36:0x0092, B:38:0x0096, B:41:0x00a0, B:40:0x009d, B:26:0x0060, B:28:0x006c, B:12:0x0016, B:14:0x001a), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[Catch: all -> 0x0008, TryCatch #0 {all -> 0x0008, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000b, B:10:0x0012, B:16:0x001e, B:18:0x002a, B:42:0x00c0, B:19:0x0041, B:22:0x004c, B:24:0x005c, B:30:0x0072, B:32:0x0086, B:34:0x008c, B:36:0x0092, B:38:0x0096, B:41:0x00a0, B:40:0x009d, B:26:0x0060, B:28:0x006c, B:12:0x0016, B:14:0x001a), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x006c A[Catch: all -> 0x0008, TryCatch #0 {all -> 0x0008, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000b, B:10:0x0012, B:16:0x001e, B:18:0x002a, B:42:0x00c0, B:19:0x0041, B:22:0x004c, B:24:0x005c, B:30:0x0072, B:32:0x0086, B:34:0x008c, B:36:0x0092, B:38:0x0096, B:41:0x00a0, B:40:0x009d, B:26:0x0060, B:28:0x006c, B:12:0x0016, B:14:0x001a), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d A[Catch: all -> 0x0008, TryCatch #0 {all -> 0x0008, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000b, B:10:0x0012, B:16:0x001e, B:18:0x002a, B:42:0x00c0, B:19:0x0041, B:22:0x004c, B:24:0x005c, B:30:0x0072, B:32:0x0086, B:34:0x008c, B:36:0x0092, B:38:0x0096, B:41:0x00a0, B:40:0x009d, B:26:0x0060, B:28:0x006c, B:12:0x0016, B:14:0x001a), top: B:47:0x0001 }] */
    public final void x() {
        int i2;
        int i3;
        long j2;
        C1159Ld0 c1159Ld0;
        int i4;
        List listA;
        PE pe;
        synchronized (this) {
            try {
                C5850lj0 c5850lj0 = j;
                if (c5850lj0 == null) {
                    c5850lj0 = k;
                }
                HE he = i;
                PX1 px1 = he.b;
                if (px1 != null) {
                    i3 = px1.c;
                } else {
                    ME me = n;
                    if (me != null) {
                        i3 = me.c;
                    } else {
                        i2 = 0;
                    }
                    j2 = t + 1;
                    t = j2;
                    C2544Yl2 c2544Yl2 = d;
                    if (c5850lj0 == null) {
                        pe = new PE(true, n, he.a, he.c, s, p, q, j2, 16382);
                    } else {
                        int iF = c5850lj0.f();
                        boolean z2 = j != null;
                        int[] iArr = c5850lj0.b.a;
                        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
                        int i5 = c5850lj0.b.b;
                        if (px1 != null) {
                            i4 = px1.d;
                        } else {
                            c1159Ld0 = (C1159Ld0) AbstractC6552oM.S(i.c);
                            if (c1159Ld0 != null) {
                                i4 = c1159Ld0.i;
                            } else {
                                i4 = 200;
                            }
                        }
                        int i6 = i4;
                        List listQ0 = AbstractC6552oM.q0(c5850lj0.c);
                        int iG = c5850lj0.g();
                        boolean zE = c5850lj0.b.e();
                        if (j != null || AbstractC1258Mc0.b(iF) || c5850lj0.b.b != i2 || o) {
                            listA = Q50.O;
                        } else {
                            listA = c5850lj0.a();
                        }
                        List list = listA;
                        boolean z3 = o;
                        int i7 = l;
                        LE le = m;
                        ME me2 = n;
                        HE he2 = i;
                        pe = new PE(true, z2, iArrCopyOf, i5, i2, i6, listQ0, iF, iG, zE, list, z3, i7, le, me2, he2.a, he2.c, s, p, q, t);
                    }
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, pe);
                }
                i2 = i3;
                j2 = t + 1;
                t = j2;
                C2544Yl2 c2544Yl3 = d;
                if (c5850lj0 == null) {
                    pe = new PE(true, n, he.a, he.c, s, p, q, j2, 16382);
                } else {
                    int iF2 = c5850lj0.f();
                    boolean z4 = j != null;
                    int[] iArr2 = c5850lj0.b.a;
                    int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
                    int i8 = c5850lj0.b.b;
                    if (px1 != null) {
                        i4 = px1.d;
                    } else {
                        c1159Ld0 = (C1159Ld0) AbstractC6552oM.S(i.c);
                        if (c1159Ld0 != null) {
                            i4 = c1159Ld0.i;
                        } else {
                            i4 = 200;
                        }
                    }
                    int i9 = i4;
                    List listQ1 = AbstractC6552oM.q0(c5850lj0.c);
                    int iG2 = c5850lj0.g();
                    boolean zE2 = c5850lj0.b.e();
                    if (j != null) {
                        listA = Q50.O;
                    } else {
                        listA = Q50.O;
                    }
                    List list2 = listA;
                    boolean z5 = o;
                    int i10 = l;
                    LE le2 = m;
                    ME me3 = n;
                    HE he3 = i;
                    pe = new PE(true, z4, iArrCopyOf2, i8, i2, i9, listQ1, iF2, iG2, zE2, list2, z5, i10, le2, me3, he3.a, he3.c, s, p, q, t);
                }
                c2544Yl3.getClass();
                c2544Yl3.j(null, pe);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object y(NE ne, LI li, int i2, InterfaceC4174fU interfaceC4174fU) {
        C6792pF c6792pF;
        C9203yF c9203yF;
        C9471zF c9471zFA;
        if (interfaceC4174fU instanceof C6792pF) {
            c6792pF = (C6792pF) interfaceC4174fU;
            int i3 = c6792pF.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6792pF.U = i3 - Integer.MIN_VALUE;
            } else {
                c6792pF = new C6792pF(this, interfaceC4174fU);
            }
        } else {
            c6792pF = new C6792pF(this, interfaceC4174fU);
        }
        Object obj = c6792pF.S;
        XU xu = XU.O;
        int i4 = c6792pF.U;
        if (i4 == 0) {
            Gg3.i(obj);
            if (AbstractC2894ag3.b(li, KI.a)) {
                p = p(this, ne.a, li, i2, 8);
                String str = ne.a.a;
                HE he = i;
                if (AbstractC8011tn2.u(str, "puzzle.", false)) {
                    C9471zF c9471zF = i.a;
                    c9471zFA = C9471zF.a(c9471zF, 0, 0, false, 0, false, null, B52.h(c9471zF.g, AbstractC5868ln2.X("puzzle.", str)), null, 191);
                } else {
                    C9471zF c9471zF2 = i.a;
                    c9471zFA = C9471zF.a(c9471zF2, 0, 0, false, 0, false, B52.h(c9471zF2.f, str), null, null, 223);
                }
                i = HE.a(he, c9471zFA, null, 6);
                c6792pF.R = this;
                c6792pF.U = 1;
                if (v(c6792pF) == xu) {
                    return xu;
                }
            } else {
                p = new NE(ne.a, ne.b, ne.c, ne.d, li, i2, i2 != 0);
            }
            c9203yF = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9203yF = c6792pF.R;
            Gg3.i(obj);
        }
        c9203yF.x();
        return UG2.a;
    }
}

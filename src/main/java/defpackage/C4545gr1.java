package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: renamed from: gr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4545gr1 {
    public static volatile boolean b;
    public static final C4545gr1 a = new C4545gr1();
    public static volatile List c = Q50.O;

    public static InterfaceC0096Ax1 a(C4545gr1 c4545gr1, Context context) {
        C9390yx1 c9390yx1;
        C7833t8 c7833t8 = C7833t8.a;
        c4545gr1.getClass();
        InterfaceC4013es1 interfaceC4013es1D = AbstractC3553d83.d(context);
        if (interfaceC4013es1D instanceof C3478cs1) {
            C3478cs1 c3478cs1 = (C3478cs1) interfaceC4013es1D;
            return new C9390yx1(new C1731Qq1(c3478cs1.a, c3478cs1.b));
        }
        interfaceC4013es1D.equals(C3745ds1.a);
        C0908Is1 c0908Is1E = e(context);
        if (c0908Is1E != null) {
            C2363Ws1 c2363Ws1 = C2363Ws1.a;
            File file = c0908Is1E.b;
            if (C2363Ws1.n(file) instanceof C0388Ds1) {
                return new C9658zx1(new Q60(c0908Is1E.a, file));
            }
            c9390yx1 = new C9390yx1(new C1835Rq1("the pack is no longer whole"));
        } else {
            C2363Ws1 c2363Ws2 = C2363Ws1.a;
            String str = C2363Ws1.g().a;
            C8142uH2 c8142uH2 = C7833t8.d;
            EnumC0616Fx1 enumC0616Fx1A = c8142uH2.a(str);
            R60 r60 = null;
            if (enumC0616Fx1A == EnumC0616Fx1.P || enumC0616Fx1A == EnumC0616Fx1.Q) {
                C7345rJ1 c7345rJ1 = C7345rJ1.a;
                AbstractC5030if3.f(C7345rJ1.b, null, 0, new C6274nJ1("key ".concat(enumC0616Fx1A.name().toLowerCase(Locale.ROOT)), null), 3);
                return new C9390yx1(new C1419Nq1(enumC0616Fx1A));
            }
            Context applicationContext = context.getApplicationContext();
            A12 a12 = C2363Ws1.b;
            File fileP = C2363Ws1.p(applicationContext, a12);
            InterfaceC9102xs1 interfaceC9102xs1J = C2363Ws1.j(fileP, a12);
            A12 a13 = (A12) AbstractC6552oM.L(C2363Ws1.b(interfaceC9102xs1J, c8142uH2.a(a12.a), C2363Ws1.e(applicationContext, c7833t8)), C2363Ws1.c);
            if (a13 != null) {
                r60 = new R60(a13, C2363Ws1.p(applicationContext, a13), c7833t8, new C1562Pa0(29, applicationContext, a13));
            } else if (interfaceC9102xs1J instanceof C8834ws1) {
                r60 = new R60(a12, fileP, c7833t8, new C6742p4(applicationContext, 15));
            }
            if (r60 != null) {
                return new C9658zx1(r60);
            }
            A12 a14 = ZO2.a;
            InterfaceC9102xs1 interfaceC9102xs1J2 = C2363Ws1.j(C2363Ws1.p(context, a14), a14);
            if (interfaceC9102xs1J2.equals(C8298us1.a)) {
                c9390yx1 = new C9390yx1(C1939Sq1.a);
            } else {
                if (interfaceC9102xs1J2 instanceof C8566vs1) {
                    return new C9390yx1(new C1835Rq1(((C8566vs1) interfaceC9102xs1J2).c));
                }
                if (!(interfaceC9102xs1J2 instanceof C8834ws1)) {
                    throw new C6288nN();
                }
                c9390yx1 = new C9390yx1(new C1835Rq1("changed while being read"));
            }
        }
        return c9390yx1;
    }

    public static void b(Context context, String str) {
        context.getApplicationContext().getSharedPreferences("ondevice_voice", 0).edit().putString("pack", str).apply();
    }

    public static String c(Context context) {
        String strF = AbstractC0094Ax.f(context, "ondevice_voice", 0, "pack", "");
        return strF == null ? "" : strF;
    }

    public static C7238qv0 d(Context context, String str, boolean z, boolean z2, boolean z3, EnumC7505rv0 enumC7505rv0, int i) {
        InterfaceC8830wr1 interfaceC8830wr1T;
        InterfaceC8830wr1 interfaceC8830wr1;
        Object nu1;
        C7833t8 c7833t8 = C7833t8.a;
        boolean z4 = (i & 32) != 0 ? false : z3;
        C0908Is1 c0908Is1E = e(context);
        C2363Ws1 c2363Ws1 = C2363Ws1.a;
        A12 a12G = C2363Ws1.g();
        if (b) {
            if (c0908Is1E != null) {
                C7325rE1 c7325rE1 = c0908Is1E.a;
                interfaceC8830wr1T = C8770wd3.T(context, c7325rE1.a, C8770wd3.z(new Q60(c7325rE1, c0908Is1E.b)));
            } else {
                interfaceC8830wr1T = C8770wd3.T(context, a12G.a, a12G.h);
            }
            interfaceC8830wr1 = interfaceC8830wr1T;
        } else {
            interfaceC8830wr1 = null;
        }
        InterfaceC4013es1 interfaceC4013es1H = b ? AbstractC3553d83.h(context) : null;
        InterfaceC1635Ps1 interfaceC1635Ps1 = (InterfaceC1635Ps1) C2363Ws1.f.O.getValue();
        A12 a12 = ZO2.a;
        long j = a12.f;
        String str2 = a12G.a;
        C8142uH2 c8142uH2 = C7833t8.d;
        EnumC0616Fx1 enumC0616Fx1A = c8142uH2.a(str2);
        boolean z5 = c0908Is1E != null;
        boolean z6 = C2363Ws1.d >= 0;
        boolean z7 = c8142uH2.a(a12.a) == EnumC0616Fx1.O;
        try {
            nu1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0).getBoolean("voice_low_ram", false));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return new C7238qv0(str, z, interfaceC4013es1H, interfaceC1635Ps1, j, interfaceC8830wr1, enumC0616Fx1A, z2, z5, z6, z7, z4, enumC7505rv0, ((Boolean) nu1).booleanValue());
    }

    public static C0908Is1 e(Context context) {
        String strC = c(context);
        Object obj = null;
        if (strC.length() == 0) {
            return null;
        }
        for (Object obj2 : c) {
            if (AbstractC2894ag3.b(((C0908Is1) obj2).a.a, strC)) {
                obj = obj2;
                break;
            }
        }
        return (C0908Is1) obj;
    }

    public static EnumC7505rv0 f(long j, Context context, String str) {
        boolean zB = AbstractC2894ag3.b(AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), '/'), "maya-plan://agentic");
        LE1 le1F = AbstractC8646w93.f(context);
        EnumC7505rv0 enumC7505rv0 = EnumC7505rv0.O;
        if (le1F == null) {
            return enumC7505rv0;
        }
        int iC = AbstractC0094Ax.C(le1F.a);
        EnumC7505rv0 enumC7505rv1 = EnumC7505rv0.R;
        if (iC == 0) {
            long j2 = le1F.b;
            if (1 > j2 || j2 > j) {
                return zB ? EnumC7505rv0.P : EnumC7505rv0.Q;
            }
        } else if (iC != 1) {
            if (iC == 2) {
                return enumC7505rv0;
            }
            throw new C6288nN();
        }
        return enumC7505rv1;
    }

    public static void h(Context context) {
        Object nu1;
        Context applicationContext = context.getApplicationContext();
        try {
            AbstractC3553d83.d(applicationContext);
        } catch (Throwable unused) {
        }
        try {
            C2363Ws1.a.o(applicationContext);
        } catch (Throwable unused2) {
        }
        try {
            i(applicationContext);
        } catch (Throwable unused3) {
        }
        try {
            C2363Ws1 c2363Ws1 = C2363Ws1.a;
            nu1 = C2363Ws1.l(C2363Ws1.m(applicationContext));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Q50.O;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        c = (List) nu1;
        b = true;
        try {
            C0696Gr1.d(60000L, applicationContext, "refresh");
        } catch (Throwable unused4) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0165 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x017b  */
    public static void i(Context context) {
        String str;
        String str2;
        Object nu1;
        Object obj;
        Object nu2;
        SharedPreferences sharedPreferences = context.getSharedPreferences("ondevice_voice", 0);
        C2363Ws1 c2363Ws1 = C2363Ws1.a;
        C7833t8 c7833t8 = C7833t8.a;
        A12 a12 = C2363Ws1.b;
        boolean z = (C2363Ws1.j(C2363Ws1.p(context, a12), a12) instanceof C8834ws1) && C7833t8.d.a(a12.a) == EnumC0616Fx1.O;
        String string = sharedPreferences.getString("pushed_retired_for", null);
        String str3 = ZO2.a.a;
        if (!z || AbstractC2894ag3.b(string, str3)) {
            return;
        }
        String strC = c(context);
        sharedPreferences.edit().putString("pack", "").commit();
        Context applicationContext = context.getApplicationContext();
        try {
            C7345rJ1 c7345rJ1 = C7345rJ1.a;
            AbstractC5030if3.f(C7345rJ1.b, null, 0, new C6274nJ1("pushed packs retired", null), 3);
        } catch (Throwable unused) {
        }
        File fileM = C2363Ws1.m(applicationContext);
        ArrayList arrayListI = C2363Ws1.i(applicationContext);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListI, 10));
        Iterator it = arrayListI.iterator();
        while (it.hasNext()) {
            arrayList.add((File) ((C5911ly1) it.next()).P);
        }
        TreeSet treeSet = new TreeSet();
        AbstractC0450Ei.O(new String[0], treeSet);
        List listL = C2363Ws1.l(fileM);
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listL, 10));
        Iterator it2 = listL.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C0908Is1) it2.next()).a.a);
        }
        Set setT0 = AbstractC6552oM.t0(arrayList2);
        File[] fileArrListFiles = fileM.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                try {
                    nu2 = Boolean.valueOf(AbstractC3946ed0.h(file));
                } catch (Throwable th) {
                    nu2 = new NU1(th);
                }
                Object obj2 = Boolean.FALSE;
                if (nu2 instanceof NU1) {
                    nu2 = obj2;
                }
                if (((Boolean) nu2).booleanValue() && !file.exists() && setT0.contains(file.getName())) {
                    treeSet.add(file.getName());
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            File[] fileArrListFiles2 = ((File) it3.next()).listFiles();
            if (fileArrListFiles2 != null) {
                ArrayList<File> arrayList3 = new ArrayList();
                for (File file2 : fileArrListFiles2) {
                    if (file2.isDirectory()) {
                        arrayList3.add(file2);
                    }
                }
                for (File file3 : arrayList3) {
                    InterfaceC0492Es1 interfaceC0492Es1N = C2363Ws1.n(file3);
                    if (interfaceC0492Es1N instanceof C0388Ds1) {
                        str2 = ((C0388Ds1) interfaceC0492Es1N).a.a;
                    } else {
                        if (interfaceC0492Es1N instanceof C9638zs1) {
                            str2 = ((C9638zs1) interfaceC0492Es1N).a.a;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            try {
                                nu1 = Boolean.valueOf(AbstractC3946ed0.h(file3));
                            } catch (Throwable th2) {
                                nu1 = new NU1(th2);
                            }
                            obj = Boolean.FALSE;
                            if (nu1 instanceof NU1) {
                                nu1 = obj;
                            }
                            if (!((Boolean) nu1).booleanValue() && !file3.exists()) {
                                treeSet.add(str);
                            }
                        }
                    }
                    str = str2;
                    if (str == null) {
                        nu1 = Boolean.valueOf(AbstractC3946ed0.h(file3));
                        obj = Boolean.FALSE;
                        if (nu1 instanceof NU1) {
                            nu1 = obj;
                        }
                        if (!((Boolean) nu1).booleanValue()) {
                        }
                    }
                }
            }
        }
        List<String> listQ0 = AbstractC6552oM.q0(treeSet);
        for (String str4 : listQ0) {
            try {
                applicationContext.getApplicationContext().getSharedPreferences("ondevice_voice", 0).edit().remove("speed.".concat(str4)).remove("late.".concat(str4)).apply();
            } catch (Throwable unused2) {
            }
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        A12 a13 = ZO2.a;
        editorEdit.putString("pushed_retired_for", a13.a).apply();
        try {
            File file4 = AbstractC3806e6.a;
            String str5 = a13.a;
            int size = listQ0.size();
            String strQ = AbstractC6552oM.Q(listQ0, ",", null, null, null, 62);
            if (strQ.length() == 0) {
                strQ = "-";
            }
            if (strC.length() == 0) {
                strC = "hosted";
            }
            AbstractC3806e6.c("TTS-LOCAL pushed packs retired for " + str5 + ": removed=" + size + " ids=" + ((Object) strQ) + " chosen_was=" + ((Object) strC));
        } catch (Throwable unused3) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object g(Context context, String str, Object obj, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        C4277fr1 c4277fr1;
        List list;
        C5498kQ1 c5498kQ1;
        long j;
        C5498kQ1 c5498kQ2;
        if (interfaceC4174fU instanceof C4277fr1) {
            c4277fr1 = (C4277fr1) interfaceC4174fU;
            int i = c4277fr1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4277fr1.W = i - Integer.MIN_VALUE;
            } else {
                c4277fr1 = new C4277fr1(this, interfaceC4174fU);
            }
        } else {
            c4277fr1 = new C4277fr1(this, interfaceC4174fU);
        }
        C4277fr1 c4277fr2 = c4277fr1;
        Object obj2 = c4277fr2.U;
        XU xu = XU.O;
        int i2 = c4277fr2.W;
        C3741dr1 c3741dr1 = C3741dr1.a;
        if (i2 == 0) {
            Gg3.i(obj2);
            Context applicationContext = context.getApplicationContext();
            if (!b) {
                h(applicationContext);
            }
            InterfaceC0096Ax1 interfaceC0096Ax1A = a(this, applicationContext);
            if (!(interfaceC0096Ax1A instanceof C9658zx1)) {
                if (interfaceC0096Ax1A instanceof C9390yx1) {
                    return new C3207br1(((C9390yx1) interfaceC0096Ax1A).a);
                }
                throw new C6288nN();
            }
            S60 s60 = ((C9658zx1) interfaceC0096Ax1A).a;
            Map map = C5619ks1.a;
            InterfaceC5084is1 interfaceC5084is1E = C5619ks1.e(str, "neutral", s60.c());
            C4281fs1 c4281fs1 = interfaceC5084is1E instanceof C4281fs1 ? (C4281fs1) interfaceC5084is1E : null;
            if (c4281fs1 == null || (list = c4281fs1.a) == null) {
                return c3741dr1;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C5498kQ1 c5498kQ3 = new C5498kQ1();
            c5498kQ3.O = -1L;
            C5498kQ1 c5498kQ4 = new C5498kQ1();
            C7103qP2 c7103qP2 = new C7103qP2(AbstractC6612oa3.f(s60.a()), 2);
            if (!(s60.a() instanceof C1239Lx1)) {
                try {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("TTS-LOCAL test line " + AbstractC6612oa3.c(s60.a()) + " pack=" + s60.b());
                } catch (Throwable unused) {
                }
            }
            C7345rJ1 c7345rJ1 = C7345rJ1.a;
            M91 m91 = new M91((ArrayList) list, c7103qP2, interfaceC0139Bi0, c5498kQ3, jCurrentTimeMillis, c5498kQ4);
            c4277fr2.S = c5498kQ3;
            c4277fr2.T = c5498kQ4;
            c4277fr2.R = jCurrentTimeMillis;
            c4277fr2.W = 1;
            Object objJ = c7345rJ1.j(s60, obj, 30000L, 20000L, m91, c4277fr2);
            if (objJ == xu) {
                return xu;
            }
            c5498kQ1 = c5498kQ3;
            j = jCurrentTimeMillis;
            c5498kQ2 = c5498kQ4;
            obj2 = objJ;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c4277fr2.R;
            c5498kQ2 = c4277fr2.T;
            c5498kQ1 = c4277fr2.S;
            Gg3.i(obj2);
        }
        M60 m60 = (M60) obj2;
        if (AbstractC2894ag3.b(m60, J60.a)) {
            return C2939ar1.a;
        }
        if (m60 instanceof L60) {
            return new C3207br1(((L60) m60).a);
        }
        if (!(m60 instanceof K60)) {
            throw new C6288nN();
        }
        InterfaceC0041Aj2 interfaceC0041Aj2 = (InterfaceC0041Aj2) ((K60) m60).a;
        if ((interfaceC0041Aj2 instanceof C9067xj2) && c5498kQ2.O == 0) {
            return new C3207br1(new C1315Mq1(((C9067xj2) interfaceC0041Aj2).a));
        }
        long j2 = c5498kQ2.O;
        return j2 == 0 ? c3741dr1 : new C3474cr1(c5498kQ1.O, (j2 * 1000) / 48000, System.currentTimeMillis() - j);
    }
}

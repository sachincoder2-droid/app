package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.IOException;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class Rg3 implements InterfaceC2949au, EN, OU, InterfaceC2702Zz0, InterfaceC9364yr, InterfaceC4442gU, FE2, InterfaceC6916pi, InterfaceC6312nT, InterfaceC2585Yw {
    public static Rg3 P = null;
    public static volatile String c0 = "";
    public final /* synthetic */ int O;
    public static final Rg3 Q = new Rg3(1);
    public static final Rg3 R = new Rg3(2);
    public static final Rg3 S = new Rg3(3);
    public static final Rg3 T = new Rg3(4);
    public static final HY U = new HY(1.0f, 1.0f);
    public static final Rg3 V = new Rg3(5);
    public static final Rg3 W = new Rg3(6);
    public static final /* synthetic */ Rg3 X = new Rg3(7);
    public static final Rg3 Y = new Rg3(8);
    public static final Rg3 Z = new Rg3(9);
    public static final Rg3 a0 = new Rg3(11);
    public static final Rg3 b0 = new Rg3(12);
    public static final Rg3 d0 = new Rg3(14);
    public static final C8966xM2 e0 = new C8966xM2();
    public static final /* synthetic */ Rg3 f0 = new Rg3(16);
    public static final /* synthetic */ Rg3 g0 = new Rg3(17);

    public /* synthetic */ Rg3(int i) {
        this.O = i;
    }

    public static void A(String str, EnumC0277Cq2 enumC0277Cq2) {
        if (str.equals(c0)) {
            return;
        }
        c0 = str;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("SETTINGS hotspot read via=".concat(str));
    }

    /* JADX WARN: Code duplicated, block: B:78:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[LOOP:3: B:32:0x0098->B:83:?, LOOP_END, SYNTHETIC] */
    public static List B(String str) {
        Object next;
        int i = 0;
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        Q50 q50 = Q50.O;
        if (length == 0) {
            return q50;
        }
        Iterator it = D70.o0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((D70) next).O, lowerCase));
        D70 d70 = (D70) next;
        if (d70 != null) {
            return Collections.singletonList(d70);
        }
        List listD0 = AbstractC5868ln2.d0(lowerCase, new char[]{' ', ',', '-', '_', '/'}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 2) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return q50;
        }
        C5954m70 c5954m70 = D70.o0;
        ArrayList arrayList2 = new ArrayList();
        c5954m70.getClass();
        C2974b0 c2974b0 = new C2974b0(c5954m70, i);
        while (c2974b0.hasNext()) {
            Object next2 = c2974b0.next();
            D70 d71 = (D70) next2;
            if (!arrayList.isEmpty()) {
                for (String str2 : arrayList) {
                    List list = d71.S;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        if (AbstractC5868ln2.x(d71.P.toLowerCase(Locale.ROOT), str2, false)) {
                        }
                    } else {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                String str3 = (String) it2.next();
                                if (AbstractC2894ag3.b(str3, str2) || AbstractC8011tn2.u(str3, str2, false) || AbstractC8011tn2.u(str2, str3, false)) {
                                }
                            } else {
                                if (AbstractC5868ln2.x(d71.P.toLowerCase(Locale.ROOT), str2, false)) {
                                }
                            }
                        }
                    }
                    arrayList2.add(next2);
                }
            }
        }
        if (arrayList2.isEmpty() && !arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                if (B52.i("sab", "sabhi", "all", "everything", "sabkuch").contains((String) it3.next())) {
                    return AbstractC6552oM.q0(D70.o0);
                }
            }
        }
        return arrayList2;
    }

    public static final C4926iH c(Rg3 rg3, String str) {
        C4926iH c4926iH = new C4926iH(str);
        C4926iH.d.put(str, c4926iH);
        return c4926iH;
    }

    public static final long m(long j) {
        return (System.nanoTime() - j) / ((long) 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0158  */
    /* JADX WARN: Code duplicated, block: B:109:0x015d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0169  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:153:0x01de  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f1 A[LOOP:0: B:154:0x01eb->B:156:0x01f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x0218  */
    /* JADX WARN: Code duplicated, block: B:166:0x0231  */
    /* JADX WARN: Code duplicated, block: B:169:0x023b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0258  */
    /* JADX WARN: Code duplicated, block: B:180:0x0266  */
    /* JADX WARN: Code duplicated, block: B:183:0x026d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0277  */
    /* JADX WARN: Code duplicated, block: B:188:0x0283  */
    /* JADX WARN: Code duplicated, block: B:191:0x028a  */
    /* JADX WARN: Code duplicated, block: B:194:0x0294  */
    /* JADX WARN: Code duplicated, block: B:197:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:231:0x0318  */
    /* JADX WARN: Code duplicated, block: B:233:0x0324 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:341:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0225 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:? A[LOOP:3: B:175:0x0252->B:362:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x010c A[Catch: all -> 0x0105, TRY_LEAVE, TryCatch #2 {all -> 0x0105, blocks: (B:74:0x00f4, B:76:0x0100, B:80:0x0108, B:82:0x010c), top: B:337:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x010f  */
    /* JADX WARN: Code duplicated, block: B:88:0x011c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0121  */
    /* JADX WARN: Code duplicated, block: B:94:0x012a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0132  */
    /* JADX WARN: Code duplicated, block: B:98:0x013a  */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0324, code lost:
    
        if (r10 != 0) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.EnumC0277Cq2 n(android.content.Context r10, defpackage.R82 r11) {
        /*
            Method dump skipped, instruction units count: 1118
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Rg3.n(android.content.Context, R82):Cq2");
    }

    public static final List o(JSONArray jSONArray) {
        LK lk = MK.c;
        if (jSONArray == null) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(jSONArray.optString(i));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static void p(Context context, C8001tl0 c8001tl0) {
        Rg3 rg3 = W;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        synchronized (rg3) {
            context.getApplicationContext().getSharedPreferences("maya_agentic_gift", 0).edit().putString("days", rg3.s(context).a(c8001tl0, jCurrentTimeMillis, zoneIdSystemDefault).b()).apply();
        }
    }

    public static final boolean q(Context context, String str) {
        Object nu1;
        try {
            nu1 = Boolean.valueOf(context.checkSelfPermission(str) == 0);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static C2579Yu1 r(OJ1 oj1, O60 o60, C0340Dg1 c0340Dg1, XW2 xw2) {
        EZ0 ez0 = EZ0.s0;
        ArrayList arrayListG = oj1.g();
        Integer numValueOf = null;
        if (arrayListG.isEmpty()) {
            return null;
        }
        int i = 0;
        if (arrayListG.size() == 1) {
            return new C2579Yu1(((Number) arrayListG.get(0)).intValue(), 1);
        }
        C0236Cg1 c0236Cg1 = new C0236Cg1(o60.b, o60.i, o60.j);
        if (o60.g) {
            OJ1 oj1B = oj1.b();
            Iterator it = arrayListG.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                oj1B.h(iIntValue);
                boolean z = oj1B.e() && oj1B.g().isEmpty();
                oj1B.m();
                if (z) {
                    numValueOf = Integer.valueOf(iIntValue);
                    break;
                }
            }
            if (numValueOf != null) {
                return new C2579Yu1(numValueOf.intValue(), 2);
            }
        }
        if (o60.h) {
            int iIntValue2 = c0340Dg1.h(oj1, c0236Cg1, ez0).a;
            if (iIntValue2 == 0) {
                iIntValue2 = ((Number) arrayListG.get(0)).intValue();
            }
            return new C2579Yu1(iIntValue2, 5);
        }
        if (xw2.c() < o60.c) {
            return new C2579Yu1(((Number) arrayListG.get(xw2.g(0, arrayListG.size()))).intValue(), 3);
        }
        int i2 = o60.e;
        List listG = c0340Dg1.g(oj1, c0236Cg1, i2 < 1 ? 1 : i2, ez0);
        if (listG.isEmpty()) {
            return new C2579Yu1(((Number) arrayListG.get(0)).intValue(), 4);
        }
        if (xw2.c() < o60.d) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                int i3 = ((C0132Bg1) obj).a;
                if (oj1.a[(i3 >> 6) & 63] == 0 && ((i3 >> 15) & 3) != 2) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                listG = arrayList;
            }
        }
        Iterator it2 = listG.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = ((C0132Bg1) it2.next()).b;
        while (it2.hasNext()) {
            int i5 = ((C0132Bg1) it2.next()).b;
            if (i4 < i5) {
                i4 = i5;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listG) {
            if (((C0132Bg1) obj2).b >= i4 - i2) {
                arrayList2.add(obj2);
            }
        }
        double dA = AbstractC9316yf3.a(o60.f, 1.0d);
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Double.valueOf(Math.exp(AbstractC9316yf3.a(((double) (((C0132Bg1) it3.next()).b - i4)) / dA, -50.0d))));
        }
        double dC = xw2.c();
        Iterator it4 = arrayList3.iterator();
        double dDoubleValue = 0.0d;
        while (it4.hasNext()) {
            dDoubleValue += ((Number) it4.next()).doubleValue();
        }
        double dDoubleValue2 = dC * dDoubleValue;
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            int i6 = i + 1;
            dDoubleValue2 -= ((Number) it5.next()).doubleValue();
            if (dDoubleValue2 <= 0.0d) {
                return new C2579Yu1(((C0132Bg1) arrayList2.get(i)).a, 4);
            }
            i = i6;
        }
        return new C2579Yu1(((C0132Bg1) AbstractC6552oM.R(arrayList2)).a, 4);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    public static C2825aR0 t(Rg3 rg3, String str) {
        boolean z;
        Object nu1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        rg3.getClass();
        C0442Eg c0442Eg = C0442Eg.a;
        boolean z2 = false;
        if (!C0442Eg.b.d()) {
            return new C2825aR0(z2);
        }
        boolean z3 = true;
        if (!C0442Eg.b.j()) {
            return new C2825aR0(z3);
        }
        ZQ0 zq0 = ZQ0.a;
        boolean z4 = ZQ0.b.c;
        boolean zG = C0442Eg.b.g();
        boolean zA = ZQ0.a(jCurrentTimeMillis);
        boolean z5 = PY1.b;
        boolean z6 = PY1.a(C4133fJ2.b.get()) && PY1.b;
        if (AbstractC4163fR0.b(str) != EnumC3093bR0.P || z4 || zG || zA || z6) {
            z = false;
        } else {
            try {
                nu1 = Boolean.valueOf(C9238yN2.F() && C9238yN2.y());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (((Boolean) nu1).booleanValue()) {
                C9238yN2 c9238yN2 = C9238yN2.a;
                if (C9238yN2.X()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        return new C2825aR0(true, true, z4, zG, z, zA, z6);
    }

    public static Object w(String str, long j, long j2, AbstractC4710hU abstractC4710hU, int i) {
        Rg3 rg3 = d0;
        boolean z = Ki3.f0;
        if ((i & 8) != 0) {
            j2 = 1500;
        }
        return rg3.v(str, j, z, j2, MF2.W, abstractC4710hU);
    }

    public static Object y(long j, AbstractC4710hU abstractC4710hU, String str) {
        return d0.x(str, j, Ki3.f0, 1500L, 700L, C8823wp2.k0, OF2.W, abstractC4710hU);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:38:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:52:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object C(InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        C5089iu c5089iu;
        Object nu1;
        Object obj;
        boolean zBooleanValue;
        Object objH;
        boolean z2;
        boolean zS;
        if (interfaceC4174fU instanceof C5089iu) {
            c5089iu = (C5089iu) interfaceC4174fU;
            int i = c5089iu.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5089iu.V = i - Integer.MIN_VALUE;
            } else {
                c5089iu = new C5089iu(this, interfaceC4174fU);
            }
        } else {
            c5089iu = new C5089iu(this, interfaceC4174fU);
        }
        Object objT = c5089iu.T;
        XU xu = XU.O;
        int i2 = c5089iu.V;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    context = c5089iu.R;
                    Gg3.i(objT);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = c5089iu.S;
                    Gg3.i(objT);
                }
                C5625ku c5625ku = (C5625ku) objT;
                boolean z3 = c5625ku != null;
                if (z2 || !z3) {
                    return null;
                }
                return c5625ku;
            }
            Gg3.i(objT);
            context = context.getApplicationContext();
            if (!context.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("use_for_personal_social", false)) {
                return null;
            }
            WM0 wm0V = WM0.w.v(context);
            if (z) {
                c5089iu.R = context;
                c5089iu.V = 1;
                objT = wm0V.t(c5089iu);
                if (objT == xu) {
                    return xu;
                }
            } else {
                zS = wm0V.s();
            }
            nu1 = Boolean.valueOf(zS);
            obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            zBooleanValue = ((Boolean) nu1).booleanValue();
            if (!zBooleanValue) {
                return null;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C5357ju c5357ju = new C5357ju(context, null);
            c5089iu.R = null;
            c5089iu.S = zBooleanValue;
            c5089iu.V = 2;
            objH = AbstractC5030if3.h(executorC8203uX, c5357ju, c5089iu);
            if (objH == xu) {
                return xu;
            }
            z2 = zBooleanValue;
            objT = objH;
            C5625ku c5625ku2 = (C5625ku) objT;
            if (c5625ku2 != null) {
            }
            if (z2) {
                return null;
            }
            return null;
            zS = ((Boolean) objT).booleanValue();
            nu1 = Boolean.valueOf(zS);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        zBooleanValue = ((Boolean) nu1).booleanValue();
        if (!zBooleanValue) {
            return null;
        }
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C5357ju c5357ju2 = new C5357ju(context, null);
        c5089iu.R = null;
        c5089iu.S = zBooleanValue;
        c5089iu.V = 2;
        objH = AbstractC5030if3.h(executorC8203uX2, c5357ju2, c5089iu);
        if (objH == xu) {
            return xu;
        }
        z2 = zBooleanValue;
        objT = objH;
        C5625ku c5625ku3 = (C5625ku) objT;
        if (c5625ku3 != null) {
        }
        if (z2) {
            return null;
        }
        return null;
    }

    public String D(String str) {
        Object nu1;
        if (AbstractC4163fR0.b(str) == EnumC3093bR0.O) {
            return null;
        }
        try {
            nu1 = AbstractC4163fR0.a(str, t(this, str));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        EnumC3628dR0 enumC3628dR0 = EnumC3628dR0.REFUSED;
        if (thA != null) {
            nu1 = enumC3628dR0;
        }
        EnumC3628dR0 enumC3628dR1 = (EnumC3628dR0) nu1;
        EnumC3628dR0 enumC3628dR2 = EnumC3628dR0.REFUSED_UI;
        if (enumC3628dR1 != enumC3628dR0 && enumC3628dR1 != enumC3628dR2 && enumC3628dR1 != EnumC3628dR0.OPEN) {
            ZQ0 zq0 = ZQ0.a;
            ZQ0.c = true;
        }
        if (enumC3628dR1 != enumC3628dR0 && enumC3628dR1 != enumC3628dR2) {
            return null;
        }
        File file = AbstractC3806e6.a;
        AbstractC7896tN0.l("APPLOCK worker tool=", str, " verdict=", enumC3628dR1.O);
        return AbstractC4778hi3.a(str, enumC3628dR1);
    }

    @Override // defpackage.InterfaceC2949au
    public GY a() {
        return U;
    }

    @Override // defpackage.FE2
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.InterfaceC2949au
    public long d() {
        return 9205357640488583168L;
    }

    @Override // defpackage.InterfaceC6312nT
    public long e(long j, long j2) {
        float fD = C2088Ub2.d(j2) / C2088Ub2.d(j);
        return AbstractC4773hh3.a(fD, fD);
    }

    @Override // defpackage.InterfaceC2585Yw
    public void f(IOException iOException) {
        iOException.getMessage();
    }

    @Override // defpackage.InterfaceC2702Zz0
    public void g(JI0 ji0) {
        ji0.b();
    }

    @Override // defpackage.InterfaceC2949au
    public EnumC8144uI0 getLayoutDirection() {
        return EnumC8144uI0.O;
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return AbstractC5421k73.b((Executor) c8890x5.h(new C3345cN1(InterfaceC7628sN0.class, Executor.class)));
    }

    @Override // defpackage.InterfaceC2585Yw
    public void i(GU1 gu1) {
        AbstractC8254uh3.a(gu1, null);
    }

    @Override // defpackage.InterfaceC6916pi
    public void j(GY gy, int i, int[] iArr, EnumC8144uI0 enumC8144uI0, int[] iArr2) {
        if (enumC8144uI0 == EnumC8144uI0.O) {
            AbstractC8255ui.c(i, iArr, iArr2, false);
        } else {
            AbstractC8255ui.b(iArr, iArr2, true);
        }
    }

    @Override // defpackage.InterfaceC4442gU
    public Object k(C8795wi3 c8795wi3) throws IOException {
        if (c8795wi3.i()) {
            return (Bundle) c8795wi3.g();
        }
        if (Log.isLoggable("Rpc", 3)) {
            "Error making request: ".concat(String.valueOf(c8795wi3.f()));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", c8795wi3.f());
    }

    @Override // defpackage.InterfaceC9364yr
    public long l(N22 n22, int i) {
        String str = n22.f.a.a.O;
        return Pa3.b(AbstractC4346g63.b(i, str), AbstractC4346g63.a(i, str));
    }

    public synchronized C5055il0 s(Context context) {
        C5055il0 c5055il0 = C5055il0.b;
        return Ka3.d(context.getApplicationContext().getSharedPreferences("maya_agentic_gift", 0).getString("days", null));
    }

    public String toString() {
        switch (this.O) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "Arrangement#End";
            default:
                return super.toString();
        }
    }

    public synchronized C4926iH u(String str) {
        C4926iH c4926iH;
        String strConcat;
        try {
            LinkedHashMap linkedHashMap = C4926iH.d;
            c4926iH = (C4926iH) linkedHashMap.get(str);
            if (c4926iH == null) {
                if (AbstractC8011tn2.u(str, "TLS_", false)) {
                    strConcat = "SSL_".concat(str.substring(4));
                } else {
                    strConcat = AbstractC8011tn2.u(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
                }
                c4926iH = (C4926iH) linkedHashMap.get(strConcat);
                if (c4926iH == null) {
                    c4926iH = new C4926iH(str);
                }
                linkedHashMap.put(str, c4926iH);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c4926iH;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public Object v(String str, long j, boolean z, long j2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        LF2 lf2;
        long jLongValue;
        String str2;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        Object objA;
        if (interfaceC4174fU instanceof LF2) {
            lf2 = (LF2) interfaceC4174fU;
            int i = lf2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                lf2.W = i - Integer.MIN_VALUE;
            } else {
                lf2 = new LF2(this, interfaceC4174fU);
            }
        } else {
            lf2 = new LF2(this, interfaceC4174fU);
        }
        LF2 lf3 = lf2;
        Object obj = lf3.U;
        XU xu = XU.O;
        int i2 = lf3.W;
        if (i2 == 0) {
            Gg3.i(obj);
            C4133fJ2 c4133fJ2 = C4133fJ2.a;
            if (C4133fJ2.b(j)) {
                return Boolean.TRUE;
            }
            if (!z || j2 <= 0) {
                return Boolean.FALSE;
            }
            jLongValue = ((Number) interfaceC0035Ai0.a()).longValue();
            str2 = str;
            lf3.R = str2;
            interfaceC0035Ai1 = interfaceC0035Ai0;
            lf3.S = interfaceC0035Ai1;
            lf3.T = jLongValue;
            lf3.W = 1;
            objA = c4133fJ2.a(j, j2, 100L, lf3);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = lf3.T;
            InterfaceC0035Ai0 interfaceC0035Ai2 = lf3.S;
            String str3 = lf3.R;
            Gg3.i(obj);
            interfaceC0035Ai1 = interfaceC0035Ai2;
            jLongValue = j3;
            objA = obj;
            str2 = str3;
        }
        Boolean bool = (Boolean) objA;
        boolean zBooleanValue = bool.booleanValue();
        StringBuilder sbM = AbstractC0094Ax.m("GATE early tool=", str2, " waited_ms=", ((Number) interfaceC0035Ai1.a()).longValue() - jLongValue);
        sbM.append(" opened=");
        sbM.append(zBooleanValue ? 1 : 0);
        AbstractC3806e6.c(sbM.toString());
        return bool;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x010e -> B:50:0x0115). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object x(java.lang.String r25, long r26, boolean r28, long r29, long r31, defpackage.InterfaceC0035Ai0 r33, defpackage.InterfaceC0035Ai0 r34, defpackage.InterfaceC4174fU r35) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Rg3.x(java.lang.String, long, boolean, long, long, Ai0, Ai0, fU):java.lang.Object");
    }

    public C7273r30 z(Context context) {
        C7273r30 c7273r30 = C7273r30.d;
        if (c7273r30 == null) {
            synchronized (this) {
                c7273r30 = C7273r30.d;
                if (c7273r30 == null) {
                    c7273r30 = new C7273r30(context.getApplicationContext());
                    C7273r30.d = c7273r30;
                }
            }
        }
        return c7273r30;
    }
}

package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.assistant.MayaVoiceInteractionService;
import com.getmaya.android.automation.MayaNotificationListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: ji3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5312ji3 {
    public static final void a(C8715wR c8715wR, C8983xR c8983xR, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1263141354);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(799145394);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = C8179uR.c.I(context);
            c7639sQ.l0(objQ);
        }
        C8179uR c8179uR = (C8179uR) objQ;
        c7639sQ.r(false);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ2).O;
        C6343na2 c6343na2F = AbstractC1383Nh1.f(6, 2, c7639sQ, true);
        c7639sQ.b0(799151210);
        Object objQ3 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ3 == c6536oI) {
            objQ3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
        Object objI = AbstractC9355yo2.i(799152914, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(null, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(799154834, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(null, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(799156935, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h("", h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(799158695, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = T03.h(null, h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(799161642, c7639sQ, false);
        if (objI5 == c6536oI) {
            objI5 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI5);
        }
        c7639sQ.r(false);
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        long j = C4506gi.c().g;
        c4506gi.a();
        AbstractC1383Nh1.a(interfaceC0035Ai0, null, c6343na2F, 0.0f, null, j, C4506gi.c().p, 0.0f, 0L, null, null, null, ZF2.m(-1757683769, c7639sQ, new IR(c8715wR, c8983xR, c8179uR, interfaceC6123mk1, (InterfaceC6123mk1) objI5, interfaceC6123mk2, interfaceC6123mk3, (C3639dU) wu, context, interfaceC0035Ai0, interfaceC6123mk5, interfaceC6123mk4)), c7639sQ, (i >> 6) & 14, 384, 3994);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) c8715wR, (Object) c8983xR, (Object) interfaceC0035Ai0, i, 15);
        }
    }

    public static final void b(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-145539818);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(1736618290);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C8179uR.c.I(context);
                c7639sQ.l0(objQ);
            }
            C8179uR c8179uR = (C8179uR) objQ;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c8179uR.a.d, c7639sQ);
            c7639sQ.b0(1736622311);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI) {
                objQ2 = T03.h("", h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(1736623997, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1736626361, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            c7639sQ.r(false);
            List list = AbstractC3894eR.a;
            String str = (String) interfaceC6123mk1.getValue();
            EnumC4162fR enumC4162fR = (EnumC4162fR) interfaceC6123mk2.getValue();
            String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
            ArrayList arrayList = new ArrayList();
            for (Object obj : AbstractC3894eR.a) {
                C8715wR c8715wR = (C8715wR) obj;
                if (enumC4162fR == null || c8715wR.c == enumC4162fR) {
                    if (lowerCase.length() != 0) {
                        String str2 = c8715wR.b;
                        Locale locale = Locale.ROOT;
                        if (!AbstractC5868ln2.x(str2.toLowerCase(locale), lowerCase, false) && !AbstractC5868ln2.x(c8715wR.e.toLowerCase(locale), lowerCase, false) && !AbstractC5868ln2.x(c8715wR.c.O.toLowerCase(locale), lowerCase, false)) {
                            List list2 = c8715wR.f;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC5868ln2.x(((String) it.next()).toLowerCase(Locale.ROOT), lowerCase, false)) {
                                    }
                                }
                            }
                        }
                    }
                    arrayList.add(obj);
                    break;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((Map) interfaceC6123mk1F.getValue()).containsKey(((C8715wR) obj2).a)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (!((Map) interfaceC6123mk1F.getValue()).containsKey(((C8715wR) obj3).a)) {
                    arrayList3.add(obj3);
                }
            }
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-2063880736, c7639sQ, new C9148y3(arrayList2, arrayList3, interfaceC6123mk1, interfaceC6123mk2, c8179uR, interfaceC6123mk3, 3)), c7639sQ, 196608, 31);
            C8715wR c8715wR2 = (C8715wR) interfaceC6123mk3.getValue();
            if (c8715wR2 != null) {
                C8983xR c8983xRL = c8179uR.l(c8715wR2);
                c7639sQ.b0(-685678118);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI) {
                    objQ3 = new C7879tJ(interfaceC6123mk3, 7);
                    c7639sQ.l0(objQ3);
                }
                c7639sQ.r(false);
                a(c8715wR2, c8983xRL, (InterfaceC0035Ai0) objQ3, c7639sQ, 456);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 17);
        }
    }

    public static final void c(C8715wR c8715wR, float f, C7639sQ c7639sQ, int i, int i2) {
        c7639sQ.d0(-2121207426);
        float f2 = (i2 & 2) != 0 ? 40 : f;
        InterfaceC3170bi1 interfaceC3170bi1L = d.l(C2527Yh1.b, f2);
        float f3 = AbstractC7156qc1.c;
        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1L, RW1.b(f3));
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a);
        c4506gi.a();
        InterfaceC3170bi1 interfaceC3170bi1B2 = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B, RW1.b(f3));
        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
        int i3 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            AbstractC6494o8.n(i3, c7639sQ, i3, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        String upperCase = AbstractC5868ln2.p0(1, c8715wR.b).toUpperCase(Locale.ROOT);
        ZA2 za2N = C6536oI.N();
        c4506gi.a();
        float f4 = f2;
        DA2.b(upperCase, null, C4506gi.c().p, 0L, null, C1794Rg0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 196608, 0, 65498);
        c7639sQ.r(true);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new WH(c8715wR, f4, i, i2);
        }
    }

    public static final void d(InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1139352136);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
            A03.a(interfaceC6289nN0, new C5430k92(interfaceC6289nN0, T03.o(interfaceC0035Ai0, c7639sQ), 0), c7639sQ);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 17, interfaceC0035Ai0);
        }
    }

    public static final void e(InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1584645579);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
            A03.a(interfaceC6289nN0, new C5430k92(interfaceC6289nN0, T03.o(interfaceC0035Ai0, c7639sQ), 1), c7639sQ);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 18, interfaceC0035Ai0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    public static final void f(boolean z, EnumC9642zt1 enumC9642zt1, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        BO1 bo1V;
        c7639sQ.d0(-49992370);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(enumC9642zt1) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 896) == 0) {
                i3 |= c7639sQ.i(interfaceC0139Bi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i3 & 731) == 146 || !c7639sQ.F()) {
                if (i4 != 0) {
                    interfaceC0139Bi1 = C5395k22.g0;
                } else {
                    interfaceC0139Bi1 = interfaceC0139Bi0;
                }
                A03.e(c7639sQ, new C5966m92(z, (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), enumC9642zt1, T03.o(interfaceC0139Bi1, c7639sQ), null), Boolean.valueOf(z));
                interfaceC0139Bi0 = interfaceC0139Bi1;
            } else {
                c7639sQ.V();
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new DS(z, enumC9642zt1, interfaceC0139Bi0, i, i2);
            }
        }
        i3 |= 384;
        if ((i3 & 731) == 146) {
            if (i4 != 0) {
                interfaceC0139Bi1 = C5395k22.g0;
            } else {
                interfaceC0139Bi1 = interfaceC0139Bi0;
            }
            A03.e(c7639sQ, new C5966m92(z, (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), enumC9642zt1, T03.o(interfaceC0139Bi1, c7639sQ), null), Boolean.valueOf(z));
            interfaceC0139Bi0 = interfaceC0139Bi1;
        } else {
            if (i4 != 0) {
                interfaceC0139Bi1 = C5395k22.g0;
            } else {
                interfaceC0139Bi1 = interfaceC0139Bi0;
            }
            A03.e(c7639sQ, new C5966m92(z, (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), enumC9642zt1, T03.o(interfaceC0139Bi1, c7639sQ), null), Boolean.valueOf(z));
            interfaceC0139Bi0 = interfaceC0139Bi1;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new DS(z, enumC9642zt1, interfaceC0139Bi0, i, i2);
        }
    }

    public static final void g(S72 s72, C5806la1 c5806la1, boolean z, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        EnumC0773Hk2 enumC0773Hk2;
        c7639sQ.d0(-1730037751);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, new C3557d92(context, 7), c7639sQ, 8, 6);
        boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
        c7639sQ.b0(-727733879);
        boolean zH = c7639sQ.h(zBooleanValue);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (zH || objQ == obj) {
            boolean zBooleanValue2 = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            Z82 z82 = Z82.Q;
            Z82 z83 = Z82.P;
            objQ = zBooleanValue2 ? AbstractC6820pM.i(z83, z82) : AbstractC6820pM.i(Z82.O, z83, z82);
            c7639sQ.l0(objQ);
        }
        List list = (List) objQ;
        c7639sQ.r(false);
        C8322uy1 c8322uy1 = (C8322uy1) AbstractC6374ng3.d(new Object[0], null, K52.c0, c7639sQ, 3080, 6);
        Z82 z84 = (Z82) list.get(AbstractC9316yf3.i(c8322uy1.h(), 0, AbstractC6820pM.f(list)));
        C1591Ph1 c1591Ph1 = new C1591Ph1(list, context, c5806la1, c8322uy1);
        boolean z3 = c8322uy1.h() > 0;
        c7639sQ.b0(-727720879);
        boolean zG = c7639sQ.g(c8322uy1);
        Object objQ2 = c7639sQ.Q();
        if (zG || objQ2 == obj) {
            objQ2 = new C8250uh(25, c8322uy1);
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        AbstractC7693sc3.a(z3, (InterfaceC0035Ai0) objQ2, c7639sQ, 0, 0);
        A03.e(c7639sQ, new C7305r92(context, null), UG2.a);
        int iOrdinal = z84.ordinal();
        if (iOrdinal == 0) {
            enumC0773Hk2 = EnumC0773Hk2.Q;
        } else if (iOrdinal == 1) {
            enumC0773Hk2 = EnumC0773Hk2.R;
        } else {
            if (iOrdinal != 2) {
                throw new C6288nN();
            }
            enumC0773Hk2 = EnumC0773Hk2.S;
        }
        InterfaceC6123mk1 interfaceC6123mk1O = T03.o(interfaceC0139Bi0, c7639sQ);
        c7639sQ.b0(-727706985);
        boolean zG2 = c7639sQ.g(interfaceC6123mk1O) | c7639sQ.g(enumC0773Hk2);
        Object objQ3 = c7639sQ.Q();
        if (zG2 || objQ3 == obj) {
            objQ3 = new C7573s92(enumC0773Hk2, interfaceC6123mk1O, null);
            c7639sQ.l0(objQ3);
        }
        c7639sQ.r(false);
        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ3, enumC0773Hk2);
        WeakHashMap weakHashMap = C7930tV2.v;
        boolean zBooleanValue3 = ((Boolean) UF0.o(c7639sQ).c.d.getValue()).booleanValue();
        int size = list.size() + (z2 ? 1 : 0);
        int iH = c8322uy1.h() + (z2 ? 1 : 0);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1H = Dg3.h(AbstractC3172bi3.a(d.c, new TP(3, 29)));
        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.P, false);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H);
        InterfaceC5228jQ.g.getClass();
        InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(interfaceC0035Ai0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        AbstractC7529s03.a(z84, d.q(c2527Yh1, AbstractC7231qt1.b), Ea3.h(650, 0, null, 6), "setupPage", ZF2.m(1675350698, c7639sQ, new C8109u92(s72, z, zBooleanValue3, c1591Ph1, size, iH)), c7639sQ, 28080);
        c7639sQ.r(true);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new E4(s72, c5806la1, z, z2, interfaceC0139Bi0, i, 1);
        }
    }

    public static final void h(JN jn, JN jn2, JN jn3, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1617272347);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(jn2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(jn3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            FillElement fillElement = d.c;
            C6536oI c6536oI = AbstractC8255ui.c;
            C1206Lp c1206Lp = C8289uq0.a0;
            MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, fillElement);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            NM nm = NM.a;
            InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(androidx.compose.foundation.layout.a.q(nm.a(c2527Yh1, true), 0.0f, AbstractC7231qt1.h + AbstractC7231qt1.j, 0.0f, 0.0f, 13), AbstractC9058xh3.c(0, c7639sQ, 0, 1));
            float f = AbstractC7231qt1.a;
            InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(interfaceC3170bi1D, f, 0.0f, 2);
            int i4 = (i2 << 6) & 7168;
            MM mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
            int i5 = c7639sQ.P;
            int i6 = i2;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA2);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            jn2.i(nm, c7639sQ, Integer.valueOf(((i4 >> 6) & 112) | 6));
            c7639sQ.r(true);
            InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.layout.a.o(d.d(c2527Yh1, 1.0f), f, 0.0f, 2), 0.0f, 10, 0.0f, 12, 5);
            MM mmA3 = KM.a(c6536oI, C8289uq0.b0, c7639sQ, 48);
            int i7 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA3);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            jn3.i(nm, c7639sQ, Integer.valueOf(((i6 >> 3) & 112) | 6));
            jn.j(c7639sQ, Integer.valueOf(i6 & 14));
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(jn, jn2, jn3, i, 17);
        }
    }

    public static final void i(boolean z, JN jn, C1591Ph1 c1591Ph1, C7639sQ c7639sQ, int i) {
        int i2;
        boolean zIsIgnoringBatteryOptimizations;
        int i3 = 16;
        c7639sQ.d0(-462955628);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c1591Ph1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i2;
        if ((i4 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(870360628);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = R03.d(0);
                c7639sQ.l0(objQ);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objQ;
            Object objI = AbstractC9355yo2.i(870362112, c7639sQ, false);
            if (objI == c6536oI) {
                objI = new C8250uh(23, c8322uy1);
                c7639sQ.l0(objI);
            }
            c7639sQ.r(false);
            d((InterfaceC0035Ai0) objI, c7639sQ, 6);
            c8322uy1.h();
            try {
                zIsIgnoringBatteryOptimizations = ((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName());
            } catch (Exception unused) {
                zIsIgnoringBatteryOptimizations = true;
            }
            boolean z2 = zIsIgnoringBatteryOptimizations;
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, K52.U, c7639sQ, 3080, 6);
            boolean zCanDrawOverlays = Settings.canDrawOverlays(context);
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            boolean zA = C7324rE0.A(context);
            C3775e c3775e = C3775e.a;
            EnumC6721p enumC6721pL = C3775e.l(context);
            boolean z3 = MayaVoiceInteractionService.O;
            boolean zG = T03.g(context);
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, K52.W, c7639sQ, 3080, 6);
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, K52.V, c7639sQ, 3080, 6);
            int i5 = Build.VERSION.SDK_INT;
            C6742p4 c6742p4 = new C6742p4(context, i3);
            f(z, EnumC9642zt1.V, c6742p4, c7639sQ, (i4 & 14) | 48, 0);
            e(new C4292fv0(context, i5, c6742p4, interfaceC6123mk2, interfaceC6123mk3), c7639sQ, 0);
            h(jn, ZF2.m(-1618299761, c7639sQ, new C3824e92(AbstractC4624h83.n(3, EnumC9374yt1.ACCESS_SAY, EnumC9374yt1.ACCESS_TRUST, z, c7639sQ, ((i4 << 9) & 7168) | 438, 0), z2, zCanDrawOverlays, zA, enumC6721pL, i5, interfaceC6123mk3, zG, context, interfaceC6123mk1, interfaceC6123mk2)), ZF2.m(-331817456, c7639sQ, new N4(z2, interfaceC6123mk1, context, c1591Ph1)), c7639sQ, ((i4 >> 3) & 14) | 432);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4092f92(z, jn, c1591Ph1, i, 0);
        }
    }

    public static final void j(String str, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        long j2;
        long j3;
        c7639sQ.d0(-1847346729);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            QW1 qw1B = RW1.b(999);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(C2527Yh1.b, qw1B);
            if (z) {
                C4506gi.a.a();
                j = C4506gi.c().k;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().i;
            }
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, j, AbstractC5416k63.a);
            float f = 1;
            if (z) {
                C4506gi.a.a();
                j2 = C4506gi.c().k;
            } else {
                C4506gi.a.a();
                j2 = C4506gi.c().j;
            }
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(a.e(C4401gJ2.b(f, j2, interfaceC3170bi1B, qw1B), false, null, null, interfaceC0035Ai0, 7), AbstractC7156qc1.d, AbstractC7156qc1.b);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            if (z) {
                j3 = C8427vM.d;
            } else {
                C4506gi.a.a();
                j3 = C4506gi.c().q;
            }
            DA2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, i2 & 14, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new AR(str, z, interfaceC0035Ai0, i, 0);
        }
    }

    public static final void k(C8983xR c8983xR, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        C2527Yh1 c2527Yh1;
        boolean z2;
        c7639sQ.d0(852837319);
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
        C6536oI c6536oI = AbstractC8255ui.c;
        C1206Lp c1206Lp = C8289uq0.a0;
        MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z3) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp = C4962iQ.f;
        Ve3.g(c7639sQ, mp, mmA);
        MP mp2 = C4962iQ.e;
        Ve3.g(c7639sQ, mp2, ab1N);
        MP mp3 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
        }
        MP mp4 = C4962iQ.d;
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
        InterfaceC3170bi1 interfaceC3170bi1E = a.e(d.d(c2527Yh2, 1.0f), false, null, null, interfaceC0035Ai0, 7);
        float f = AbstractC7156qc1.d;
        float f2 = AbstractC7156qc1.c;
        InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E, f, f2);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
        int i3 = c7639sQ.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
        if (!z3) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, c3118bX1B);
        Ve3.g(c7639sQ, mp2, ab1N2);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
        }
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
        C8715wR c8715wR = c8983xR.a;
        c(c8715wR, 0.0f, c7639sQ, 8, 2);
        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f2));
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
        MM mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
        int i4 = c7639sQ.P;
        AB1 ab1N3 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
        if (!z3) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, mmA2);
        Ve3.g(c7639sQ, mp2, ab1N3);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
        }
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
        String str = c8715wR.b;
        ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
        String str2 = c8983xR.c;
        if (str2 == null) {
            str2 = c8715wR.e;
        }
        ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
        c4506gi.a();
        DA2.b(str2, androidx.compose.foundation.layout.a.q(c2527Yh2, 0.0f, 2, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B1, c7639sQ, 48, 3072, 57336);
        c7639sQ.r(true);
        c7639sQ.b0(539163610);
        if (c8983xR.b) {
            c2527Yh1 = c2527Yh2;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh1, 8), RW1.b(999));
            c4506gi.a();
            z2 = false;
            AbstractC1837Rr.a(a.b(interfaceC3170bi1A, C4506gi.c().n, AbstractC5416k63.a), c7639sQ, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
        } else {
            c2527Yh1 = c2527Yh2;
            z2 = false;
        }
        c7639sQ.r(z2);
        C6986pz0 c6986pz0T = AbstractC6726p03.t();
        c4506gi.a();
        AbstractC3760dw0.a(c6986pz0T, null, d.l(c2527Yh1, 20), C4506gi.c().r, c7639sQ, 432, 0);
        c7639sQ.r(true);
        c7639sQ.b0(-836780237);
        if (z) {
            c4506gi.a();
            AbstractC5927m13.a(1, 54, 0, C4506gi.c().j, c7639sQ, androidx.compose.foundation.layout.a.q(c2527Yh1, 68, 0.0f, 0.0f, 0.0f, 14));
        }
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ, z2, true);
        if (bo1G != null) {
            bo1G.d = new BR(c8983xR, z, interfaceC0035Ai0, i, 0);
        }
    }

    public static final void l(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:53:0x00de  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public static final void m(C6956pr2 c6956pr2, boolean z, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        String strI;
        ZA2 za2;
        C2527Yh1 c2527Yh1;
        EnumC9374yt1 enumC9374yt1;
        int i4;
        boolean z4;
        BO1 bo1V;
        c7639sQ.d0(1493194881);
        if ((i & 14) == 0) {
            i3 = i | (c7639sQ.g(c6956pr2) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 112) == 0) {
                z2 = z;
                i3 |= c7639sQ.h(z2) ? 32 : 16;
            }
            if ((i3 & 91) == 18 || !c7639sQ.F()) {
                if (i5 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                strI = AbstractC5952m63.i(AbstractC4624h83.m((EnumC9374yt1) c6956pr2.P), c7639sQ);
                if (z3) {
                    za2 = AbstractC7766st1.q;
                } else if (AbstractC5550kc3.f(strI).length() <= 72) {
                    za2 = AbstractC7766st1.n;
                } else if (AbstractC5550kc3.f(strI).length() <= 112) {
                    za2 = AbstractC7766st1.o;
                } else {
                    za2 = AbstractC7766st1.p;
                }
                c2527Yh1 = C2527Yh1.b;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, z3 ? 4 : 14));
                AbstractC5016ic3.b(strI, (UU1) c6956pr2.Q, za2, null, false, false, false, c7639sQ, 0, 120);
                c7639sQ.b0(1793391089);
                enumC9374yt1 = (EnumC9374yt1) c6956pr2.R;
                if (enumC9374yt1 != null && !z3) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 12));
                    AbstractC5016ic3.b(AbstractC5952m63.i(AbstractC4624h83.m(enumC9374yt1), c7639sQ), (UU1) c6956pr2.S, AbstractC7766st1.r, null, false, false, false, c7639sQ, 221568, 72);
                }
                c7639sQ.r(false);
                if (z3) {
                    i4 = 10;
                } else {
                    i4 = 22;
                }
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i4));
                z4 = z3;
            } else {
                c7639sQ.V();
                z4 = z2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C5333jo(c6956pr2, z4, i, i2, 3);
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i3 & 91) == 18) {
            if (i5 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            strI = AbstractC5952m63.i(AbstractC4624h83.m((EnumC9374yt1) c6956pr2.P), c7639sQ);
            if (z3) {
                za2 = AbstractC7766st1.q;
            } else if (AbstractC5550kc3.f(strI).length() <= 72) {
                za2 = AbstractC7766st1.n;
            } else if (AbstractC5550kc3.f(strI).length() <= 112) {
                za2 = AbstractC7766st1.o;
            } else {
                za2 = AbstractC7766st1.p;
            }
            c2527Yh1 = C2527Yh1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, z3 ? 4 : 14));
            AbstractC5016ic3.b(strI, (UU1) c6956pr2.Q, za2, null, false, false, false, c7639sQ, 0, 120);
            c7639sQ.b0(1793391089);
            enumC9374yt1 = (EnumC9374yt1) c6956pr2.R;
            if (enumC9374yt1 != null) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 12));
                AbstractC5016ic3.b(AbstractC5952m63.i(AbstractC4624h83.m(enumC9374yt1), c7639sQ), (UU1) c6956pr2.S, AbstractC7766st1.r, null, false, false, false, c7639sQ, 221568, 72);
            }
            c7639sQ.r(false);
            if (z3) {
                i4 = 10;
            } else {
                i4 = 22;
            }
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i4));
            z4 = z3;
        } else {
            if (i5 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            strI = AbstractC5952m63.i(AbstractC4624h83.m((EnumC9374yt1) c6956pr2.P), c7639sQ);
            if (z3) {
                za2 = AbstractC7766st1.q;
            } else if (AbstractC5550kc3.f(strI).length() <= 72) {
                za2 = AbstractC7766st1.n;
            } else if (AbstractC5550kc3.f(strI).length() <= 112) {
                za2 = AbstractC7766st1.o;
            } else {
                za2 = AbstractC7766st1.p;
            }
            c2527Yh1 = C2527Yh1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, z3 ? 4 : 14));
            AbstractC5016ic3.b(strI, (UU1) c6956pr2.Q, za2, null, false, false, false, c7639sQ, 0, 120);
            c7639sQ.b0(1793391089);
            enumC9374yt1 = (EnumC9374yt1) c6956pr2.R;
            if (enumC9374yt1 != null) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 12));
                AbstractC5016ic3.b(AbstractC5952m63.i(AbstractC4624h83.m(enumC9374yt1), c7639sQ), (UU1) c6956pr2.S, AbstractC7766st1.r, null, false, false, false, c7639sQ, 221568, 72);
            }
            c7639sQ.r(false);
            if (z3) {
                i4 = 10;
            } else {
                i4 = 22;
            }
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i4));
            z4 = z3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5333jo(c6956pr2, z4, i, i2, 3);
        }
    }

    public static final void n(S72 s72, boolean z, boolean z2, JN jn, C1591Ph1 c1591Ph1, C1591Ph1 c1591Ph2, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(990159762);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        C7328rF0 c7328rF0J = Dg3.j(c7639sQ);
        c7639sQ.b0(-886900763);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = new AtomicBoolean(false);
            c7639sQ.l0(objQ2);
        }
        AtomicBoolean atomicBoolean = (AtomicBoolean) objQ2;
        c7639sQ.r(false);
        InterfaceC6268nI interfaceC6268nI = (InterfaceC6268nI) c7639sQ.l(CQ.d);
        c7639sQ.b0(-886896374);
        Object objQ3 = c7639sQ.Q();
        if (objQ3 == c6536oI) {
            objQ3 = T03.h(Boolean.FALSE, H53.Y);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, K52.X, c7639sQ, 3080, 6);
        A03.e(c7639sQ, new C4360g92(null, interfaceC6123mk2, context), UG2.a);
        f(z, EnumC9642zt1.O, null, c7639sQ, ((i >> 3) & 14) | 48, 4);
        e(new C3557d92(context, 2), c7639sQ, 0);
        Dg3.b(c7328rF0J, "wizard", new C6742p4(context, 17), c7639sQ, 48, 0);
        h(jn, ZF2.m(1710587341, c7639sQ, new C6780pC(AbstractC4624h83.n(1, EnumC9374yt1.KEY_SAY, null, z, c7639sQ, ((i << 6) & 7168) | 438, 0), z2, c7328rF0J, context, interfaceC6123mk1, interfaceC6268nI, 9)), ZF2.m(-1861089522, c7639sQ, new C7530s1(c7328rF0J, (C3639dU) wu, context, s72, c1591Ph1, atomicBoolean, c1591Ph2)), c7639sQ, ((i >> 9) & 14) | 432);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7323rE(s72, z, z2, jn, c1591Ph1, c1591Ph2, i);
        }
    }

    public static final void o(C8715wR c8715wR, C8983xR c8983xR, boolean z, boolean z2, String str, String str2, String str3, FR fr, CR cr, InterfaceC0035Ai0 interfaceC0035Ai0, C4595h3 c4595h3, C7639sQ c7639sQ, int i, int i2) {
        C2527Yh1 c2527Yh1;
        float f;
        C2527Yh1 c2527Yh2;
        boolean z3;
        String strC;
        long j;
        c7639sQ.d0(-183602839);
        C2527Yh1 c2527Yh3 = C2527Yh1.b;
        float f2 = AbstractC7156qc1.d;
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, f2));
        String strJ = AbstractC5952m63.j(R.string.shell_conn_linked_line, new Object[]{t(c8983xR.d, c7639sQ), t(c8983xR.e, c7639sQ)}, c7639sQ);
        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
        c7639sQ.b0(913218387);
        String str4 = c8715wR.a;
        if (AbstractC2894ag3.b(str4, "gdrive")) {
            String strD = PU1.d(c2527Yh3, f2, c7639sQ, R.string.shell_conn_gdrive_note, c7639sQ);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            f = f2;
            DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            c2527Yh1 = c2527Yh3;
            AbstractC3248c11.c(PU1.d(c2527Yh1, AbstractC7156qc1.b, c7639sQ, R.string.shell_conn_pick_more_files, c7639sQ), cr, null, null, !z, 0L, c7639sQ, (i >> 21) & 112, 44);
        } else {
            c2527Yh1 = c2527Yh3;
            f = f2;
        }
        c7639sQ.r(false);
        c7639sQ.b0(913241116);
        if (AbstractC2894ag3.b(str4, "telegram")) {
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            if (str3 != null) {
                c7639sQ.b0(913244554);
                strC = AbstractC5952m63.j(R.string.shell_conn_messages_go_to, new Object[]{str3}, c7639sQ);
                c7639sQ.r(false);
            } else {
                strC = PU1.c(c7639sQ, 913247037, R.string.shell_conn_no_chat_yet, c7639sQ, false);
            }
            ZA2 za2B2 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            if (str3 == null) {
                c4506gi.a();
                j = C4506gi.c().m;
            } else {
                c4506gi.a();
                j = C4506gi.c().q;
            }
            DA2.b(strC, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65530);
            c2527Yh2 = c2527Yh1;
            AbstractC3248c11.c(PU1.d(c2527Yh2, AbstractC7156qc1.b, c7639sQ, R.string.shell_conn_detect_chat, c7639sQ), fr, null, null, !z, 0L, c7639sQ, (i >> 18) & 112, 44);
            z3 = false;
        } else {
            c2527Yh2 = c2527Yh1;
            z3 = false;
        }
        c7639sQ.r(z3);
        c7639sQ.b0(913258964);
        if (str != null) {
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC7156qc1.c));
            AbstractC2904ai3.a(str, null, EnumC4567gx.O, c7639sQ, 384, 2);
        }
        c7639sQ.r(z3);
        c7639sQ.b0(913262612);
        if (str2 != null) {
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC7156qc1.c));
            AbstractC2904ai3.a(str2, null, EnumC4567gx.P, c7639sQ, 384, 2);
        }
        c7639sQ.r(z3);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC7156qc1.f));
        if (z2) {
            c7639sQ.b0(-1753441370);
            String str5 = c8715wR.b;
            AbstractC2904ai3.a(AbstractC5952m63.j(R.string.shell_conn_disconnect_warning, new Object[]{str5}, c7639sQ), null, EnumC4567gx.Q, c7639sQ, 384, 2);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC7156qc1.c));
            String strJ2 = AbstractC5952m63.j(R.string.shell_conn_disconnect_named, new Object[]{str5}, c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
            c4506gi.a();
            AbstractC3248c11.a(strJ2, c4595h3, interfaceC3170bi1D, null, false, C4506gi.c().o, c7639sQ, ((i2 << 3) & 112) | 384, 24);
            c7639sQ.r(z3);
        } else {
            c7639sQ.b0(-1752830174);
            String strI = AbstractC5952m63.i(R.string.shell_conn_disconnect, c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh2, 1.0f);
            c4506gi.a();
            AbstractC3248c11.c(strI, interfaceC0035Ai0, interfaceC3170bi1D2, null, false, C4506gi.c().o, c7639sQ, ((i >> 24) & 112) | 384, 24);
            c7639sQ.r(z3);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new MR(c8715wR, c8983xR, z, z2, str, str2, str3, fr, cr, interfaceC0035Ai0, c4595h3, i, i2);
        }
    }

    public static final void p(boolean z, JN jn, C1591Ph1 c1591Ph1, C7639sQ c7639sQ, int i) {
        C8322uy1 c8322uy1;
        c7639sQ.d0(-955682280);
        int i2 = (i & 14) == 0 ? (c7639sQ.h(z) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c1591Ph1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(648225503);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                int i4 = Build.VERSION.SDK_INT;
                ArrayList arrayListK = AbstractC6820pM.k(new Y82(X82.O, "Microphone", "So you can talk to Maya. Required.", Collections.singletonList("android.permission.RECORD_AUDIO"), true, false, 32));
                if (i4 >= 33) {
                    arrayListK.add(new Y82(X82.P, "Notifications", "Maya's own notification, which keeps her running in the background.", Collections.singletonList("android.permission.POST_NOTIFICATIONS"), false, false, 48));
                }
                arrayListK.add(new Y82(X82.Q, "Camera", "So she can take a photo or look at what you point the phone at.", Collections.singletonList("android.permission.CAMERA"), false, false, 48));
                arrayListK.add(new Y82(X82.R, "Phone calls", "So she can place a call for you.", Collections.singletonList("android.permission.CALL_PHONE"), false, false, 48));
                arrayListK.add(new Y82(X82.S, "Contacts", "So a name is enough — she looks up the number.", Collections.singletonList("android.permission.READ_CONTACTS"), false, false, 48));
                arrayListK.add(new Y82(X82.T, "SMS", "So she can send a text message.", Collections.singletonList("android.permission.SEND_SMS"), false, false, 48));
                arrayListK.add(new Y82(X82.U, "Location", "Weather, navigation, and where you are.", AbstractC6820pM.i("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"), false, true, 16));
                arrayListK.add(new Y82(X82.V, "Gallery & files", "So she can find a photo or file and send it.", i4 >= 33 ? AbstractC6820pM.i("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO") : Collections.singletonList("android.permission.READ_EXTERNAL_STORAGE"), false, true, 16));
                arrayListK.add(new Y82(X82.W, "Answer & manage calls", "So she can announce who is calling and answer or reject it.", AbstractC6820pM.i("android.permission.READ_PHONE_STATE", "android.permission.ANSWER_PHONE_CALLS", "android.permission.READ_CALL_LOG"), false, false, 48));
                if (i4 >= 31) {
                    arrayListK.add(new Y82(X82.X, "Bluetooth", "So her voice plays on your earbuds or speaker.", Collections.singletonList("android.permission.BLUETOOTH_CONNECT"), false, false, 48));
                }
                c7639sQ.l0(arrayListK);
                objQ = arrayListK;
            }
            List<Y82> list = (List) objQ;
            Object objI = AbstractC9355yo2.i(648227726, c7639sQ, false);
            if (objI == obj) {
                objI = R03.d(0);
                c7639sQ.l0(objI);
            }
            C8322uy1 c8322uy2 = (C8322uy1) objI;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, K52.Y, c7639sQ, 3080, 6);
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, K52.Z, c7639sQ, 3080, 6);
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, K52.a0, c7639sQ, 3080, 6);
            c7639sQ.b0(648264298);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == obj) {
                objQ2 = T03.h(Q50.O, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objQ2;
            Object objI2 = AbstractC9355yo2.i(648266831, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI2;
            c7639sQ.r(false);
            BU0 bu0G = AbstractC7837t83.g(new I2(5), new UX0(context, list, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk5, c8322uy2), c7639sQ, 8);
            c7639sQ.b0(648294106);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == obj) {
                c8322uy1 = c8322uy2;
                objQ3 = new C8250uh(24, c8322uy1);
                c7639sQ.l0(objQ3);
            } else {
                c8322uy1 = c8322uy2;
            }
            c7639sQ.r(false);
            d((InterfaceC0035Ai0) objQ3, c7639sQ, 6);
            f(z, EnumC9642zt1.R, null, c7639sQ, (i3 & 14) | 48, 4);
            e(new C3557d92(context, 4), c7639sQ, 0);
            c8322uy1.h();
            int iF = PU0.f(AbstractC7088qM.r(list, 10));
            if (iF < 16) {
                iF = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
            for (Y82 y82 : list) {
                linkedHashMap.put(y82.a, Boolean.valueOf(AbstractC5045ii3.b(y82, new C6502o92(context, 1))));
            }
            boolean z2 = AbstractC4986iW.d(context, "android.permission.RECORD_AUDIO") == 0;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!AbstractC2894ag3.b(linkedHashMap.get(((Y82) obj2).a), Boolean.TRUE)) {
                    arrayList.add(obj2);
                }
            }
            c7639sQ.b0(648317586);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == obj) {
                objQ4 = Boolean.valueOf(!arrayList.isEmpty());
                c7639sQ.l0(objQ4);
            }
            boolean zBooleanValue = ((Boolean) objQ4).booleanValue();
            c7639sQ.r(false);
            A03.e(c7639sQ, new C6234n92(arrayList, zBooleanValue, context, (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, K52.b0, c7639sQ, 3080, 6), null), Boolean.valueOf(arrayList.isEmpty()));
            List list2 = (List) interfaceC6123mk4.getValue();
            Boolean bool = (Boolean) interfaceC6123mk5.getValue();
            bool.getClass();
            A03.f(list2, bool, new C6770p92(bu0G, interfaceC6123mk5, interfaceC6123mk4, context, null), c7639sQ);
            h(jn, ZF2.m(-197263875, c7639sQ, new C6778pB1(AbstractC4624h83.n(2, EnumC9374yt1.PERM_SAY, EnumC9374yt1.PERM_TRUST, z, c7639sQ, ((i3 << 9) & 7168) | 438, 0), list, z2, linkedHashMap, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk2, context, interfaceC6123mk1)), ZF2.m(925015324, c7639sQ, new UT(arrayList, c1591Ph1, z2, interfaceC6123mk5, interfaceC6123mk4)), c7639sQ, ((i3 >> 3) & 14) | 432);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4092f92(z, jn, c1591Ph1, i, 1);
        }
    }

    public static final void q(C8715wR c8715wR, boolean z, C4698hR c4698hR, String str, String str2, InterfaceC0139Bi0 interfaceC0139Bi0, D1 d1, CR cr, C3430ch c3430ch, FR fr, C7639sQ c7639sQ, int i) {
        boolean z2;
        String str3;
        C2527Yh1 c2527Yh1;
        C7750sp1 c7750sp1;
        boolean z3;
        int i2;
        String strJ;
        String str4;
        boolean z4;
        boolean z5;
        c7639sQ.d0(-1082580255);
        int i3 = c8715wR.d;
        C7750sp1 c7750sp2 = c8715wR.h;
        boolean z6 = (i3 == 3 || c7750sp2 == null || !(AbstractC8011tn2.o(c7750sp2.a) ^ true)) ? false : true;
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        String str5 = c8715wR.b;
        if (c4698hR != null) {
            c7639sQ.b0(-2008928336);
            String strD = PU1.d(c2527Yh2, AbstractC7156qc1.f, c7639sQ, R.string.shell_conn_enter_code, c7639sQ);
            ZA2 za2P = C6536oI.P();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            str3 = str5;
            c2527Yh1 = c2527Yh2;
            c7750sp1 = c7750sp2;
            DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
            float f = AbstractC7156qc1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, ZF2.m(-1748645130, c7639sQ, new C3410cd(c4698hR, 8)), c7639sQ, 12582912, 127);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c4506gi.a();
            AbstractC3341cM1.a(d.l(c2527Yh1, 16), C4506gi.c().k, 2, 0L, 0, c7639sQ, 390, 24);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            String strI = AbstractC5952m63.i(R.string.shell_conn_waiting_approve, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            z2 = true;
            c7639sQ.r(true);
            z3 = false;
            c7639sQ.r(false);
            i2 = i3;
        } else {
            z2 = true;
            str3 = str5;
            c2527Yh1 = c2527Yh2;
            c7750sp1 = c7750sp2;
            z3 = false;
            if (z6) {
                c7639sQ.b0(-2007814320);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.f));
                if (AbstractC2894ag3.b(c8715wR.a, "gdrive")) {
                    strJ = PU1.c(c7639sQ, 2013450059, R.string.shell_conn_connect_pick_files, c7639sQ, false);
                } else {
                    c7639sQ.b0(2013452369);
                    strJ = AbstractC5952m63.j(R.string.shell_conn_connect_named, new Object[]{str3}, c7639sQ);
                    c7639sQ.r(false);
                }
                i2 = i3;
                AbstractC3248c11.a(strJ, i2 == 2 ? c3430ch : cr, d.d(c2527Yh1, 1.0f), null, !z, 0L, c7639sQ, 384, 40);
                c7639sQ.r(false);
            } else {
                i2 = i3;
                c7639sQ.b0(-2007232915);
                c7639sQ.r(false);
            }
        }
        c7639sQ.b0(2013462905);
        List list = c8715wR.j;
        String str6 = c8715wR.i;
        if ((i2 == 3 || (str6 != null && (list.isEmpty() ^ z2))) && c4698hR == null) {
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.f));
            String strI2 = AbstractC5952m63.i(z6 ? R.string.shell_conn_or_own_token : R.string.shell_conn_set_up, c7639sQ);
            ZA2 za2P2 = C6536oI.P();
            C4506gi c4506gi2 = C4506gi.a;
            c4506gi2.a();
            boolean z7 = z3;
            str4 = str6;
            DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P2, c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.b));
            AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, ZF2.m(-370447841, c7639sQ, new GR(c8715wR, 1)), c7639sQ, 12582912, 127);
            c7639sQ.b0(2013489601);
            if (str4 != null) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
                AbstractC3248c11.c(AbstractC5952m63.j(R.string.shell_conn_open_named, new Object[]{str3}, c7639sQ), d1, null, null, false, 0L, c7639sQ, (i >> 15) & 112, 60);
            }
            c7639sQ.r(z7);
            InterfaceC3170bi1 interfaceC3170bi1F = AbstractC9355yo2.f(c2527Yh1, AbstractC7156qc1.d, c7639sQ, c2527Yh1, 1.0f);
            C9476zG0 c9476zG0 = new C9476zG0(0, null, 7, 0, 123);
            c4506gi2.a();
            int i5 = i >> 12;
            IH.i(str2, interfaceC0139Bi0, interfaceC3170bi1F, false, false, null, null, AbstractC6292nO.c, null, null, null, null, null, false, null, c9476zG0, null, true, 0, 0, RW1.b(C4506gi.b().P * 20), AbstractC2904ai3.n(c7639sQ), c7639sQ, (i5 & 14) | 12583296 | (i5 & 112), 12779520, 0, 884600);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
            AbstractC3248c11.a(AbstractC5952m63.i(z ? R.string.shell_common_checking : R.string.shell_conn_connect, c7639sQ), fr, d.d(c2527Yh1, 1.0f), null, !z && (AbstractC8011tn2.o(str2) ^ true), 0L, c7639sQ, ((i >> 24) & 112) | 384, 40);
            z4 = false;
        } else {
            str4 = str6;
            z4 = z3;
        }
        c7639sQ.r(z4);
        c7639sQ.b0(2013530888);
        EnumC4567gx enumC4567gx = EnumC4567gx.P;
        int i6 = i2;
        if (i6 != 3) {
            C7750sp1 c7750sp3 = c7750sp1;
            if (c7750sp3 != null) {
                z5 = true;
                if (!(!AbstractC8011tn2.o(c7750sp3.a))) {
                }
            } else {
                z5 = true;
            }
            if (i6 != 3 && (str4 == null || !(list.isEmpty() ^ z5))) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
                AbstractC2904ai3.a(AbstractC5952m63.j(R.string.shell_conn_not_registered, new Object[]{str3}, c7639sQ), null, enumC4567gx, c7639sQ, 384, 2);
            }
        }
        c7639sQ.r(false);
        if (str != null) {
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
            AbstractC2904ai3.a(str, null, enumC4567gx, c7639sQ, 384, 2);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new NR(c8715wR, z, c4698hR, str, str2, interfaceC0139Bi0, d1, cr, c3430ch, fr, i);
        }
    }

    public static void r(Object obj, String str, String str2) {
        if (Log.isLoggable("TRuntime.".concat(str), 3)) {
            String.format(str2, obj);
        }
    }

    public static String s(String str) {
        return "TRuntime.".concat(str);
    }

    public static final String t(long j, C7639sQ c7639sQ) {
        String strE;
        int i;
        int i2;
        c7639sQ.b0(-1118676053);
        c7639sQ.b0(410572192);
        if (j <= 0) {
            String strI = AbstractC5952m63.i(R.string.shell_conn_never, c7639sQ);
            c7639sQ.r(false);
            c7639sQ.r(false);
            return strI;
        }
        c7639sQ.r(false);
        long jCurrentTimeMillis = (System.currentTimeMillis() - j) / 86400000;
        if (jCurrentTimeMillis > 0) {
            if (jCurrentTimeMillis == 1) {
                i = 410579535;
                i2 = R.string.shell_conn_yesterday;
            } else if (jCurrentTimeMillis < 30) {
                c7639sQ.b0(410581748);
                strE = AbstractC5952m63.h(R.plurals.shell_conn_days_ago, (int) jCurrentTimeMillis, new Object[]{String.valueOf(jCurrentTimeMillis)}, c7639sQ);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(410586514);
                c7639sQ.r(false);
                strE = NK.e(j, new SimpleDateFormat("d MMM yyyy", Locale.getDefault()));
            }
            c7639sQ.r(false);
            return strE;
        }
        i = 410577483;
        i2 = R.string.shell_conn_today;
        strE = PU1.c(c7639sQ, i, i2, c7639sQ, false);
        c7639sQ.r(false);
        return strE;
    }
}

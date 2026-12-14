package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.SystemClock;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.nio.BufferUnderflowException;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: n83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6230n83 {
    public static final void a(C1396Nk2 c1396Nk2, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC6123mk1 interfaceC6123mk1;
        c7639sQ.d0(-853161363);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c1396Nk2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-1983135164);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = Long.valueOf(SystemClock.uptimeMillis());
                c7639sQ.l0(objQ);
            }
            long jLongValue = ((Number) objQ).longValue();
            c7639sQ.r(false);
            c7639sQ.b0(-1983132940);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ2;
            c7639sQ.r(false);
            Object objO = T03.o(interfaceC0035Ai0, c7639sQ);
            UG2 ug2 = UG2.a;
            A03.e(c7639sQ, new C4821ht1(c1396Nk2, context, null), ug2);
            C6956pr2 c6956pr2N = AbstractC4624h83.n(4, EnumC9374yt1.HOME_HELLO, null, false, c7639sQ, 438, 8);
            float f = ((Boolean) interfaceC6123mk2.getValue()).booleanValue() ? 0.0f : 1.0f;
            RF2 rf2H = Ea3.h(700, 0, null, 6);
            c7639sQ.b0(-1983116081);
            boolean zG = c7639sQ.g(objO);
            Object objQ3 = c7639sQ.Q();
            if (zG || objQ3 == c6536oI) {
                interfaceC6123mk1 = interfaceC6123mk2;
                objQ3 = new C5891lt1(0, interfaceC6123mk1, objO);
                c7639sQ.l0(objQ3);
            } else {
                interfaceC6123mk1 = interfaceC6123mk2;
            }
            c7639sQ.r(false);
            InterfaceC2232Vl2 interfaceC2232Vl2B = AbstractC3143bd.b(f, rf2H, "homeEntry", (InterfaceC0139Bi0) objQ3, c7639sQ, 3120, 4);
            Boolean boolValueOf = Boolean.valueOf(z);
            c7639sQ.b0(-1983104754);
            boolean z2 = (i3 & 112) == 32;
            EnumC9374yt1 enumC9374yt1 = (EnumC9374yt1) c6956pr2N.P;
            boolean zG2 = c7639sQ.g(enumC9374yt1) | z2;
            UU1 uu1 = (UU1) c6956pr2N.Q;
            boolean zG3 = zG2 | c7639sQ.g(uu1);
            Object objQ4 = c7639sQ.Q();
            if (zG3 || objQ4 == c6536oI) {
                objQ4 = new C5087it1(z, enumC9374yt1, jLongValue, uu1, interfaceC6123mk1, null);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            A03.g(boolValueOf, uu1, enumC9374yt1, (InterfaceC0555Fi0) objQ4, c7639sQ);
            c7639sQ.b0(-1983087125);
            Object objQ5 = c7639sQ.Q();
            if (objQ5 == c6536oI) {
                objQ5 = new C5355jt1(interfaceC6123mk1, null);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, ug2);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            FillElement fillElement = d.c;
            c7639sQ.b0(-1983082744);
            boolean zG4 = c7639sQ.g(interfaceC2232Vl2B);
            Object objQ6 = c7639sQ.Q();
            if (zG4 || objQ6 == c6536oI) {
                objQ6 = new C8731wV(interfaceC2232Vl2B, 3);
                c7639sQ.l0(objQ6);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1A = a.a(fillElement, (InterfaceC0139Bi0) objQ6);
            c7639sQ.b0(-1983080957);
            Object objQ7 = c7639sQ.Q();
            if (objQ7 == c6536oI) {
                objQ7 = new C5623kt1(interfaceC6123mk1, null);
                c7639sQ.l0(objQ7);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC2456Xp2.a(interfaceC3170bi1A, ug2, (InterfaceC0555Fi0) objQ7);
            C1413Np c1413Np = C8289uq0.S;
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A2);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
            boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            AbstractC3538d53.c(c1396Nk2, null, c7639sQ, i3 & 14);
            InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(d.d(d.q(c2527Yh1, AbstractC7231qt1.b), 1.0f), AbstractC7231qt1.a, 0.0f, 2);
            InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            if (!z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            AbstractC5016ic3.b(AbstractC5952m63.i(AbstractC4624h83.m((EnumC9374yt1) c6956pr2N.P), c7639sQ), (UU1) c6956pr2N.Q, ZA2.b(AbstractC7766st1.n, 0L, 0L, null, null, null, null, 0L, null, 3, 0L, null, null, 16744447), null, false, false, true, c7639sQ, 1572864, 56);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(c1396Nk2, z, interfaceC0035Ai0, i, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ef  */
    public static final void b(C1396Nk2 c1396Nk2, S72 s72, boolean z, C1833Rq c1833Rq, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        Object obj;
        boolean z2;
        Z82 z82;
        Z82 z83;
        List listI;
        boolean z3;
        int i2 = 1;
        c7639sQ.d0(-673824338);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-2027990548);
        Object objQ = c7639sQ.Q();
        Object obj2 = C6300nQ.a;
        if (objQ == obj2) {
            C2544Yl2 c2544Yl2 = C9106xt1.a;
            C9106xt1.c(context);
            c7639sQ.l0(UG2.a);
        }
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C9106xt1.e, c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1B2 = T03.b(C9106xt1.f, c7639sQ);
        Boolean bool = (Boolean) interfaceC6123mk1B2.getValue();
        bool.getClass();
        c7639sQ.b0(-2027984483);
        int i3 = i & 14;
        int i4 = i3 ^ 6;
        boolean zG = ((i4 > 4 && c7639sQ.g(c1396Nk2)) || (i & 6) == 4) | c7639sQ.g(interfaceC6123mk1B2);
        Object objQ2 = c7639sQ.Q();
        if (zG || objQ2 == obj2) {
            objQ2 = new C6159mt1(c1396Nk2, interfaceC6123mk1B2, null);
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, bool);
        Object[] objArr = new Object[0];
        c7639sQ.b0(-2027976449);
        boolean z4 = (((i & 896) ^ 384) > 256 && c7639sQ.h(z)) || (i & 384) == 256;
        Object objQ3 = c7639sQ.Q();
        if (z4 || objQ3 == obj2) {
            objQ3 = new C3397ca1(z, i2);
            c7639sQ.l0(objQ3);
        }
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(objArr, null, (InterfaceC0035Ai0) objQ3, c7639sQ, 8, 6);
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, EZ0.n0, c7639sQ, 3080, 6);
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, EZ0.m0, c7639sQ, 3080, 6);
        boolean z5 = !c(interfaceC6123mk1) || ((Boolean) interfaceC6123mk2.getValue()).booleanValue();
        Boolean bool2 = (Boolean) interfaceC6123mk1.getValue();
        bool2.getClass();
        Boolean bool3 = (Boolean) interfaceC6123mk2.getValue();
        bool3.getClass();
        c7639sQ.b0(-2027966024);
        boolean zG2 = c7639sQ.g(interfaceC6123mk1) | c7639sQ.g(interfaceC6123mk2) | ((i4 > 4 && c7639sQ.g(c1396Nk2)) || (i & 6) == 4);
        Object objQ4 = c7639sQ.Q();
        if (zG2 || objQ4 == obj2) {
            objQ4 = new C6427nt1(c1396Nk2, interfaceC6123mk1, interfaceC6123mk2, null);
            c7639sQ.l0(objQ4);
        }
        c7639sQ.r(false);
        A03.f(bool2, bool3, (InterfaceC0555Fi0) objQ4, c7639sQ);
        c7639sQ.b0(-2027946530);
        Object objQ5 = c7639sQ.Q();
        if (objQ5 == obj2) {
            objQ5 = new boolean[1];
            c7639sQ.l0(objQ5);
        }
        boolean[] zArr = (boolean[]) objQ5;
        c7639sQ.r(false);
        c7639sQ.b0(-2027944978);
        boolean zG3 = c7639sQ.g(context);
        Object objQ6 = c7639sQ.Q();
        if (zG3 || objQ6 == obj2) {
            Object baseContext = context;
            while (true) {
                if (!(baseContext instanceof Activity)) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        obj = null;
                        break;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                } else {
                    obj = (Activity) baseContext;
                    break;
                }
            }
            c7639sQ.l0(obj);
            objQ6 = obj;
        }
        c7639sQ.r(false);
        InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
        A03.a(interfaceC6289nN0, new C7081qK0(interfaceC6289nN0, (Activity) objQ6, zArr, 16), c7639sQ);
        c7639sQ.b0(-2027926031);
        Object objQ7 = c7639sQ.Q();
        if (objQ7 == obj2) {
            S72 s72D = S72.g.d(context.getApplicationContext());
            try {
                if (s72D.s()) {
                    z3 = true;
                } else {
                    z3 = true;
                    if (!(!AbstractC8011tn2.o(s72D.f()))) {
                        z2 = false;
                    }
                    z82 = Z82.Q;
                    z83 = Z82.P;
                    if (z2) {
                        listI = AbstractC6820pM.i(z83, z82);
                    } else {
                        listI = AbstractC6820pM.i(Z82.O, z83, z82);
                    }
                    objQ7 = Integer.valueOf(listI.size());
                    c7639sQ.l0(objQ7);
                }
                z2 = z3;
            } catch (Exception unused) {
            }
            z82 = Z82.Q;
            z83 = Z82.P;
            if (z2) {
                listI = AbstractC6820pM.i(z83, z82);
            } else {
                listI = AbstractC6820pM.i(Z82.O, z83, z82);
            }
            objQ7 = Integer.valueOf(listI.size());
            c7639sQ.l0(objQ7);
        }
        int iIntValue = ((Number) objQ7).intValue();
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk1O = T03.o(c1833Rq, c7639sQ);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        FillElement fillElement = d.c;
        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
        int i5 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, fillElement);
        InterfaceC5228jQ.g.getClass();
        InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(interfaceC0035Ai1);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
            AbstractC6494o8.n(i5, c7639sQ, i5, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        b bVar = b.a;
        AbstractC3538d53.c(c1396Nk2, null, c7639sQ, i3);
        androidx.compose.animation.a.c(z5, null, AbstractC3545d70.a(Ea3.h(1300, 0, null, 6), 2), AbstractC3545d70.b(Ea3.h(650, 0, null, 6), 2), null, ZF2.m(1826336780, c7639sQ, new C6780pC(s72, z, c1396Nk2, zArr, interfaceC0035Ai0, interfaceC6123mk1)), c7639sQ, 200064, 18);
        androidx.compose.animation.a.c(((Boolean) interfaceC6123mk1.getValue()).booleanValue(), null, AbstractC3545d70.a(Ea3.h(0, 0, null, 6), 2), AbstractC3545d70.b(Ea3.h(500, 0, null, 6), 2), null, ZF2.m(-478154813, c7639sQ, new C5309ji0(c1396Nk2, interfaceC6123mk3, interfaceC6123mk2, interfaceC6123mk1, interfaceC6123mk1O, iIntValue, interfaceC6123mk1B)), c7639sQ, 200064, 18);
        boolean z6 = ((Boolean) interfaceC6123mk1B.getValue()).booleanValue() || (((Boolean) interfaceC6123mk1.getValue()).booleanValue() && ((Boolean) interfaceC6123mk3.getValue()).booleanValue());
        C1591Ph1 c1591Ph1 = new C1591Ph1(context, interfaceC6123mk1B, interfaceC6123mk1, interfaceC6123mk3, 4);
        InterfaceC3170bi1 interfaceC3170bi1B = bVar.b(c2527Yh1, C8289uq0.Q);
        WeakHashMap weakHashMap = C7930tV2.v;
        AbstractC4624h83.i(0, c7639sQ, c1591Ph1, androidx.compose.foundation.layout.a.m(AbstractC8198uV2.a(interfaceC3170bi1B, new C8700wN0(UF0.o(c7639sQ).k, 16 | Eg3.f)), AbstractC7231qt1.j), z6);
        c7639sQ.r(true);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1317Mr(c1396Nk2, s72, z, c1833Rq, interfaceC0035Ai0, i);
        }
    }

    public static final boolean c(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    public static AbstractC6168mv2 d(C0584Fp1 c0584Fp1, C3758dv2 c3758dv2, C5632kv2 c5632kv2) {
        P73 p73 = c3758dv2.b;
        boolean z = p73 instanceof C0185Bt2;
        long j = c3758dv2.c;
        if (z) {
            return new C5632kv2(c0584Fp1, c5632kv2 != null ? c5632kv2.b : j + 80000, ((C0185Bt2) p73).d || (c5632kv2 != null && c5632kv2.c), 0);
        }
        if (p73 instanceof C9643zt2) {
            return new C4562gv2(new C8567vs2(((C9643zt2) p73).b), 0, c0584Fp1.b);
        }
        if (AbstractC2894ag3.b(p73, C9375yt2.b)) {
            return new C4562gv2(C5888ls2.b, 0, c0584Fp1.b);
        }
        if (AbstractC2894ag3.b(p73, C0289Ct2.b)) {
            return new C4562gv2(C9639zs2.b, 0, c0584Fp1.b);
        }
        if (p73 instanceof C0081At2) {
            return c5632kv2 != null ? C5632kv2.d(c5632kv2, 0L, 1, 7) : new C5900lv2(c0584Fp1, j, 1);
        }
        throw new C6288nN();
    }

    public static int e(AbstractC6168mv2 abstractC6168mv2) {
        if (abstractC6168mv2 instanceof C5096iv2) {
            return ((C5096iv2) abstractC6168mv2).a;
        }
        if (abstractC6168mv2 instanceof C5900lv2) {
            return ((C5900lv2) abstractC6168mv2).a.b;
        }
        if (abstractC6168mv2 instanceof C5632kv2) {
            return ((C5632kv2) abstractC6168mv2).a.b;
        }
        if (abstractC6168mv2 instanceof C4026ev2) {
            return ((C4026ev2) abstractC6168mv2).a.b;
        }
        if (abstractC6168mv2 instanceof C5364jv2) {
            return ((C5364jv2) abstractC6168mv2).b;
        }
        if (abstractC6168mv2 instanceof C4294fv2) {
            return ((C4294fv2) abstractC6168mv2).a;
        }
        if (abstractC6168mv2 instanceof C4562gv2) {
            return ((C4562gv2) abstractC6168mv2).c;
        }
        if (abstractC6168mv2.equals(C4830hv2.a)) {
            return 0;
        }
        throw new C6288nN();
    }

    public static boolean f(O2 o2) {
        Boolean bool;
        try {
            bool = (Boolean) o2.g(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        } catch (BufferUnderflowException unused) {
            if (DZ.a.d(C5023ie0.class) != null) {
                String.format("Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: %s, Model: %s, API Level: %d].", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT));
            } else {
                String.format("Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, API Level: %d].\nFlash is not available.", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT));
            }
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static C4562gv2 g(R73 r73, C0584Fp1 c0584Fp1) {
        if (r73 instanceof C0497Et2) {
            return new C4562gv2(new C8567vs2(((C0497Et2) r73).a), 0, c0584Fp1.b);
        }
        if (r73.equals(C0393Dt2.a)) {
            return new C4562gv2(C5888ls2.b, 0, c0584Fp1.b);
        }
        return null;
    }
}

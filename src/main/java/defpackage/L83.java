package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.scheduled.TaskWakeActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class L83 {
    public static final void a(int i, C7639sQ c7639sQ, boolean z) {
        int i2;
        C6986pz0 c6986pz0D;
        int i3;
        int i4;
        long j;
        int i5 = 0;
        c7639sQ.d0(-764594386);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (z) {
                C6986pz0 c6986pz0B = AbstractC4242fi3.a;
                if (c6986pz0B == null) {
                    C6450nz0 c6450nz0 = new C6450nz0("Rounded.LockOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i6 = ZJ2.a;
                    C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                    C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(12.0f, 13.0f);
                    c0724Gy1C.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    c0724Gy1C.k(0.9f, 2.0f, 2.0f, 2.0f);
                    c0724Gy1C.k(2.0f, -0.9f, 2.0f, -2.0f);
                    c0724Gy1C.k(-0.9f, -2.0f, -2.0f, -2.0f);
                    c0724Gy1C.b();
                    c0724Gy1C.i(18.0f, 8.0f);
                    c0724Gy1C.f(-1.0f);
                    c0724Gy1C.g(17.0f, 6.0f);
                    c0724Gy1C.d(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
                    c0724Gy1C.d(-2.28f, 0.0f, -4.27f, 1.54f, -4.84f, 3.75f);
                    c0724Gy1C.d(-0.14f, 0.54f, 0.18f, 1.08f, 0.72f, 1.22f);
                    c0724Gy1C.d(0.53f, 0.14f, 1.08f, -0.18f, 1.22f, -0.72f);
                    c0724Gy1C.c(9.44f, 3.93f, 10.63f, 3.0f, 12.0f, 3.0f);
                    c0724Gy1C.d(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
                    c0724Gy1C.m(2.0f);
                    c0724Gy1C.g(6.0f, 8.0f);
                    c0724Gy1C.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    c0724Gy1C.m(10.0f);
                    c0724Gy1C.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    c0724Gy1C.f(12.0f);
                    c0724Gy1C.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    c0724Gy1C.g(20.0f, 10.0f);
                    c0724Gy1C.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    c0724Gy1C.b();
                    c0724Gy1C.i(18.0f, 19.0f);
                    c0724Gy1C.d(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                    c0724Gy1C.g(7.0f, 20.0f);
                    c0724Gy1C.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                    c0724Gy1C.m(-8.0f);
                    c0724Gy1C.d(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                    c0724Gy1C.f(10.0f);
                    c0724Gy1C.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                    c0724Gy1C.m(8.0f);
                    c0724Gy1C.b();
                    C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c6986pz0B = c6450nz0.b();
                    AbstractC4242fi3.a = c6986pz0B;
                }
                c6986pz0D = c6986pz0B;
            } else {
                c6986pz0D = AbstractC3707di3.d();
            }
            if (z) {
                i3 = -1853508424;
                i4 = R.string.settings_core_unlocked;
            } else {
                i3 = -1853506730;
                i4 = R.string.settings_core_locked;
            }
            String strC = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
            if (z) {
                C4506gi.a.a();
                j = C4506gi.c().k;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().q;
            }
            AbstractC3760dw0.a(c6986pz0D, strC, a.q(d.l(C2527Yh1.b, 20), 0.0f, 0.0f, 4, 0.0f, 11), j, c7639sQ, 384, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3(i, i5, z);
        }
    }

    public static final void b(S72 s72, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-595441074);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(-1666764402);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(-1666762631, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(EnumC0400Dv1.T, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-1666760519, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(EnumC1543Ov1.T, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(-1666758410, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h(C3752du0.e, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(-1666755444, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = AbstractC7896tN0.f(190, h53, c7639sQ);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(-1666753550, c7639sQ, false);
        if (objI5 == c6536oI) {
            objI5 = AbstractC7896tN0.f(190, h53, c7639sQ);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
        Object objI6 = AbstractC9355yo2.i(-1666750578, c7639sQ, false);
        if (objI6 == c6536oI) {
            objI6 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI6);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
        Object objI7 = AbstractC9355yo2.i(-1666748693, c7639sQ, false);
        if (objI7 == c6536oI) {
            objI7 = T03.h("", h53);
            c7639sQ.l0(objI7);
        }
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI7;
        Object objI8 = AbstractC9355yo2.i(-1666746834, c7639sQ, false);
        if (objI8 == c6536oI) {
            objI8 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI8);
        }
        InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI8;
        Object objI9 = AbstractC9355yo2.i(-1666744850, c7639sQ, false);
        if (objI9 == c6536oI) {
            objI9 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI9);
        }
        InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI9;
        Object objI10 = AbstractC9355yo2.i(-1666742965, c7639sQ, false);
        if (objI10 == c6536oI) {
            objI10 = T03.h("", h53);
            c7639sQ.l0(objI10);
        }
        InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI10;
        Object objI11 = AbstractC9355yo2.i(-1666741233, c7639sQ, false);
        if (objI11 == c6536oI) {
            objI11 = T03.h("maya", h53);
            c7639sQ.l0(objI11);
        }
        InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) objI11;
        Object objI12 = AbstractC9355yo2.i(-1666739282, c7639sQ, false);
        if (objI12 == c6536oI) {
            objI12 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI12);
        }
        InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) objI12;
        Object objI13 = AbstractC9355yo2.i(-1666737266, c7639sQ, false);
        if (objI13 == c6536oI) {
            objI13 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI13);
        }
        InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) objI13;
        Object objI14 = AbstractC9355yo2.i(-1666735411, c7639sQ, false);
        if (objI14 == c6536oI) {
            objI14 = T03.h(Boolean.TRUE, h53);
            c7639sQ.l0(objI14);
        }
        InterfaceC6123mk1 interfaceC6123mk15 = (InterfaceC6123mk1) objI14;
        Object objI15 = AbstractC9355yo2.i(-1666733618, c7639sQ, false);
        if (objI15 == c6536oI) {
            objI15 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI15);
        }
        InterfaceC6123mk1 interfaceC6123mk16 = (InterfaceC6123mk1) objI15;
        Object objI16 = AbstractC9355yo2.i(-1666723445, c7639sQ, false);
        if (objI16 == c6536oI) {
            objI16 = T03.h(Q50.O, h53);
            c7639sQ.l0(objI16);
        }
        InterfaceC6123mk1 interfaceC6123mk17 = (InterfaceC6123mk1) objI16;
        c7639sQ.r(false);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-1666719606);
        Object objQ3 = c7639sQ.Q();
        if (objQ3 == c6536oI) {
            objQ3 = Boolean.valueOf(AbstractC6384ni3.d(context));
            c7639sQ.l0(objQ3);
        }
        boolean zBooleanValue = ((Boolean) objQ3).booleanValue();
        c7639sQ.r(false);
        c7639sQ.b0(-1666708995);
        Object objQ4 = c7639sQ.Q();
        if (objQ4 == c6536oI) {
            objQ4 = T03.h(Ke3.b(context), h53);
            c7639sQ.l0(objQ4);
        }
        InterfaceC6123mk1 interfaceC6123mk18 = (InterfaceC6123mk1) objQ4;
        Object objI17 = AbstractC9355yo2.i(-1666700750, c7639sQ, false);
        if (objI17 == c6536oI) {
            objI17 = AbstractC1329Mu.b(AbstractC3434ch3.a, h53, c7639sQ);
        }
        InterfaceC6123mk1 interfaceC6123mk19 = (InterfaceC6123mk1) objI17;
        Object objI18 = AbstractC9355yo2.i(-1666694950, c7639sQ, false);
        if (objI18 == c6536oI) {
            C2215Vh1 c2215Vh1 = C2215Vh1.a;
            objI18 = AbstractC1329Mu.b(C2215Vh1.b >= 2, h53, c7639sQ);
        }
        c7639sQ.r(false);
        A03.e(c7639sQ, new D3(s72, context, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk14, interfaceC6123mk15, interfaceC6123mk8, interfaceC6123mk9, interfaceC6123mk10, interfaceC6123mk11, interfaceC6123mk12, interfaceC6123mk13, interfaceC6123mk17, interfaceC6123mk1, null), UG2.a);
        A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-646581608, c7639sQ, new C3529d4(zBooleanValue, interfaceC6123mk1, interfaceC6123mk17, interfaceC6123mk7, context, (C3639dU) wu, interfaceC6123mk14, s72, interfaceC6123mk16, interfaceC6123mk18, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk15, interfaceC6123mk19, (InterfaceC6123mk1) objI18, interfaceC6123mk11, interfaceC6123mk12, interfaceC6123mk13, interfaceC6123mk10, interfaceC6123mk6, interfaceC6123mk9, interfaceC6123mk8)), c7639sQ, 196608, 31);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3796e4(s72, i, 0);
        }
    }

    public static final void c(S72 s72, XZ0 xz0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(469390504);
        A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-1115966050, c7639sQ, new C4064f4(0, s72, xz0)), c7639sQ, 196608, 31);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4332g4(s72, xz0, i, 0);
        }
    }

    public static final void d(S72 s72, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(948391985);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(1666545429);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(1666547284, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Boolean.TRUE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(1666549012, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(Boolean.TRUE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(1666550772, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h(Boolean.TRUE, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(1666552661, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(1666554369, c7639sQ, false);
        if (objI5 == c6536oI) {
            objI5 = T03.h(Boolean.TRUE, h53);
            c7639sQ.l0(objI5);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
        Object objI6 = AbstractC9355yo2.i(1666557588, c7639sQ, false);
        if (objI6 == c6536oI) {
            objI6 = T03.h(Boolean.TRUE, h53);
            c7639sQ.l0(objI6);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
        c7639sQ.r(false);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        A03.e(c7639sQ, new C4600h4(s72, context, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk1, null), UG2.a);
        A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(1639478951, c7639sQ, new C7798t1(interfaceC6123mk1, interfaceC6123mk2, (C3639dU) wu, context, interfaceC6123mk3, interfaceC6123mk5, interfaceC6123mk4, interfaceC6123mk6, interfaceC6123mk7)), c7639sQ, 196608, 31);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3796e4(s72, i, 1);
        }
    }

    public static final void e(C3724dn c3724dn, boolean z, C7639sQ c7639sQ, int i) {
        long j;
        C7639sQ c7639sQ2;
        boolean z2;
        c7639sQ.d0(-530444999);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        String str = c3724dn.a;
        c7639sQ.b0(-386148124);
        boolean zG = c7639sQ.g(str);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = T03.h(null, H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        c7639sQ.r(false);
        A03.e(c7639sQ, new G4(c3724dn, null, interfaceC6123mk1, context), c3724dn.a);
        if (z) {
            C4506gi.a.a();
            j = C4506gi.c().k;
        } else {
            C4506gi.a.a();
            j = C4506gi.c().j;
        }
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        float f = 44;
        InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f);
        QW1 qw1 = RW1.a;
        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1L, qw1);
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(z ? 2 : 1, j, androidx.compose.foundation.a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a), qw1);
        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        C6613ob c6613ob = (C6613ob) interfaceC6123mk1.getValue();
        if (c6613ob != null) {
            c7639sQ.b0(-1711892749);
            AbstractC5030if3.b(c6613ob, null, AbstractC7183qh3.a(d.l(c2527Yh1, f), qw1), C6044mT.a, c7639sQ, 24632, 232);
            c7639sQ.r(false);
            z2 = true;
            c7639sQ2 = c7639sQ;
        } else {
            c7639sQ.b0(-1711656002);
            String upperCase = AbstractC0094Ax.g(c3724dn.c, 1).toUpperCase(Locale.ROOT);
            ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(upperCase, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            c7639sQ2 = c7639sQ;
            c7639sQ2.r(false);
            z2 = true;
        }
        c7639sQ2.r(z2);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new H4(c3724dn, z, i, 0);
        }
    }

    public static final void f(XZ0 xz0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1101892246);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(xz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(731430068, c7639sQ, new I4(xz0, interfaceC0035Ai0, 0)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8076u3(xz0, interfaceC0035Ai0, i, 2);
        }
    }

    public static final void g(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        long jB;
        long j;
        int i3;
        c7639sQ.d0(819475614);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            i3 = 0;
        } else {
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            QW1 qw1B = RW1.b(C4506gi.b().P * 18);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 12;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(a.o(d.d(c2527Yh1, 1.0f), f, 0.0f, 2), qw1B);
            if (z) {
                c4506gi.a();
                jB = C8427vM.b(0.1f, C4506gi.c().k);
            } else {
                c4506gi.a();
                jB = C4506gi.c().i;
            }
            GD0 gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, jB, gd0);
            float f2 = z ? 2 : 1;
            if (z) {
                c4506gi.a();
                j = C4506gi.c().k;
            } else {
                c4506gi.a();
                j = C4506gi.c().j;
            }
            InterfaceC3170bi1 interfaceC3170bi1B2 = C4401gJ2.b(f2, j, interfaceC3170bi1B, qw1B);
            c7639sQ.b0(187813296);
            boolean z2 = (i2 & 112) == 32;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new K4(0, interfaceC0035Ai0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(interfaceC3170bi1B2, false, null, null, (InterfaceC0035Ai0) objQ, 7), f, 10);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 44);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(interfaceC3170bi1L, RW1.b(C4506gi.b().P * 14));
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B3 = androidx.compose.foundation.a.b(interfaceC3170bi1A2, C8427vM.b(0.16f, C4506gi.c().k), gd0);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B3);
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
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C6986pz0 c6986pz0B = AbstractC5421k73.b;
            if (c6986pz0B == null) {
                C6450nz0 c6450nz0 = new C6450nz0("Rounded.Sync", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i6 = ZJ2.a;
                C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                C0724Gy1 c0724Gy1G = AbstractC3708dj.g(12.0f, 4.0f, 12.0f, 2.21f);
                c0724Gy1G.d(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
                c0724Gy1G.h(-2.8f, 2.79f);
                c0724Gy1G.d(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
                c0724Gy1G.h(2.79f, 2.79f);
                c0724Gy1G.d(0.32f, 0.31f, 0.86f, 0.09f, 0.86f, -0.36f);
                c0724Gy1G.g(12.0f, 6.0f);
                c0724Gy1G.d(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
                c0724Gy1G.d(0.0f, 0.79f, -0.15f, 1.56f, -0.44f, 2.25f);
                c0724Gy1G.d(-0.15f, 0.36f, -0.04f, 0.77f, 0.23f, 1.04f);
                c0724Gy1G.d(0.51f, 0.51f, 1.37f, 0.33f, 1.64f, -0.34f);
                c0724Gy1G.d(0.37f, -0.91f, 0.57f, -1.91f, 0.57f, -2.95f);
                c0724Gy1G.d(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
                c0724Gy1G.b();
                c0724Gy1G.i(12.0f, 18.0f);
                c0724Gy1G.d(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
                c0724Gy1G.d(0.0f, -0.79f, 0.15f, -1.56f, 0.44f, -2.25f);
                c0724Gy1G.d(0.15f, -0.36f, 0.04f, -0.77f, -0.23f, -1.04f);
                c0724Gy1G.d(-0.51f, -0.51f, -1.37f, -0.33f, -1.64f, 0.34f);
                c0724Gy1G.c(4.2f, 9.96f, 4.0f, 10.96f, 4.0f, 12.0f);
                c0724Gy1G.d(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
                c0724Gy1G.m(1.79f);
                c0724Gy1G.d(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
                c0724Gy1G.h(2.79f, -2.79f);
                c0724Gy1G.d(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
                c0724Gy1G.h(-2.79f, -2.79f);
                c0724Gy1G.d(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
                c0724Gy1G.g(12.0f, 18.0f);
                c0724Gy1G.b();
                C6450nz0.a(c6450nz0, c0724Gy1G.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c6986pz0B = c6450nz0.b();
                AbstractC5421k73.b = c6986pz0B;
            }
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0B, null, d.l(c2527Yh1, 24), C4506gi.c().k, c7639sQ, 432, 0);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i7 = c7639sQ.P;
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
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            String strI = AbstractC5952m63.i(R.string.settings_core_adv_follow_title, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2B0, c7639sQ, 0, 3120, 55290);
            String strI2 = AbstractC5952m63.i(R.string.settings_core_adv_follow_sub, c7639sQ);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, za2B1, c7639sQ, 0, 3120, 55290);
            c7639sQ.r(true);
            c7639sQ.b0(2130814614);
            if (z) {
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 8));
                C6986pz0 c6986pz0N = AbstractC6726p03.n();
                String strI3 = AbstractC5952m63.i(R.string.settings_core_selected, c7639sQ);
                c4506gi.a();
                AbstractC3760dw0.a(c6986pz0N, strI3, d.l(c2527Yh1, 22), C4506gi.c().k, c7639sQ, 384, 0);
            }
            i3 = 0;
            c7639sQ.r(false);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new L4(z, interfaceC0035Ai0, i, i3);
        }
    }

    public static final void h(XZ0 xz0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(843712574);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(xz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-1732751648);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                boolean z = true;
                try {
                    z = context.getApplicationContext().getSharedPreferences("maya_lock", 0).getBoolean("auto_unlock", true);
                } catch (Exception unused) {
                }
                objQ = T03.h(Boolean.valueOf(z), H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(-1732749043, c7639sQ, false);
            if (objI == c6536oI) {
                objI = Boolean.valueOf(C4309fz1.a.h(context));
                c7639sQ.l0(objI);
            }
            boolean zBooleanValue = ((Boolean) objI).booleanValue();
            c7639sQ.r(false);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-1750334284, c7639sQ, new N4(zBooleanValue, xz0, interfaceC6123mk1, context)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 0, xz0);
        }
    }

    public static final void i(S72 s72, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-2118740457);
        A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(378227981, c7639sQ, new P4(s72, 0)), c7639sQ, 196608, 31);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3796e4(s72, i, 2);
        }
    }

    public static final void j(S72 s72, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1998271003);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-950181023);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(-950179039, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-950177180, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h("normal", h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(-950175103, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(-950173186, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = T03.h("", h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
        c7639sQ.r(false);
        A03.e(c7639sQ, new Q4(s72, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk1, null), UG2.a);
        A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(351440741, c7639sQ, new X4(interfaceC6123mk1, interfaceC6123mk2, (C3639dU) wu, context, interfaceC6123mk3, s72, interfaceC6123mk4, interfaceC6123mk5)), c7639sQ, 196608, 31);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3796e4(s72, i, 3);
        }
    }

    public static final void k(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-1659799679);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.i(null, false, 0.0f, 0.0f, null, NN.b, c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:166:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:185:0x0598  */
    /* JADX WARN: Code duplicated, block: B:187:0x059f  */
    /* JADX WARN: Code duplicated, block: B:188:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:193:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:196:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:198:0x0609  */
    /* JADX WARN: Code duplicated, block: B:200:0x0610  */
    /* JADX WARN: Code duplicated, block: B:201:0x0614  */
    /* JADX WARN: Code duplicated, block: B:206:0x062f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0681  */
    /* JADX WARN: Code duplicated, block: B:210:0x068e  */
    /* JADX WARN: Code duplicated, block: B:212:0x0691  */
    /* JADX WARN: Code duplicated, block: B:214:0x0699  */
    /* JADX WARN: Code duplicated, block: B:215:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:218:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:219:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:221:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:223:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:224:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:227:0x070b  */
    /* JADX WARN: Code duplicated, block: B:233:0x0786  */
    /* JADX WARN: Code duplicated, block: B:235:0x078d  */
    /* JADX WARN: Code duplicated, block: B:236:0x0791  */
    /* JADX WARN: Code duplicated, block: B:241:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:244:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:246:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:249:0x07da  */
    /* JADX WARN: Code duplicated, block: B:250:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:252:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:254:0x0806  */
    /* JADX WARN: Code duplicated, block: B:255:0x080a  */
    /* JADX WARN: Code duplicated, block: B:257:0x080d  */
    /* JADX WARN: Code duplicated, block: B:259:0x081c  */
    /* JADX WARN: Code duplicated, block: B:264:0x082e  */
    /* JADX WARN: Code duplicated, block: B:266:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:268:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:270:0x0969  */
    /* JADX WARN: Code duplicated, block: B:272:0x096f  */
    /* JADX WARN: Code duplicated, block: B:273:0x09a3  */
    /* JADX WARN: Code duplicated, block: B:331:0x09dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x09d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x09cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x09c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x071a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0705 A[SYNTHETIC] */
    public static final void l(String str, String str2, boolean z, boolean z2, G3 g3, C7639sQ c7639sQ, int i) {
        C3724dn c3724dn;
        Object objSingletonList;
        GB2 gb2;
        C2527Yh1 c2527Yh1;
        boolean z3;
        boolean z4;
        String str3;
        boolean zB;
        GB2 gb3;
        boolean z5;
        float f;
        float f2;
        C4506gi c4506gi;
        boolean z6;
        C2527Yh1 c2527Yh2;
        GB2 gb4;
        boolean z7;
        String str4;
        C6536oI c6536oI;
        float f3;
        float f4;
        C1309Mp c1309Mp;
        C3118bX1 c3118bX1B;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        InterfaceC5041ii interfaceC5041ii;
        MP mp;
        MP mp2;
        MP mp3;
        MP mp4;
        C1206Lp c1206Lp;
        MM mmA;
        int i3;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        String strQ;
        ArrayList arrayList;
        InterfaceC9080xn interfaceC9080xn;
        C4506gi c4506gi2;
        C3118bX1 c3118bX1B2;
        int i4;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        MP mp5;
        boolean z8;
        int i5;
        float f5;
        float f6;
        boolean z9;
        InterfaceC9080xn interfaceC9080xn2;
        C8812wn c8812wn;
        int i6;
        String strC;
        GB2 gb5;
        String strC2;
        String str5 = str;
        boolean z10 = z2;
        c7639sQ.d0(715795533);
        int i7 = (i & 14) == 0 ? (c7639sQ.g(str5) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i7 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i7 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i7 |= c7639sQ.h(z10) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i7 |= c7639sQ.i(g3) ? 16384 : 8192;
        }
        if ((46811 & i7) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(-953143362);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == obj) {
                C2129Um c2129Um = C2129Um.a;
                objQ2 = T03.h(C2129Um.b, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(-953140334, c7639sQ, false);
            if (objI == obj) {
                objI = T03.h(R50.O, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-953137857, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-953135818, c7639sQ, false);
            if (objI3 == obj) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-953133069, c7639sQ, false);
            if (objI4 == obj) {
                objI4 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-953127355, c7639sQ, false);
            if (objI5 == obj) {
                objI5 = T03.h(null, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
            c7639sQ.r(false);
            GB2 gb2G = AbstractC5813lb3.g(c7639sQ);
            C7205qn c7205qn = C7205qn.a;
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C7205qn.d, c7639sQ);
            c7639sQ.b0(-953103319);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == obj) {
                objQ3 = T03.h(V50.O, h53);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objQ3;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C8617w4(null, interfaceC6123mk1, context), UG2.a);
            A03.g(Integer.valueOf(((Number) interfaceC6123mk5.getValue()).intValue()), (List) interfaceC6123mk1.getValue(), (Set) interfaceC6123mk1B.getValue(), new C9153y4(null, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk7, context), c7639sQ);
            C2129Um c2129Um2 = C2129Um.a;
            List list = (List) interfaceC6123mk1.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (AbstractC2894ag3.b(((C3724dn) obj2).b, str2)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                C3724dn c3724dn2 = (C3724dn) obj3;
                if (z || !c3724dn2.g) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : arrayList3) {
                if (!((C3724dn) obj4).h) {
                    arrayList4.add(obj4);
                }
            }
            List<C3724dn> listK0 = AbstractC6552oM.k0(arrayList4, B52.b(C3673dc.l0, C3673dc.m0));
            String str6 = (z10 && (c3724dn = (C3724dn) AbstractC6552oM.K(C2129Um.c((List) interfaceC6123mk1.getValue(), str5, str2, gb2G))) != null) ? c3724dn.a : null;
            Object obj5 = (List) interfaceC6123mk1.getValue();
            c7639sQ.b0(-953033951);
            boolean zG = ((i7 & 896) == 256) | c7639sQ.g(obj5) | ((i7 & 112) == 32);
            Object objQ4 = c7639sQ.Q();
            if (zG || objQ4 == obj) {
                C9402z00 c9402z00 = new C9402z00(Z42.k(Z42.f(new C0554Fi((List) interfaceC6123mk1.getValue(), 1), new F4(str2, 0, z)), G1.S).iterator());
                if (c9402z00.hasNext()) {
                    Object next = c9402z00.next();
                    if (c9402z00.hasNext()) {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(next);
                        while (c9402z00.hasNext()) {
                            arrayList5.add(c9402z00.next());
                        }
                        objQ4 = arrayList5;
                    } else {
                        objSingletonList = Collections.singletonList(next);
                    }
                    c7639sQ.l0(objQ4);
                } else {
                    objSingletonList = Q50.O;
                }
                objQ4 = objSingletonList;
                c7639sQ.l0(objQ4);
            }
            List list2 = (List) objQ4;
            c7639sQ.r(false);
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh3, 1.0f);
            C6536oI c6536oI2 = AbstractC8255ui.c;
            String str7 = str6;
            C1206Lp c1206Lp2 = C8289uq0.a0;
            MM mmA2 = KM.a(c6536oI2, c1206Lp2, c7639sQ, 0);
            int i8 = c7639sQ.P;
            AB1 ab1N4 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai2 = C4962iQ.b;
            InterfaceC5041ii interfaceC5041ii2 = c7639sQ.a;
            if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai2);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA2);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N4);
            MP mp6 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp6);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C4);
            String strI = AbstractC5952m63.i(R.string.settings_core_adv_char_header, c7639sQ);
            C6536oI c6536oI3 = C6536oI.Z;
            ZA2 za2P = C6536oI.P();
            C4506gi.a.a();
            GB2 gb6 = gb2G;
            InterfaceC5041ii interfaceC5041ii3 = interfaceC5041ii2;
            String str8 = str7;
            C1206Lp c1206Lp3 = c1206Lp2;
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
            float f7 = 8;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, f7));
            c7639sQ.b0(-467004074);
            if (z10) {
                if (listK0.isEmpty()) {
                    gb5 = gb6;
                    c7639sQ.b0(-466976507);
                    strC2 = AbstractC5813lb3.e(GB2.P, c7639sQ);
                    c7639sQ.r(false);
                } else {
                    Iterator it = listK0.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            gb5 = gb6;
                            if (q((C3724dn) it.next(), z10, gb5) == null) {
                                strC2 = PU1.c(c7639sQ, -466979027, R.string.settings_core_adv_char_free_note, c7639sQ, false);
                            } else {
                                gb6 = gb5;
                            }
                        } else {
                            gb5 = gb6;
                            c7639sQ.b0(-466976507);
                            strC2 = AbstractC5813lb3.e(GB2.P, c7639sQ);
                            c7639sQ.r(false);
                        }
                    }
                }
                String str9 = strC2;
                ZA2 za2M = c6536oI3.M();
                C4506gi.a.a();
                gb2 = gb5;
                DA2.b(str9, a.n(c2527Yh3, 12, 2), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2M, c7639sQ, 48, 0, 65528);
                c2527Yh1 = c2527Yh3;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
            } else {
                gb2 = gb6;
                c2527Yh1 = c2527Yh3;
            }
            c7639sQ.r(false);
            c7639sQ.b0(-466966795);
            if (listK0.isEmpty()) {
                String strI2 = AbstractC5952m63.i(R.string.settings_core_adv_char_none, c7639sQ);
                ZA2 za2M2 = c6536oI3.M();
                C4506gi.a.a();
                DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2M2, c7639sQ, 0, 0, 65530);
                z3 = false;
            } else {
                z3 = false;
            }
            c7639sQ.r(z3);
            c7639sQ.b0(-466903302);
            for (C3724dn c3724dn3 : listK0) {
                if (z10) {
                    str3 = str8;
                    zB = AbstractC2894ag3.b(c3724dn3.a, str3);
                } else {
                    str3 = str8;
                    if (AbstractC2894ag3.b(c3724dn3.a, str5)) {
                        zB = true;
                    } else {
                        if (AbstractC8011tn2.o(str)) {
                            C2129Um c2129Um3 = C2129Um.a;
                            if (AbstractC2894ag3.b(c3724dn3.a, C2129Um.c)) {
                                zB = true;
                            }
                        }
                        zB = z3;
                    }
                }
                boolean zB2 = AbstractC2894ag3.b(((Map) interfaceC6123mk2.getValue()).get(c3724dn3.a), Boolean.TRUE);
                String str10 = (String) interfaceC6123mk3.getValue();
                String str11 = c3724dn3.a;
                boolean zB3 = AbstractC2894ag3.b(str10, str11);
                boolean z11 = (zB3 || ((Set) interfaceC6123mk1B.getValue()).contains(str11)) ? true : z3;
                if (zB2 && !z11 && ((Set) interfaceC6123mk7.getValue()).contains(str11)) {
                    gb3 = gb2;
                    if (q(c3724dn3, z10, gb3) == null) {
                        f = 1.0f;
                        z5 = true;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, f);
                    f2 = 18;
                    c4506gi = C4506gi.a;
                    c4506gi.a();
                    z6 = !z11;
                    c2527Yh2 = c2527Yh1;
                    gb4 = gb3;
                    z7 = zB;
                    str4 = str3;
                    c6536oI = c6536oI3;
                    f3 = 10;
                    f4 = 12;
                    InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(AbstractC7183qh3.a(interfaceC3170bi1D2, RW1.b(C4506gi.b().P * f2)), z6, null, null, new C9421z4(c3724dn3, z2, gb3, g3, interfaceC6123mk6, interfaceC6123mk2, wu, interfaceC6123mk3, interfaceC6123mk1B, interfaceC6123mk4, context, interfaceC6123mk5), 6), f4, f3);
                    c1309Mp = C8289uq0.Y;
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                    i2 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                    InterfaceC5228jQ.g.getClass();
                    interfaceC0035Ai0 = C4962iQ.b;
                    interfaceC5041ii = interfaceC5041ii3;
                    if (interfaceC5041ii instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai0);
                    } else {
                        c7639sQ.o0();
                    }
                    mp = C4962iQ.f;
                    Ve3.g(c7639sQ, mp, c3118bX1B);
                    mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
                    }
                    mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    e(c3724dn3, z7, c7639sQ, 8);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f4));
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    c1206Lp = c1206Lp3;
                    mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 0);
                    i3 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                    if (interfaceC5041ii instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, mmA);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    ZA2 za2J = c6536oI.J();
                    c4506gi.a();
                    DA2.b(c3724dn3.c, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2J, c7639sQ, 0, 3120, 55290);
                    if (z5) {
                        strQ = PU1.c(c7639sQ, -1425670778, R.string.settings_core_adv_char_redo, c7639sQ, false);
                    } else if (z11) {
                        c7639sQ.b0(-1245857377);
                        if (zB3) {
                            interfaceC9080xn = (InterfaceC9080xn) interfaceC6123mk4.getValue();
                        } else {
                            interfaceC9080xn = null;
                        }
                        if (interfaceC9080xn instanceof C8544vn) {
                            c7639sQ.b0(-1425657608);
                            C8544vn c8544vn = (C8544vn) interfaceC9080xn;
                            strQ = AbstractC5952m63.j(R.string.settings_core_downloading_n_of_m, new Object[]{String.valueOf(c8544vn.a + 1), String.valueOf(c8544vn.b)}, c7639sQ);
                            c7639sQ.r(false);
                        } else {
                            strQ = PU1.c(c7639sQ, -1425653212, R.string.settings_core_downloading, c7639sQ, false);
                        }
                        c7639sQ.r(false);
                    } else {
                        strQ = c3724dn3.d;
                        if (zB2) {
                            c7639sQ.b0(-1425649699);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(-1425643739);
                            List listI = AbstractC6820pM.i(strQ, AbstractC5952m63.i(R.string.settings_core_adv_char_not_downloaded, c7639sQ));
                            arrayList = new ArrayList();
                            for (Object obj6 : listI) {
                                if (!AbstractC8011tn2.o((String) obj6)) {
                                    arrayList.add(obj6);
                                }
                            }
                            strQ = AbstractC6552oM.Q(arrayList, " · ", null, null, null, 62);
                            c7639sQ.r(false);
                        }
                    }
                    ZA2 za2M3 = c6536oI.M();
                    c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(strQ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, za2M3, c7639sQ, 0, 3120, 55290);
                    c7639sQ.r(true);
                    c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                    i4 = c7639sQ.P;
                    ab1N3 = c7639sQ.n();
                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                    InterfaceC5228jQ.g.getClass();
                    interfaceC0035Ai1 = C4962iQ.b;
                    if (interfaceC5041ii instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B2);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N3);
                    mp5 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ, i4, mp5);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C3);
                    z10 = z2;
                    if (q(c3724dn3, z10, gb4) == null) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    a(0, c7639sQ, z8);
                    AbstractC5813lb3.b(c3724dn3.f, null, c7639sQ, 0);
                    if (q(c3724dn3, z10, gb4) != null) {
                        c7639sQ.b0(-1244300402);
                        c7639sQ.r(false);
                        f6 = f7;
                        z9 = true;
                        z3 = false;
                    } else {
                        i5 = R.string.settings_core_retry;
                        if (zB2) {
                            f5 = f7;
                            if (z5) {
                                c7639sQ.b0(-1242481818);
                                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f5));
                                String strI3 = AbstractC5952m63.i(R.string.settings_core_retry, c7639sQ);
                                ZA2 za2M4 = c6536oI.M();
                                c4506gi2.a();
                                long j = C4506gi.c().k;
                                c4506gi2.a();
                                f6 = f5;
                                DA2.b(strI3, a.n(androidx.compose.foundation.a.e(AbstractC7183qh3.a(c2527Yh2, RW1.b(C4506gi.b().P * f2)), false, null, null, new A4(g3, c3724dn3, wu, interfaceC6123mk3, interfaceC6123mk1B, interfaceC6123mk4, context, interfaceC6123mk5, 1), 7), f3, 6), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2M4, c7639sQ, 0, 3072, 57336);
                                z3 = false;
                                c7639sQ.r(false);
                            } else {
                                z3 = false;
                                f6 = f5;
                                if (z7) {
                                    c7639sQ.b0(-1241774646);
                                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f6));
                                    C6986pz0 c6986pz0N = AbstractC6726p03.n();
                                    String strI4 = AbstractC5952m63.i(R.string.settings_core_selected, c7639sQ);
                                    c4506gi2.a();
                                    AbstractC3760dw0.a(c6986pz0N, strI4, d.l(c2527Yh2, 20), C4506gi.c().k, c7639sQ, 384, 0);
                                    c7639sQ.r(false);
                                } else {
                                    c7639sQ.b0(-1241347280);
                                    c7639sQ.r(false);
                                }
                            }
                            z9 = true;
                        } else {
                            c7639sQ.b0(-1244217570);
                            interfaceC9080xn2 = (InterfaceC9080xn) interfaceC6123mk4.getValue();
                            if (interfaceC9080xn2 instanceof C8812wn) {
                                c8812wn = (C8812wn) interfaceC9080xn2;
                            } else {
                                c8812wn = null;
                            }
                            if (z11) {
                                c7639sQ.b0(-1244074957);
                                c7639sQ.r(false);
                                strC = "…";
                            } else {
                                if (c8812wn == null && ((String) interfaceC6123mk3.getValue()) == null) {
                                    i6 = -1425602786;
                                } else {
                                    i6 = -1425585604;
                                    i5 = R.string.settings_core_get;
                                }
                                strC = PU1.c(c7639sQ, i6, i5, c7639sQ, false);
                            }
                            float f8 = f7;
                            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f8));
                            ZA2 za2M5 = c6536oI.M();
                            c4506gi2.a();
                            long j2 = C4506gi.c().k;
                            c4506gi2.a();
                            f6 = f8;
                            DA2.b(strC, a.n(androidx.compose.foundation.a.e(AbstractC7183qh3.a(c2527Yh2, RW1.b(C4506gi.b().P * f2)), z6, null, null, new A4(g3, c3724dn3, wu, interfaceC6123mk3, interfaceC6123mk1B, interfaceC6123mk4, context, interfaceC6123mk5, 0), 6), f3, 6), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2M5, c7639sQ, 0, 3072, 57336);
                            c7639sQ.r(false);
                            z3 = false;
                            z9 = true;
                        }
                    }
                    c7639sQ.r(z9);
                    c7639sQ.r(z9);
                    c2527Yh1 = c2527Yh2;
                    f7 = f6;
                    gb2 = gb4;
                    c1206Lp3 = c1206Lp;
                    str8 = str4;
                    c6536oI3 = c6536oI;
                    str5 = str;
                    interfaceC5041ii3 = interfaceC5041ii;
                } else {
                    gb3 = gb2;
                }
                z5 = z3;
                f = 1.0f;
                InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, f);
                f2 = 18;
                c4506gi = C4506gi.a;
                c4506gi.a();
                z6 = !z11;
                c2527Yh2 = c2527Yh1;
                gb4 = gb3;
                z7 = zB;
                str4 = str3;
                c6536oI = c6536oI3;
                f3 = 10;
                f4 = 12;
                InterfaceC3170bi1 interfaceC3170bi1N2 = a.n(androidx.compose.foundation.a.e(AbstractC7183qh3.a(interfaceC3170bi1D3, RW1.b(C4506gi.b().P * f2)), z6, null, null, new C9421z4(c3724dn3, z2, gb3, g3, interfaceC6123mk6, interfaceC6123mk2, wu, interfaceC6123mk3, interfaceC6123mk1B, interfaceC6123mk4, context, interfaceC6123mk5), 6), f4, f3);
                c1309Mp = C8289uq0.Y;
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                i2 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
                InterfaceC5228jQ.g.getClass();
                interfaceC0035Ai0 = C4962iQ.b;
                interfaceC5041ii = interfaceC5041ii3;
                if (interfaceC5041ii instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, c3118bX1B);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
                } else {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                e(c3724dn3, z7, c7639sQ, 8);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f4));
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                c1206Lp = c1206Lp3;
                mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 0);
                i3 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement2);
                if (interfaceC5041ii instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                } else {
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                ZA2 za2J2 = c6536oI.J();
                c4506gi.a();
                DA2.b(c3724dn3.c, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2J2, c7639sQ, 0, 3120, 55290);
                if (z5) {
                    strQ = PU1.c(c7639sQ, -1425670778, R.string.settings_core_adv_char_redo, c7639sQ, false);
                } else if (z11) {
                    c7639sQ.b0(-1245857377);
                    if (zB3) {
                        interfaceC9080xn = (InterfaceC9080xn) interfaceC6123mk4.getValue();
                    } else {
                        interfaceC9080xn = null;
                    }
                    if (interfaceC9080xn instanceof C8544vn) {
                        c7639sQ.b0(-1425657608);
                        C8544vn c8544vn2 = (C8544vn) interfaceC9080xn;
                        strQ = AbstractC5952m63.j(R.string.settings_core_downloading_n_of_m, new Object[]{String.valueOf(c8544vn2.a + 1), String.valueOf(c8544vn2.b)}, c7639sQ);
                        c7639sQ.r(false);
                    } else {
                        strQ = PU1.c(c7639sQ, -1425653212, R.string.settings_core_downloading, c7639sQ, false);
                    }
                    c7639sQ.r(false);
                } else {
                    strQ = c3724dn3.d;
                    if (zB2) {
                        c7639sQ.b0(-1425649699);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-1425643739);
                        List listI2 = AbstractC6820pM.i(strQ, AbstractC5952m63.i(R.string.settings_core_adv_char_not_downloaded, c7639sQ));
                        arrayList = new ArrayList();
                        while (r4.hasNext()) {
                            if (!AbstractC8011tn2.o((String) obj6)) {
                                arrayList.add(obj6);
                            }
                        }
                        strQ = AbstractC6552oM.Q(arrayList, " · ", null, null, null, 62);
                        c7639sQ.r(false);
                    }
                }
                ZA2 za2M6 = c6536oI.M();
                c4506gi2 = C4506gi.a;
                c4506gi2.a();
                DA2.b(strQ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, za2M6, c7639sQ, 0, 3120, 55290);
                c7639sQ.r(true);
                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                i4 = c7639sQ.P;
                ab1N3 = c7639sQ.n();
                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                InterfaceC5228jQ.g.getClass();
                interfaceC0035Ai1 = C4962iQ.b;
                if (interfaceC5041ii instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B2);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N3);
                mp5 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp5);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp5);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C3);
                z10 = z2;
                if (q(c3724dn3, z10, gb4) == null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                a(0, c7639sQ, z8);
                AbstractC5813lb3.b(c3724dn3.f, null, c7639sQ, 0);
                if (q(c3724dn3, z10, gb4) != null) {
                    c7639sQ.b0(-1244300402);
                    c7639sQ.r(false);
                    f6 = f7;
                    z9 = true;
                    z3 = false;
                } else {
                    i5 = R.string.settings_core_retry;
                    if (zB2) {
                        c7639sQ.b0(-1244217570);
                        interfaceC9080xn2 = (InterfaceC9080xn) interfaceC6123mk4.getValue();
                        if (interfaceC9080xn2 instanceof C8812wn) {
                            c8812wn = (C8812wn) interfaceC9080xn2;
                        } else {
                            c8812wn = null;
                        }
                        if (z11) {
                            c7639sQ.b0(-1244074957);
                            c7639sQ.r(false);
                            strC = "…";
                        } else {
                            if (c8812wn == null) {
                                i6 = -1425585604;
                                i5 = R.string.settings_core_get;
                            } else {
                                i6 = -1425585604;
                                i5 = R.string.settings_core_get;
                            }
                            strC = PU1.c(c7639sQ, i6, i5, c7639sQ, false);
                        }
                        float f9 = f7;
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f9));
                        ZA2 za2M7 = c6536oI.M();
                        c4506gi2.a();
                        long j3 = C4506gi.c().k;
                        c4506gi2.a();
                        f6 = f9;
                        DA2.b(strC, a.n(androidx.compose.foundation.a.e(AbstractC7183qh3.a(c2527Yh2, RW1.b(C4506gi.b().P * f2)), z6, null, null, new A4(g3, c3724dn3, wu, interfaceC6123mk3, interfaceC6123mk1B, interfaceC6123mk4, context, interfaceC6123mk5, 0), 6), f3, 6), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2M7, c7639sQ, 0, 3072, 57336);
                        c7639sQ.r(false);
                        z3 = false;
                        z9 = true;
                    } else {
                        f5 = f7;
                        if (z5) {
                            c7639sQ.b0(-1242481818);
                            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f5));
                            String strI5 = AbstractC5952m63.i(R.string.settings_core_retry, c7639sQ);
                            ZA2 za2M8 = c6536oI.M();
                            c4506gi2.a();
                            long j4 = C4506gi.c().k;
                            c4506gi2.a();
                            f6 = f5;
                            DA2.b(strI5, a.n(androidx.compose.foundation.a.e(AbstractC7183qh3.a(c2527Yh2, RW1.b(C4506gi.b().P * f2)), false, null, null, new A4(g3, c3724dn3, wu, interfaceC6123mk3, interfaceC6123mk1B, interfaceC6123mk4, context, interfaceC6123mk5, 1), 7), f3, 6), j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2M8, c7639sQ, 0, 3072, 57336);
                            z3 = false;
                            c7639sQ.r(false);
                        } else {
                            z3 = false;
                            f6 = f5;
                            if (z7) {
                                c7639sQ.b0(-1241774646);
                                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f6));
                                C6986pz0 c6986pz0N2 = AbstractC6726p03.n();
                                String strI6 = AbstractC5952m63.i(R.string.settings_core_selected, c7639sQ);
                                c4506gi2.a();
                                AbstractC3760dw0.a(c6986pz0N2, strI6, d.l(c2527Yh2, 20), C4506gi.c().k, c7639sQ, 384, 0);
                                c7639sQ.r(false);
                            } else {
                                c7639sQ.b0(-1241347280);
                                c7639sQ.r(false);
                            }
                        }
                        z9 = true;
                    }
                }
                c7639sQ.r(z9);
                c7639sQ.r(z9);
                c2527Yh1 = c2527Yh2;
                f7 = f6;
                gb2 = gb4;
                c1206Lp3 = c1206Lp;
                str8 = str4;
                c6536oI3 = c6536oI;
                str5 = str;
                interfaceC5041ii3 = interfaceC5041ii;
            }
            C6536oI c6536oI4 = c6536oI3;
            GB2 gb7 = gb2;
            float f10 = f7;
            C2527Yh1 c2527Yh4 = c2527Yh1;
            c7639sQ.r(z3);
            InterfaceC9080xn interfaceC9080xn3 = (InterfaceC9080xn) interfaceC6123mk4.getValue();
            C8812wn c8812wn2 = interfaceC9080xn3 instanceof C8812wn ? (C8812wn) interfaceC9080xn3 : null;
            if (c8812wn2 == null || ((String) interfaceC6123mk3.getValue()) != null) {
                c8812wn2 = null;
            }
            c7639sQ.b0(-466639210);
            if (c8812wn2 == null) {
                z4 = z3;
            } else {
                ZA2 za2M9 = c6536oI4.M();
                C4506gi.a.a();
                DA2.b(c8812wn2.a, a.o(c2527Yh4, 12, 0.0f, 2), C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2M9, c7639sQ, 48, 0, 65528);
                z4 = false;
            }
            c7639sQ.r(z4);
            C5911ly1 c5911ly1 = (C5911ly1) interfaceC6123mk6.getValue();
            c7639sQ.b0(-466631533);
            if (c5911ly1 != null) {
                String str12 = (String) c5911ly1.O;
                GB2 gb8 = (GB2) c5911ly1.P;
                c7639sQ.b0(-1678199676);
                Object objQ5 = c7639sQ.Q();
                if (objQ5 == obj) {
                    objQ5 = new r(interfaceC6123mk6, 5);
                    c7639sQ.l0(objQ5);
                }
                c7639sQ.r(z4);
                Ye3.b(str12, gb8, gb7, (InterfaceC0035Ai0) objQ5, c7639sQ, 3072);
            }
            c7639sQ.r(z4);
            c7639sQ.b0(-466626833);
            if (!list2.isEmpty()) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh4, f10));
                String strH = AbstractC5952m63.h(R.plurals.settings_core_adv_char_elsewhere, list2.size(), new Object[]{AbstractC6552oM.Q(list2, ", ", null, null, null, 62)}, c7639sQ);
                ZA2 za2M10 = c6536oI4.M();
                C4506gi.a.a();
                DA2.b(strH, a.o(c2527Yh4, 12, 0.0f, 2), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2M10, c7639sQ, 48, 0, 65528);
            }
            c7639sQ.r(z4);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new E4(str, str2, z, z2, g3, i, 0);
        }
    }

    public static final void m(WU wu, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context, InterfaceC6123mk1 interfaceC6123mk4, C3724dn c3724dn) {
        if (((String) interfaceC6123mk1.getValue()) != null) {
            return;
        }
        Set set = (Set) interfaceC6123mk2.getValue();
        String str = c3724dn.a;
        if (set.contains(str)) {
            return;
        }
        interfaceC6123mk1.setValue(str);
        interfaceC6123mk3.setValue(null);
        AbstractC5030if3.f(wu, null, 0, new D4(c3724dn, null, interfaceC6123mk3, interfaceC6123mk1, interfaceC6123mk4, context), 3);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0080  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void n(boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z2, boolean z3, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        boolean z7;
        String strC;
        boolean z8;
        BO1 bo1V;
        c7639sQ.d0(1108534686);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 896) == 0) {
                z4 = z2;
                i3 |= c7639sQ.h(z4) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    z5 = z3;
                    if (c7639sQ.h(z5)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 5851) == 1170 || !c7639sQ.F()) {
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i4 != 0) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    String strI = AbstractC5952m63.i(R.string.settings_core_adv_floating_label, c7639sQ);
                    if (z6) {
                        strC = PU1.c(c7639sQ, -823346989, R.string.settings_core_adv_floating_sub_standin, c7639sQ, false);
                    } else if (z7) {
                        strC = PU1.c(c7639sQ, -823344205, R.string.settings_core_adv_floating_sub_general, c7639sQ, false);
                    } else {
                        strC = PU1.c(c7639sQ, -823341521, R.string.settings_core_adv_floating_sub_orb, c7639sQ, false);
                    }
                    int i7 = i3 << 3;
                    AbstractC2904ai3.k(strI, z, interfaceC0139Bi0, strC, null, false, "behaviour.floating_orb", c7639sQ, (i7 & 112) | 1572864 | (i7 & 896), 48);
                    z8 = z6;
                    z5 = z7;
                } else {
                    c7639sQ.V();
                    z8 = z4;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new J4(z, interfaceC0139Bi0, z8, z5, i, i2);
                }
            }
            i3 |= 3072;
            z5 = z3;
            if ((i3 & 5851) == 1170) {
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i4 != 0) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                String strI2 = AbstractC5952m63.i(R.string.settings_core_adv_floating_label, c7639sQ);
                if (z6) {
                    strC = PU1.c(c7639sQ, -823346989, R.string.settings_core_adv_floating_sub_standin, c7639sQ, false);
                } else if (z7) {
                    strC = PU1.c(c7639sQ, -823344205, R.string.settings_core_adv_floating_sub_general, c7639sQ, false);
                } else {
                    strC = PU1.c(c7639sQ, -823341521, R.string.settings_core_adv_floating_sub_orb, c7639sQ, false);
                }
                int i8 = i3 << 3;
                AbstractC2904ai3.k(strI2, z, interfaceC0139Bi0, strC, null, false, "behaviour.floating_orb", c7639sQ, (i8 & 112) | 1572864 | (i8 & 896), 48);
                z8 = z6;
                z5 = z7;
            } else {
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i4 != 0) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                String strI3 = AbstractC5952m63.i(R.string.settings_core_adv_floating_label, c7639sQ);
                if (z6) {
                    strC = PU1.c(c7639sQ, -823346989, R.string.settings_core_adv_floating_sub_standin, c7639sQ, false);
                } else if (z7) {
                    strC = PU1.c(c7639sQ, -823344205, R.string.settings_core_adv_floating_sub_general, c7639sQ, false);
                } else {
                    strC = PU1.c(c7639sQ, -823341521, R.string.settings_core_adv_floating_sub_orb, c7639sQ, false);
                }
                int i9 = i3 << 3;
                AbstractC2904ai3.k(strI3, z, interfaceC0139Bi0, strC, null, false, "behaviour.floating_orb", c7639sQ, (i9 & 112) | 1572864 | (i9 & 896), 48);
                z8 = z6;
                z5 = z7;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new J4(z, interfaceC0139Bi0, z8, z5, i, i2);
            }
        }
        i3 |= 384;
        z4 = z2;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                z5 = z3;
                if (c7639sQ.h(z5)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 5851) == 1170) {
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i4 != 0) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                String strI4 = AbstractC5952m63.i(R.string.settings_core_adv_floating_label, c7639sQ);
                if (z6) {
                    strC = PU1.c(c7639sQ, -823346989, R.string.settings_core_adv_floating_sub_standin, c7639sQ, false);
                } else if (z7) {
                    strC = PU1.c(c7639sQ, -823344205, R.string.settings_core_adv_floating_sub_general, c7639sQ, false);
                } else {
                    strC = PU1.c(c7639sQ, -823341521, R.string.settings_core_adv_floating_sub_orb, c7639sQ, false);
                }
                int i10 = i3 << 3;
                AbstractC2904ai3.k(strI4, z, interfaceC0139Bi0, strC, null, false, "behaviour.floating_orb", c7639sQ, (i10 & 112) | 1572864 | (i10 & 896), 48);
                z8 = z6;
                z5 = z7;
            } else {
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i4 != 0) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                String strI5 = AbstractC5952m63.i(R.string.settings_core_adv_floating_label, c7639sQ);
                if (z6) {
                    strC = PU1.c(c7639sQ, -823346989, R.string.settings_core_adv_floating_sub_standin, c7639sQ, false);
                } else if (z7) {
                    strC = PU1.c(c7639sQ, -823344205, R.string.settings_core_adv_floating_sub_general, c7639sQ, false);
                } else {
                    strC = PU1.c(c7639sQ, -823341521, R.string.settings_core_adv_floating_sub_orb, c7639sQ, false);
                }
                int i11 = i3 << 3;
                AbstractC2904ai3.k(strI5, z, interfaceC0139Bi0, strC, null, false, "behaviour.floating_orb", c7639sQ, (i11 & 112) | 1572864 | (i11 & 896), 48);
                z8 = z6;
                z5 = z7;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new J4(z, interfaceC0139Bi0, z8, z5, i, i2);
            }
        }
        i3 |= 3072;
        z5 = z3;
        if ((i3 & 5851) == 1170) {
            if (i6 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (i4 != 0) {
                z7 = false;
            } else {
                z7 = z5;
            }
            String strI6 = AbstractC5952m63.i(R.string.settings_core_adv_floating_label, c7639sQ);
            if (z6) {
                strC = PU1.c(c7639sQ, -823346989, R.string.settings_core_adv_floating_sub_standin, c7639sQ, false);
            } else if (z7) {
                strC = PU1.c(c7639sQ, -823344205, R.string.settings_core_adv_floating_sub_general, c7639sQ, false);
            } else {
                strC = PU1.c(c7639sQ, -823341521, R.string.settings_core_adv_floating_sub_orb, c7639sQ, false);
            }
            int i12 = i3 << 3;
            AbstractC2904ai3.k(strI6, z, interfaceC0139Bi0, strC, null, false, "behaviour.floating_orb", c7639sQ, (i12 & 112) | 1572864 | (i12 & 896), 48);
            z8 = z6;
            z5 = z7;
        } else {
            if (i6 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (i4 != 0) {
                z7 = false;
            } else {
                z7 = z5;
            }
            String strI7 = AbstractC5952m63.i(R.string.settings_core_adv_floating_label, c7639sQ);
            if (z6) {
                strC = PU1.c(c7639sQ, -823346989, R.string.settings_core_adv_floating_sub_standin, c7639sQ, false);
            } else if (z7) {
                strC = PU1.c(c7639sQ, -823344205, R.string.settings_core_adv_floating_sub_general, c7639sQ, false);
            } else {
                strC = PU1.c(c7639sQ, -823341521, R.string.settings_core_adv_floating_sub_orb, c7639sQ, false);
            }
            int i13 = i3 << 3;
            AbstractC2904ai3.k(strI7, z, interfaceC0139Bi0, strC, null, false, "behaviour.floating_orb", c7639sQ, (i13 & 112) | 1572864 | (i13 & 896), 48);
            z8 = z6;
            z5 = z7;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new J4(z, interfaceC0139Bi0, z8, z5, i, i2);
        }
    }

    public static final void o(String str, G3 g3, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        boolean z;
        Object obj;
        c7639sQ.d0(-1523974403);
        int i2 = (i & 14) == 0 ? (c7639sQ.g(str) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(g3) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            Object obj2 = C6300nQ.a;
            if (objQ == obj2) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(2048144622);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == obj2) {
                objQ2 = T03.h(C2129Um.b, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(2048147650, c7639sQ, false);
            if (objI == obj2) {
                objI = T03.h(R50.O, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(2048150127, c7639sQ, false);
            if (objI2 == obj2) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(2048152166, c7639sQ, false);
            if (objI3 == obj2) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(2048154915, c7639sQ, false);
            if (objI4 == obj2) {
                objI4 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(2048156711, c7639sQ, false);
            if (objI5 == obj2) {
                objI5 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(2048158453, c7639sQ, false);
            if (objI6 == obj2) {
                objI6 = T03.h(null, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
            c7639sQ.r(false);
            GB2 gb2G = AbstractC5813lb3.g(c7639sQ);
            A03.e(c7639sQ, new Y4(context, interfaceC0139Bi0, interfaceC6123mk6, interfaceC6123mk1, null), UG2.a);
            A03.f(Integer.valueOf(((Number) interfaceC6123mk5.getValue()).intValue()), (List) interfaceC6123mk1.getValue(), new C2731a5(null, interfaceC6123mk1, interfaceC6123mk2, context), c7639sQ);
            Object obj3 = (List) interfaceC6123mk1.getValue();
            boolean zBooleanValue = ((Boolean) interfaceC6123mk6.getValue()).booleanValue();
            c7639sQ.b0(2048192107);
            boolean zG = c7639sQ.g(obj3) | c7639sQ.h(zBooleanValue);
            Object objQ3 = c7639sQ.Q();
            if (zG || objQ3 == obj2) {
                List list = (List) interfaceC6123mk1.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (((C3724dn) obj4).h) {
                        arrayList.add(obj4);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj5 : arrayList) {
                    C3724dn c3724dn = (C3724dn) obj5;
                    if (((Boolean) interfaceC6123mk6.getValue()).booleanValue() || !c3724dn.g) {
                        arrayList2.add(obj5);
                    }
                }
                z = false;
                objQ3 = AbstractC6552oM.k0(arrayList2, B52.b(G1.T, G1.U));
                c7639sQ.l0(objQ3);
            } else {
                z = false;
            }
            List list2 = (List) objQ3;
            c7639sQ.r(z);
            c7639sQ.b0(2048207444);
            boolean zG2 = c7639sQ.g(list2);
            Object objQ4 = c7639sQ.Q();
            Object obj6 = objQ4;
            if (zG2 || objQ4 == obj2) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj7 : list2) {
                    if (((C3724dn) obj7).i) {
                        arrayList3.add(obj7);
                    }
                }
                c7639sQ.l0(arrayList3);
                obj6 = arrayList3;
            }
            List list3 = (List) obj6;
            c7639sQ.r(false);
            c7639sQ.b0(2048209493);
            boolean zG3 = c7639sQ.g(list2);
            Object objQ5 = c7639sQ.Q();
            if (zG3 || objQ5 == obj2) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj8 : list2) {
                    if (!((C3724dn) obj8).i) {
                        arrayList4.add(obj8);
                    }
                }
                c7639sQ.l0(arrayList4);
                obj = arrayList4;
            } else {
                obj = objQ5;
            }
            List list4 = (List) obj;
            c7639sQ.r(false);
            JN jnM = ZF2.m(862743393, c7639sQ, new C3534d5(str, gb2G, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, g3, (C3639dU) wu, interfaceC6123mk7, context, interfaceC6123mk5));
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(d.d(c2527Yh1, 1.0f), 0.0f, 4, 0.0f, 0.0f, 13);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            String strI = AbstractC5952m63.i(R.string.settings_core_adv_wp_who, c7639sQ);
            ZA2 za2P = C6536oI.P();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            float f = 12;
            DA2.b(strI, a.o(c2527Yh1, f, 0.0f, 2), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 48, 0, 65528);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
            boolean zO = AbstractC8011tn2.o(str);
            c7639sQ.b0(816702036);
            boolean z2 = (i3 & 112) == 32;
            Object objQ6 = c7639sQ.Q();
            if (z2 || objQ6 == obj2) {
                objQ6 = new C4863i3(1, g3);
                c7639sQ.l0(objQ6);
            }
            c7639sQ.r(false);
            g(zO, (InterfaceC0035Ai0) objQ6, c7639sQ, 0);
            String strI2 = AbstractC5952m63.i(R.string.settings_core_adv_wp_own, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strI2, a.p(c2527Yh1, f, f, f, 2), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65528);
            c7639sQ.b0(816714369);
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                jnM.i((C3724dn) it.next(), c7639sQ, 56);
            }
            c7639sQ.r(false);
            c7639sQ.b0(816715584);
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                jnM.i((C3724dn) it2.next(), c7639sQ, 56);
            }
            c7639sQ.r(false);
            InterfaceC9080xn interfaceC9080xn = (InterfaceC9080xn) interfaceC6123mk4.getValue();
            C8812wn c8812wn = interfaceC9080xn instanceof C8812wn ? (C8812wn) interfaceC9080xn : null;
            if (c8812wn == null || ((String) interfaceC6123mk3.getValue()) != null) {
                c8812wn = null;
            }
            c7639sQ.b0(816719462);
            if (c8812wn != null) {
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(c8812wn.a, a.o(c2527Yh1, f, 0.0f, 2), C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 48, 0, 65528);
            }
            c7639sQ.r(false);
            C5911ly1 c5911ly1 = (C5911ly1) interfaceC6123mk7.getValue();
            c7639sQ.b0(816727139);
            if (c5911ly1 != null) {
                String str2 = (String) c5911ly1.O;
                GB2 gb2 = (GB2) c5911ly1.P;
                c7639sQ.b0(-1023796140);
                Object objQ7 = c7639sQ.Q();
                if (objQ7 == obj2) {
                    objQ7 = new r(interfaceC6123mk7, 6);
                    c7639sQ.l0(objQ7);
                }
                c7639sQ.r(false);
                Ye3.b(str2, gb2, gb2G, (InterfaceC0035Ai0) objQ7, c7639sQ, 3072);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) str, (Object) g3, (Object) interfaceC0139Bi0, i, 2);
        }
    }

    public static final void p(String str, String str2, boolean z, boolean z2, C3724dn c3724dn, String str3, boolean z3, C3266c5 c3266c5, C7639sQ c7639sQ, int i) {
        long j;
        MP mp;
        float f;
        boolean z4;
        boolean z5;
        c7639sQ.d0(990624377);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1D, RW1.b(C4506gi.b().P * 18));
        c7639sQ.b0(101124958);
        boolean z6 = (((i & 29360128) ^ 12582912) > 8388608 && c7639sQ.g(c3266c5)) || (i & 12582912) == 8388608;
        Object objQ = c7639sQ.Q();
        if (z6 || objQ == C6300nQ.a) {
            objQ = new K4(1, c3266c5);
            c7639sQ.l0(objQ);
        }
        c7639sQ.r(false);
        float f2 = 8;
        float f3 = 12;
        InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(interfaceC3170bi1A, z2, null, null, (InterfaceC0035Ai0) objQ, 6), f3, f2);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z7 = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z7) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp2 = C4962iQ.f;
        Ve3.g(c7639sQ, mp2, c3118bX1B);
        MP mp3 = C4962iQ.e;
        Ve3.g(c7639sQ, mp3, ab1N);
        MP mp4 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
        }
        MP mp5 = C4962iQ.d;
        Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
        if (c3724dn != null) {
            c7639sQ.b0(-941024133);
            e(c3724dn, z, c7639sQ, ((i >> 3) & 112) | 8);
            c7639sQ.r(false);
            mp = mp2;
            f = f3;
            z4 = true;
        } else {
            c7639sQ.b0(-940942758);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 44);
            QW1 qw1 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(interfaceC3170bi1L, qw1);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A2, C4506gi.c().i, AbstractC5416k63.a);
            float f4 = z ? 2 : 1;
            if (z) {
                c4506gi.a();
                j = C4506gi.c().k;
            } else {
                c4506gi.a();
                j = C4506gi.c().j;
            }
            InterfaceC3170bi1 interfaceC3170bi1B2 = C4401gJ2.b(f4, j, interfaceC3170bi1B, qw1);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
            if (!z7) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp3, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp4);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
            C6986pz0 c6986pz0C = AbstractC3409cc3.c();
            c4506gi.a();
            mp = mp2;
            f = f3;
            z4 = true;
            AbstractC3760dw0.a(c6986pz0C, null, d.l(c2527Yh1, 20), C4506gi.c().q, c7639sQ, 432, 0);
            c7639sQ.r(true);
            c7639sQ.r(false);
        }
        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z4);
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
        int i4 = c7639sQ.P;
        AB1 ab1N3 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
        if (!z7) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, mmA);
        Ve3.g(c7639sQ, mp3, ab1N3);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
        }
        Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
        ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
        c4506gi.a();
        DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2B0, c7639sQ, i & 14, 3120, 55290);
        ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
        c4506gi.a();
        DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, za2B1, c7639sQ, (i >> 3) & 14, 3120, 55290);
        c7639sQ.r(z4);
        c7639sQ.b0(246792030);
        if (c3724dn != null) {
            a((i >> 18) & 14, c7639sQ, z3);
            z5 = false;
            AbstractC5813lb3.b(c3724dn.f, null, c7639sQ, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
        } else {
            z5 = false;
        }
        c7639sQ.r(z5);
        if (AbstractC8011tn2.o(str3) ^ z4) {
            c7639sQ.b0(-939206634);
            ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(str3, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, (i >> 15) & 14, 0, 65530);
            c7639sQ.r(false);
        } else if (z) {
            c7639sQ.b0(-939090539);
            C6986pz0 c6986pz0N = AbstractC6726p03.n();
            String strI = AbstractC5952m63.i(R.string.settings_core_selected, c7639sQ);
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0N, strI, d.l(c2527Yh1, 20), C4506gi.c().k, c7639sQ, 384, 0);
            c7639sQ.r(false);
        } else {
            c7639sQ.b0(-938847406);
            c7639sQ.r(false);
        }
        c7639sQ.r(z4);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3801e5(str, str2, z, z2, c3724dn, str3, z3, c3266c5, i);
        }
    }

    public static final GB2 q(C3724dn c3724dn, boolean z, GB2 gb2) {
        Set set = CC2.a;
        GB2 gb2B = CC2.b(c3724dn.f);
        GB2 gb3 = GB2.O;
        if (z && gb2B != gb3) {
            gb3 = GB2.P;
        }
        if (gb3.compareTo(gb2B) >= 0) {
            gb2B = gb3;
        }
        if (gb2.a(gb2B)) {
            return null;
        }
        return gb2B;
    }

    public static String r(long j) {
        return NK.e(j, new SimpleDateFormat("h:mm a", Locale.getDefault()));
    }

    public static void s(Context context, C7409rZ1 c7409rZ1, long j) {
        String strH = AbstractC8765wc3.h(context, R.string.system_task_deferred_text, w(c7409rZ1), r(j));
        u(context, c7409rZ1.a, AbstractC8765wc3.h(context, R.string.system_task_deferred_title, new Object[0]), strH, true);
    }

    public static final void t(C0751Hf0 c0751Hf0) {
        C8241uf0 c8241uf0 = ((b) ((C6608oa) S03.i(c0751Hf0)).getFocusOwner()).g;
        c8241uf0.b(c8241uf0.c, c0751Hf0);
    }

    public static void u(Context context, long j, String str, String str2, boolean z) {
        PendingIntent activity;
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("maya_reminders", AbstractC8765wc3.h(context, R.string.system_channel_reminders, new Object[0]), 4));
            if (z) {
                int i = TaskWakeActivity.P;
                activity = PendingIntent.getActivity(context, ((int) (j % 100000)) + 6029312, new Intent(context, (Class<?>) TaskWakeActivity.class).putExtra("task_id", j).putExtra("task_tap", true).addFlags(276889600), 201326592);
            } else {
                activity = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class), 67108864);
            }
            C0892Io1 c0892Io1 = new C0892Io1(context, "maya_reminders");
            c0892Io1.B.icon = android.R.drawable.ic_popup_reminder;
            c0892Io1.e = C0892Io1.c(str);
            c0892Io1.f = C0892Io1.c(str2);
            C0684Go1 c0684Go1 = new C0684Go1();
            c0684Go1.P = C0892Io1.c(str2);
            c0892Io1.e(c0684Go1);
            c0892Io1.d(16, true);
            c0892Io1.g = activity;
            AbstractC3672db3.e(context, c0892Io1, "maya_reminders");
            notificationManager.notify(((int) (j % 100000)) + 6029312, c0892Io1.b());
        } catch (Throwable unused) {
        }
    }

    public static final C7416rb v(C0751Hf0 c0751Hf0) {
        return ((b) ((C6608oa) S03.i(c0751Hf0)).getFocusOwner()).h;
    }

    public static String w(C7409rZ1 c7409rZ1) {
        String str = c7409rZ1.c;
        if (AbstractC8011tn2.o(str)) {
            str = c7409rZ1.b == EnumC7142qZ1.WAKEUP ? "wake-up" : "-";
        }
        return AbstractC5868ln2.p0(160, str);
    }
}

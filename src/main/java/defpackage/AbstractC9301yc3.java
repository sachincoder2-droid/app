package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;

/* JADX INFO: renamed from: yc3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9301yc3 {
    public static C6986pz0 a;

    public static final void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(566962081);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(-322479963);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI) {
                objQ2 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(-322478171, c7639sQ, false);
            if (objI == c6536oI) {
                objI = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-322476507, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-322474927, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-322472951, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-322464882, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(null, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
            c7639sQ.r(false);
            C3639dU c3639dU = (C3639dU) wu;
            A03.e(c7639sQ, new C0058Ao(c3639dU, context, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk3, null), UG2.a);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(614083819, c7639sQ, new C3534d5(interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk6, AbstractC7837t83.g(new I2(0), new Q2(c3639dU, interfaceC6123mk6, context, interfaceC6123mk5, interfaceC6123mk4, 4), c7639sQ, 8), c3639dU, context, interfaceC6123mk5, interfaceC6123mk4, AbstractC7837t83.g(new I2(2), new C2209Vg(c3639dU, interfaceC6123mk6, context, interfaceC6123mk5, interfaceC6123mk4, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk3), c7639sQ, 8))), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    public static final void b(C5412k6 c5412k6, KF0 kf0, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z;
        int i3;
        FG2 fg2;
        int i4;
        int i5;
        String strI;
        boolean z2;
        boolean z3;
        Context context;
        FG2 fg3;
        String strJ;
        int i6 = 0;
        c7639sQ.d0(570607500);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c5412k6) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(kf0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context2 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            boolean zB = AbstractC2894ag3.b(AbstractC5868ln2.v0(AbstractC5868ln2.s0(c5412k6.b).toString(), '/'), "maya-plan://agentic");
            OE1 oe1 = ((SE1) T03.b(C8933xE1.c, c7639sQ).getValue()).b;
            if (zB) {
                if (oe1 != null ? oe1.i : context2.getApplicationContext().getSharedPreferences("maya_agentic", 0).getBoolean("ultra_granted", false)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new IG2(c5412k6, kf0, i, i6);
                    return;
                }
                return;
            }
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 8;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            int[] iArrD = AbstractC0094Ax.D(6);
            int length = iArrD.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    i3 = 0;
                    break;
                }
                i3 = iArrD[i7];
                if (AbstractC6494o8.a(i3).equals(c5412k6.h)) {
                    break;
                } else {
                    i7++;
                }
            }
            boolean z4 = (i3 == 0 ? 1 : i3) == 6;
            FG2[] fg2ArrValues = FG2.values();
            int length2 = fg2ArrValues.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length2) {
                    fg2 = null;
                    break;
                }
                fg2 = fg2ArrValues[i8];
                if (AbstractC2894ag3.b(fg2.O, c5412k6.k)) {
                    break;
                } else {
                    i8++;
                }
            }
            if (fg2 == null) {
                fg2 = FG2.CUTE;
            }
            FG2 fg4 = fg2;
            A03.e(c7639sQ, new JG2(null, context2, zB), Boolean.valueOf(zB));
            c7639sQ.b0(859143855);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                objQ = T03.h(null, h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(859146109, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(859147780, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = new MediaPlayer[1];
                c7639sQ.l0(objI2);
            }
            MediaPlayer[] mediaPlayerArr = (MediaPlayer[]) objI2;
            c7639sQ.r(false);
            A03.a(UG2.a, new C2080Tz2(11, mediaPlayerArr, interfaceC6123mk1), c7639sQ);
            if (z) {
                i4 = 859189075;
                i5 = R.string.settings_voice_ultra_note_limit;
            } else {
                i4 = 859186642;
                i5 = R.string.settings_voice_ultra_note_soon;
            }
            String strC = PU1.c(c7639sQ, i4, i5, c7639sQ, false);
            C6986pz0 c6986pz0A = Hf3.a();
            c7639sQ.b0(859194533);
            if (z) {
                z2 = false;
                strI = null;
            } else {
                strI = AbstractC5952m63.i(R.string.settings_voice_coming_soon, c7639sQ);
                z2 = false;
            }
            c7639sQ.r(z2);
            Context context3 = context2;
            FG2 fg5 = fg4;
            AbstractC2904ai3.e("Hunter TTS Ultra Premium", strC, z4, new C8101u8(context2, kf0, 4), null, z, c6986pz0A, strI, false, null, "voice_engine.mouth", c7639sQ, 6, 6, 784);
            C7639sQ c7639sQ2 = c7639sQ;
            C2527Yh1 c2527Yh2 = c2527Yh1;
            InterfaceC3170bi1 interfaceC3170bi1F = AbstractC9355yo2.f(c2527Yh2, f, c7639sQ2, c2527Yh2, 1.0f);
            MM mmA = KM.a(AbstractC8255ui.g(f), C8289uq0.a0, c7639sQ2, 6);
            int i9 = c7639sQ2.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1F);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, mmA);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                AbstractC6494o8.n(i9, c7639sQ2, i9, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ2.b0(258280200);
            FG2[] fg2ArrValues2 = FG2.values();
            int length3 = fg2ArrValues2.length;
            int i10 = 0;
            while (i10 < length3) {
                FG2 fg6 = fg2ArrValues2[i10];
                c7639sQ2.b0(258280707);
                if (z) {
                    FG2 fg7 = fg5;
                    Context context4 = context3;
                    context = context4;
                    fg3 = fg7;
                    AbstractC2904ai3.e(fg6.P, null, z4 && fg7 == fg6, new C0761Hh2(context4, fg6, kf0, 9), null, false, null, null, false, null, "voice_engine.mouth", c7639sQ, 48, 6, 1008);
                } else {
                    context = context3;
                    fg3 = fg5;
                }
                c7639sQ.r(false);
                if (((FG2) interfaceC6123mk1.getValue()) == fg6) {
                    c7639sQ.b0(-1606247244);
                    strJ = AbstractC5952m63.j(R.string.settings_voice_ultra_stop, new Object[]{fg6.P}, c7639sQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-1606244652);
                    strJ = AbstractC5952m63.j(R.string.settings_voice_ultra_play, new Object[]{fg6.P}, c7639sQ);
                    c7639sQ.r(false);
                }
                c2527Yh2 = c2527Yh2;
                AbstractC3248c11.c(strJ, new C1591Ph1(fg6, mediaPlayerArr, interfaceC6123mk1, interfaceC6123mk2, 17), d.d(c2527Yh2, 1.0f), null, false, 0L, c7639sQ, 384, 56);
                i10++;
                c7639sQ2 = c7639sQ;
                fg5 = fg3;
                context3 = context;
                length3 = length3;
                fg2ArrValues2 = fg2ArrValues2;
            }
            C7639sQ c7639sQ3 = c7639sQ2;
            c7639sQ3.r(false);
            c7639sQ3.r(true);
            c7639sQ3.b0(859234843);
            if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                String strD = PU1.d(c2527Yh2, 6, c7639sQ3, R.string.settings_voice_ultra_preview_failed, c7639sQ3);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                z3 = false;
            } else {
                z3 = false;
            }
            c7639sQ.r(z3);
            int i11 = oe1 != null ? oe1.j : -1;
            if (z && i11 >= 0) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 6));
                String strJ2 = AbstractC5952m63.j(R.string.settings_voice_ultra_left, new Object[]{String.valueOf(i11)}, c7639sQ);
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            }
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new IG2(c5412k6, kf0, i, 1);
        }
    }

    public static final void c(MediaPlayer[] mediaPlayerArr, InterfaceC6123mk1 interfaceC6123mk1) {
        MediaPlayer mediaPlayer = mediaPlayerArr[0];
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (Throwable unused) {
            }
            try {
                mediaPlayer.release();
            } catch (Throwable unused2) {
            }
        }
        mediaPlayerArr[0] = null;
        interfaceC6123mk1.setValue(null);
    }

    public static final void d(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static final void e(String str, int i, String str2, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(551371407);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i3;
        if ((i4 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g, C8289uq0.X, c7639sQ, 6);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i6 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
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
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, i4 & 14, 0, 65530);
            c4506gi.a();
            DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, (i4 >> 6) & 14, 0, 65530);
            c7639sQ.r(true);
            String strValueOf = String.valueOf(i);
            c4506gi.a();
            DA2.b(strValueOf, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1202Lo(str, i, str2, i2, 0);
        }
    }

    public static final boolean f(int i, int i2) {
        return i == i2;
    }

    public static final C6986pz0 g() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(10.0f, 19.0f);
        c0724Gy1.m(-5.0f);
        c0724Gy1.f(4.0f);
        c0724Gy1.m(5.0f);
        c0724Gy1.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c0724Gy1.f(3.0f);
        c0724Gy1.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0724Gy1.m(-7.0f);
        c0724Gy1.f(1.7f);
        c0724Gy1.d(0.46f, 0.0f, 0.68f, -0.57f, 0.33f, -0.87f);
        c0724Gy1.g(12.67f, 3.6f);
        c0724Gy1.d(-0.38f, -0.34f, -0.96f, -0.34f, -1.34f, 0.0f);
        c0724Gy1.h(-8.36f, 7.53f);
        c0724Gy1.d(-0.34f, 0.3f, -0.13f, 0.87f, 0.33f, 0.87f);
        c0724Gy1.e(5.0f);
        c0724Gy1.m(7.0f);
        c0724Gy1.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c0724Gy1.f(3.0f);
        c0724Gy1.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0724Gy1.b();
        C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }
}

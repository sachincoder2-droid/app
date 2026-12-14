package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.draw.a;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TM2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ CG2 Q;
    public final /* synthetic */ C5412k6 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC0035Ai0 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC2232Vl2 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;
    public final /* synthetic */ InterfaceC6123mk1 h0;
    public final /* synthetic */ InterfaceC6123mk1 i0;
    public final /* synthetic */ InterfaceC6123mk1 j0;
    public final /* synthetic */ InterfaceC6123mk1 k0;
    public final /* synthetic */ S72 l0;
    public final /* synthetic */ InterfaceC6123mk1 m0;
    public final /* synthetic */ InterfaceC6123mk1 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TM2(boolean z, CG2 cg2, C5412k6 c5412k6, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12, InterfaceC6123mk1 interfaceC6123mk13, InterfaceC6123mk1 interfaceC6123mk14, InterfaceC6123mk1 interfaceC6123mk15, InterfaceC6123mk1 interfaceC6123mk16, S72 s72, InterfaceC6123mk1 interfaceC6123mk17, InterfaceC6123mk1 interfaceC6123mk18) {
        super(3);
        this.P = z;
        this.Q = cg2;
        this.R = c5412k6;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = context;
        this.V = c3639dU;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
        this.Z = interfaceC6123mk6;
        this.a0 = c1833Rq;
        this.b0 = interfaceC6123mk7;
        this.c0 = interfaceC6123mk8;
        this.d0 = interfaceC6123mk9;
        this.e0 = interfaceC6123mk10;
        this.f0 = interfaceC6123mk11;
        this.g0 = interfaceC6123mk12;
        this.h0 = interfaceC6123mk13;
        this.i0 = interfaceC6123mk14;
        this.j0 = interfaceC6123mk15;
        this.k0 = interfaceC6123mk16;
        this.l0 = s72;
        this.m0 = interfaceC6123mk17;
        this.n0 = interfaceC6123mk18;
    }

    public static final void c(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static final boolean e(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:102:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:104:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:105:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:108:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:113:0x043e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0446  */
    /* JADX WARN: Code duplicated, block: B:171:0x0723  */
    /* JADX WARN: Code duplicated, block: B:210:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:309:0x0422 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x0405 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x018c  */
    /* JADX WARN: Code duplicated, block: B:40:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:44:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:46:0x022b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0232  */
    /* JADX WARN: Code duplicated, block: B:50:0x023a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0256  */
    /* JADX WARN: Code duplicated, block: B:59:0x0278  */
    /* JADX WARN: Code duplicated, block: B:61:0x0282  */
    /* JADX WARN: Code duplicated, block: B:62:0x0285  */
    /* JADX WARN: Code duplicated, block: B:65:0x028d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0291  */
    /* JADX WARN: Code duplicated, block: B:70:0x029a  */
    /* JADX WARN: Code duplicated, block: B:71:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:74:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:75:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:78:0x032c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0333  */
    /* JADX WARN: Code duplicated, block: B:81:0x0337  */
    /* JADX WARN: Code duplicated, block: B:86:0x0358  */
    /* JADX WARN: Code duplicated, block: B:93:0x0369  */
    /* JADX WARN: Code duplicated, block: B:96:0x036f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0398  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        EnumC2746a8 enumC2746a8;
        WU wu;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        C3653dX1 c3653dX1;
        C2527Yh1 c2527Yh1;
        C7639sQ c7639sQ;
        String str;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        InterfaceC5041ii interfaceC5041ii;
        C6536oI c6536oI;
        InterfaceC6123mk1 interfaceC6123mk3;
        C6536oI c6536oI2;
        InterfaceC6123mk1 interfaceC6123mk4;
        String strC;
        C2527Yh1 c2527Yh2;
        float f;
        float f2;
        float f3;
        long j;
        int i;
        String strA;
        String strA2;
        InterfaceC6123mk1 interfaceC6123mk5;
        C6536oI c6536oI3;
        MP mp;
        float f4;
        C1309Mp c1309Mp;
        C7639sQ c7639sQ2;
        String str2;
        C3653dX1 c3653dX2;
        C6986pz0 c6986pz0G;
        InterfaceC5041ii interfaceC5041ii2;
        boolean z;
        float f5;
        C2527Yh1 c2527Yh3;
        float f6;
        MM mmA;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        InterfaceC5041ii interfaceC5041ii3;
        Iterator it;
        EnumC2746a8 enumC2746a9;
        boolean z2;
        int i3;
        InterfaceC3170bi1 interfaceC3170bi1F;
        C7639sQ c7639sQ3;
        Iterator it2;
        float f7;
        C2527Yh1 c2527Yh4;
        float f8;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        WU wu2;
        float f9;
        C1309Mp c1309Mp2;
        C3118bX1 c3118bX1B;
        int i4;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        C4643hD0 c4643hD0;
        MP mp2;
        String str3;
        ZA2 za2G;
        long j2;
        String str4;
        this = this;
        C7639sQ c7639sQ4 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
            c7639sQ4.V();
        } else {
            boolean zL = AbstractC6827pN2.l(this.S);
            InterfaceC6123mk1 interfaceC6123mk6 = this.T;
            EnumC2746a8 enumC2746a8C = zL ? null : AbstractC9450z93.c((String) interfaceC6123mk6.getValue());
            String strI = AbstractC5952m63.i(R.string.settings_voice_brain_custom, c7639sQ4);
            c7639sQ4.b0(562883535);
            Object objQ = c7639sQ4.Q();
            C6536oI c6536oI4 = C6300nQ.a;
            if (objQ == c6536oI4) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ4.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objQ;
            c7639sQ4.r(false);
            boolean zG = AbstractC6647oh3.g();
            C3653dX1 c3653dX3 = C3653dX1.a;
            WU wu3 = this.V;
            InterfaceC0035Ai0 interfaceC0035Ai2 = this.a0;
            EnumC2746a8 enumC2746a10 = enumC2746a8C;
            C2527Yh1 c2527Yh5 = C2527Yh1.b;
            InterfaceC5041ii interfaceC5041ii4 = c7639sQ4.a;
            if (zG) {
                c7639sQ4.b0(269684920);
                InterfaceC3170bi1 interfaceC3170bi1B = a.b(d.f(d.d(c2527Yh5, 1.0f), 60), new MH(KH.R, 22, e(interfaceC6123mk7)));
                c7639sQ4.b0(562898141);
                Object objQ2 = c7639sQ4.Q();
                if (objQ2 == c6536oI4) {
                    objQ2 = new C5372jx2(interfaceC6123mk7, 6);
                    c7639sQ4.l0(objQ2);
                }
                c7639sQ4.r(false);
                float f10 = 12;
                float f11 = 16;
                InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.a.e(interfaceC3170bi1B, false, null, null, (InterfaceC0035Ai0) objQ2, 7), f10, 0.0f, f11, 0.0f, 10);
                C1309Mp c1309Mp3 = C8289uq0.Y;
                C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp3, c7639sQ4, 48);
                int i5 = c7639sQ4.P;
                AB1 ab1N3 = c7639sQ4.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ4, interfaceC3170bi1Q);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                if (!(interfaceC5041ii4 instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ4.f0();
                if (c7639sQ4.O) {
                    c7639sQ4.m(c4643hD1);
                } else {
                    c7639sQ4.o0();
                }
                MP mp3 = C4962iQ.f;
                Ve3.g(c7639sQ4, mp3, c3118bX1B2);
                MP mp4 = C4962iQ.e;
                Ve3.g(c7639sQ4, mp4, ab1N3);
                MP mp5 = C4962iQ.g;
                if (c7639sQ4.O) {
                    c6536oI3 = c6536oI4;
                } else {
                    c6536oI3 = c6536oI4;
                    if (!AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i5))) {
                    }
                    mp = C4962iQ.d;
                    Ve3.g(c7639sQ4, mp, interfaceC3170bi1C3);
                    f4 = 14;
                    c6536oI = c6536oI3;
                    c1309Mp = c1309Mp3;
                    c7639sQ2 = c7639sQ4;
                    ZH.c(AbstractC5030if3.e(), 38, f4, false, false, 20, c7639sQ4, 197040, 24);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh5, f10));
                    enumC2746a8 = enumC2746a10;
                    if (enumC2746a8 != null || (str2 = enumC2746a8.O) == null) {
                        str2 = strI;
                    }
                    c3653dX2 = c3653dX3;
                    DA2.b(str2, c3653dX3.a(true), AbstractC8407vH.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(16.0f, C1794Rg0.X, 0.0f), c7639sQ2, 0, 0, 65528);
                    if (e(interfaceC6123mk7)) {
                        c6986pz0G = AbstractC6726p03.F();
                    } else {
                        c6986pz0G = AbstractC6726p03.G();
                    }
                    AbstractC3760dw0.a(c6986pz0G, null, null, AbstractC8407vH.a(), c7639sQ2, 48, 4);
                    c7639sQ2.r(true);
                    if (e(interfaceC6123mk7)) {
                        f5 = f4;
                        c2527Yh3 = c2527Yh5;
                        f6 = 8;
                        InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(AbstractC6647oh3.f(AbstractC9355yo2.f(c2527Yh3, f5, c7639sQ2, c2527Yh3, 1.0f), KH.T, 24), f6);
                        mmA = KM.a(AbstractC8255ui.g(4), C8289uq0.a0, c7639sQ2, 6);
                        i2 = c7639sQ2.P;
                        ab1N = c7639sQ2.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1M);
                        interfaceC5041ii3 = interfaceC5041ii4;
                        if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ2.f0();
                        if (c7639sQ2.O) {
                            c7639sQ2.m(c4643hD1);
                        } else {
                            c7639sQ2.o0();
                        }
                        Ve3.g(c7639sQ2, mp3, mmA);
                        Ve3.g(c7639sQ2, mp4, ab1N);
                        if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                            AbstractC6494o8.n(i2, c7639sQ2, i2, mp5);
                        }
                        Ve3.g(c7639sQ2, mp, interfaceC3170bi1C);
                        ArrayList arrayListC0 = AbstractC6552oM.c0(Collections.singletonList(null), AbstractC6827pN2.a);
                        c7639sQ2.b0(-1465977254);
                        it = arrayListC0.iterator();
                        while (it.hasNext()) {
                            enumC2746a9 = (EnumC2746a8) it.next();
                            if (enumC2746a9 == enumC2746a8) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh3, 1.0f);
                            if (z2) {
                                i3 = 46;
                            } else {
                                i3 = 44;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1F2 = d.f(interfaceC3170bi1D, i3);
                            if (z2) {
                                interfaceC3170bi1F = AbstractC6647oh3.f(c2527Yh3, KH.S, f11);
                            } else {
                                interfaceC3170bi1F = c2527Yh3;
                            }
                            c7639sQ3 = c7639sQ2;
                            it2 = it;
                            f7 = f11;
                            c2527Yh4 = c2527Yh3;
                            f8 = f6;
                            interfaceC0035Ai1 = interfaceC0035Ai2;
                            wu2 = wu3;
                            InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(interfaceC3170bi1F2.k(interfaceC3170bi1F), false, null, null, new C2001Tg(enumC2746a9, enumC2746a8, this.U, (C3639dU) wu3, interfaceC6123mk7, this.S, this.T, this.W, this.X, this.Y, this.Z, (C1833Rq) interfaceC0035Ai2, this.b0), 7);
                            if (z2) {
                                f9 = f8;
                            } else {
                                f9 = f5;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1Q2 = androidx.compose.foundation.layout.a.q(interfaceC3170bi1E, f5, 0.0f, f9, 0.0f, 10);
                            c1309Mp2 = c1309Mp;
                            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp2, c7639sQ3, 48);
                            i4 = c7639sQ3.P;
                            ab1N2 = c7639sQ3.n();
                            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1Q2);
                            InterfaceC5228jQ.g.getClass();
                            c4643hD0 = C4962iQ.b;
                            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ3.f0();
                            if (c7639sQ3.O) {
                                c7639sQ3.m(c4643hD0);
                            } else {
                                c7639sQ3.o0();
                            }
                            Ve3.g(c7639sQ3, C4962iQ.f, c3118bX1B);
                            Ve3.g(c7639sQ3, C4962iQ.e, ab1N2);
                            mp2 = C4962iQ.g;
                            if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i4))) {
                                AbstractC6494o8.n(i4, c7639sQ3, i4, mp2);
                            }
                            Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C2);
                            if (enumC2746a9 != null || (str4 = enumC2746a9.O) == null) {
                                str3 = strI;
                            } else {
                                str3 = str4;
                            }
                            if (z2) {
                                za2G = ZA2.b(C8289uq0.G(15.0f, C1794Rg0.W, 0.0f), 0L, 0L, C1794Rg0.X, null, null, null, 0L, null, 0, 0L, null, null, 16777211);
                            } else {
                                za2G = C8289uq0.G(15.0f, C1794Rg0.W, 0.0f);
                            }
                            ZA2 za2 = za2G;
                            if (z2) {
                                j2 = KH.S.a().d;
                            } else if (AbstractC6647oh3.h()) {
                                j2 = JH.g;
                            } else {
                                j2 = NH.g;
                            }
                            C3653dX1 c3653dX4 = c3653dX2;
                            InterfaceC5041ii interfaceC5041ii5 = interfaceC5041ii3;
                            float f12 = f5;
                            DA2.b(str3, c3653dX4.a(true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ3, 0, 0, 65528);
                            c7639sQ3.b0(-414838161);
                            if (z2) {
                                ZH.h(true, 28, null, c7639sQ3, 54, 4);
                            }
                            c7639sQ3.r(false);
                            c7639sQ3.r(true);
                            c7639sQ2 = c7639sQ3;
                            c2527Yh3 = c2527Yh4;
                            c1309Mp = c1309Mp2;
                            interfaceC5041ii3 = interfaceC5041ii5;
                            f11 = f7;
                            f6 = f8;
                            f5 = f12;
                            interfaceC0035Ai2 = interfaceC0035Ai1;
                            wu3 = wu2;
                            c3653dX2 = c3653dX4;
                            it = it2;
                        }
                        c7639sQ = c7639sQ2;
                        wu = wu3;
                        interfaceC0035Ai0 = interfaceC0035Ai2;
                        c2527Yh1 = c2527Yh3;
                        interfaceC5041ii2 = interfaceC5041ii3;
                        c3653dX1 = c3653dX2;
                        z = false;
                        c7639sQ.r(false);
                        c7639sQ.r(true);
                    } else {
                        c7639sQ = c7639sQ2;
                        wu = wu3;
                        interfaceC0035Ai0 = interfaceC0035Ai2;
                        interfaceC5041ii2 = interfaceC5041ii4;
                        c3653dX1 = c3653dX2;
                        c2527Yh1 = c2527Yh5;
                        z = false;
                    }
                    c7639sQ.r(z);
                    interfaceC5041ii = interfaceC5041ii2;
                }
                AbstractC6494o8.n(i5, c7639sQ4, i5, mp5);
                mp = C4962iQ.d;
                Ve3.g(c7639sQ4, mp, interfaceC3170bi1C3);
                f4 = 14;
                c6536oI = c6536oI3;
                c1309Mp = c1309Mp3;
                c7639sQ2 = c7639sQ4;
                ZH.c(AbstractC5030if3.e(), 38, f4, false, false, 20, c7639sQ4, 197040, 24);
                AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh5, f10));
                enumC2746a8 = enumC2746a10;
                if (enumC2746a8 != null) {
                    str2 = strI;
                } else {
                    str2 = strI;
                }
                c3653dX2 = c3653dX3;
                DA2.b(str2, c3653dX3.a(true), AbstractC8407vH.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(16.0f, C1794Rg0.X, 0.0f), c7639sQ2, 0, 0, 65528);
                if (e(interfaceC6123mk7)) {
                    c6986pz0G = AbstractC6726p03.F();
                } else {
                    c6986pz0G = AbstractC6726p03.G();
                }
                AbstractC3760dw0.a(c6986pz0G, null, null, AbstractC8407vH.a(), c7639sQ2, 48, 4);
                c7639sQ2.r(true);
                if (e(interfaceC6123mk7)) {
                    f5 = f4;
                    c2527Yh3 = c2527Yh5;
                    f6 = 8;
                    InterfaceC3170bi1 interfaceC3170bi1M2 = androidx.compose.foundation.layout.a.m(AbstractC6647oh3.f(AbstractC9355yo2.f(c2527Yh3, f5, c7639sQ2, c2527Yh3, 1.0f), KH.T, 24), f6);
                    mmA = KM.a(AbstractC8255ui.g(4), C8289uq0.a0, c7639sQ2, 6);
                    i2 = c7639sQ2.P;
                    ab1N = c7639sQ2.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1M2);
                    interfaceC5041ii3 = interfaceC5041ii4;
                    if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp3, mmA);
                    Ve3.g(c7639sQ2, mp4, ab1N);
                    if (c7639sQ2.O) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp5);
                    } else {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp5);
                    }
                    Ve3.g(c7639sQ2, mp, interfaceC3170bi1C);
                    ArrayList arrayListC1 = AbstractC6552oM.c0(Collections.singletonList(null), AbstractC6827pN2.a);
                    c7639sQ2.b0(-1465977254);
                    it = arrayListC1.iterator();
                    while (it.hasNext()) {
                        enumC2746a9 = (EnumC2746a8) it.next();
                        if (enumC2746a9 == enumC2746a8) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh3, 1.0f);
                        if (z2) {
                            i3 = 46;
                        } else {
                            i3 = 44;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1F3 = d.f(interfaceC3170bi1D2, i3);
                        if (z2) {
                            interfaceC3170bi1F = AbstractC6647oh3.f(c2527Yh3, KH.S, f11);
                        } else {
                            interfaceC3170bi1F = c2527Yh3;
                        }
                        c7639sQ3 = c7639sQ2;
                        it2 = it;
                        f7 = f11;
                        c2527Yh4 = c2527Yh3;
                        f8 = f6;
                        interfaceC0035Ai1 = interfaceC0035Ai2;
                        wu2 = wu3;
                        InterfaceC3170bi1 interfaceC3170bi1E2 = androidx.compose.foundation.a.e(interfaceC3170bi1F3.k(interfaceC3170bi1F), false, null, null, new C2001Tg(enumC2746a9, enumC2746a8, this.U, (C3639dU) wu3, interfaceC6123mk7, this.S, this.T, this.W, this.X, this.Y, this.Z, (C1833Rq) interfaceC0035Ai2, this.b0), 7);
                        if (z2) {
                            f9 = f8;
                        } else {
                            f9 = f5;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1Q3 = androidx.compose.foundation.layout.a.q(interfaceC3170bi1E2, f5, 0.0f, f9, 0.0f, 10);
                        c1309Mp2 = c1309Mp;
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp2, c7639sQ3, 48);
                        i4 = c7639sQ3.P;
                        ab1N2 = c7639sQ3.n();
                        interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1Q3);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ3.f0();
                        if (c7639sQ3.O) {
                            c7639sQ3.m(c4643hD0);
                        } else {
                            c7639sQ3.o0();
                        }
                        Ve3.g(c7639sQ3, C4962iQ.f, c3118bX1B);
                        Ve3.g(c7639sQ3, C4962iQ.e, ab1N2);
                        mp2 = C4962iQ.g;
                        if (c7639sQ3.O) {
                            AbstractC6494o8.n(i4, c7639sQ3, i4, mp2);
                        } else {
                            AbstractC6494o8.n(i4, c7639sQ3, i4, mp2);
                        }
                        Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C2);
                        if (enumC2746a9 != null) {
                            str3 = strI;
                        } else {
                            str3 = strI;
                        }
                        if (z2) {
                            za2G = ZA2.b(C8289uq0.G(15.0f, C1794Rg0.W, 0.0f), 0L, 0L, C1794Rg0.X, null, null, null, 0L, null, 0, 0L, null, null, 16777211);
                        } else {
                            za2G = C8289uq0.G(15.0f, C1794Rg0.W, 0.0f);
                        }
                        ZA2 za3 = za2G;
                        if (z2) {
                            j2 = KH.S.a().d;
                        } else if (AbstractC6647oh3.h()) {
                            j2 = JH.g;
                        } else {
                            j2 = NH.g;
                        }
                        C3653dX1 c3653dX5 = c3653dX2;
                        InterfaceC5041ii interfaceC5041ii6 = interfaceC5041ii3;
                        float f13 = f5;
                        DA2.b(str3, c3653dX5.a(true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za3, c7639sQ3, 0, 0, 65528);
                        c7639sQ3.b0(-414838161);
                        if (z2) {
                            ZH.h(true, 28, null, c7639sQ3, 54, 4);
                        }
                        c7639sQ3.r(false);
                        c7639sQ3.r(true);
                        c7639sQ2 = c7639sQ3;
                        c2527Yh3 = c2527Yh4;
                        c1309Mp = c1309Mp2;
                        interfaceC5041ii3 = interfaceC5041ii6;
                        f11 = f7;
                        f6 = f8;
                        f5 = f13;
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        wu3 = wu2;
                        c3653dX2 = c3653dX5;
                        it = it2;
                    }
                    c7639sQ = c7639sQ2;
                    wu = wu3;
                    interfaceC0035Ai0 = interfaceC0035Ai2;
                    c2527Yh1 = c2527Yh3;
                    interfaceC5041ii2 = interfaceC5041ii3;
                    c3653dX1 = c3653dX2;
                    z = false;
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                } else {
                    c7639sQ = c7639sQ2;
                    wu = wu3;
                    interfaceC0035Ai0 = interfaceC0035Ai2;
                    interfaceC5041ii2 = interfaceC5041ii4;
                    c3653dX1 = c3653dX2;
                    c2527Yh1 = c2527Yh5;
                    z = false;
                }
                c7639sQ.r(z);
                interfaceC5041ii = interfaceC5041ii2;
            } else {
                enumC2746a8 = enumC2746a10;
                wu = wu3;
                interfaceC0035Ai0 = interfaceC0035Ai2;
                c3653dX1 = c3653dX3;
                c2527Yh1 = c2527Yh5;
                c7639sQ = c7639sQ4;
                c7639sQ.b0(563001737);
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                int i6 = c7639sQ.P;
                AB1 ab1N4 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD2 = C4962iQ.b;
                if (!(interfaceC5041ii4 instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N4);
                MP mp6 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp6);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C4);
                if (enumC2746a8 == null || (str = enumC2746a8.O) == null) {
                    str = strI;
                }
                String str5 = str + "  ▾";
                c7639sQ.b0(-1465902725);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI4) {
                    interfaceC6123mk1 = interfaceC6123mk7;
                    objQ3 = new C5372jx2(interfaceC6123mk1, 8);
                    c7639sQ.l0(objQ3);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk7;
                }
                c7639sQ.r(false);
                InterfaceC6123mk1 interfaceC6123mk8 = interfaceC6123mk1;
                AbstractC3248c11.c(str5, (InterfaceC0035Ai0) objQ3, d.d(c2527Yh1, 1.0f), null, false, 0L, c7639sQ, 432, 56);
                boolean zE = e(interfaceC6123mk8);
                c7639sQ.b0(-1465898116);
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI4) {
                    interfaceC6123mk2 = interfaceC6123mk8;
                    objQ4 = new C5372jx2(interfaceC6123mk2, 9);
                    c7639sQ.l0(objQ4);
                } else {
                    interfaceC6123mk2 = interfaceC6123mk8;
                }
                c7639sQ.r(false);
                interfaceC5041ii = interfaceC5041ii4;
                c6536oI = c6536oI4;
                AbstractC0630Gb.a(zE, (InterfaceC0035Ai0) objQ4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ZF2.m(357063496, c7639sQ, new C4670hK(enumC2746a8, this.U, (C3639dU) wu, interfaceC6123mk2, this.S, this.T, this.W, this.X, this.Y, this.Z, (C1833Rq) interfaceC0035Ai0, this.b0, strI)), c7639sQ, 48, 48, 2044);
                c7639sQ.r(true);
                c7639sQ.r(false);
            }
            c7639sQ.b0(563054867);
            if (enumC2746a8 == EnumC2746a8.S) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC6647oh3.g() ? 14 : 12));
                AbstractC6827pN2.m((SE1) ((InterfaceC6123mk1) this.c0).getValue(), c7639sQ, 0);
                c7639sQ.r(false);
            } else {
                c7639sQ.r(false);
                c7639sQ.b0(563066802);
                InterfaceC6123mk1 interfaceC6123mk9 = this.Y;
                InterfaceC6123mk1 interfaceC6123mk10 = this.X;
                if (enumC2746a8 == null) {
                    AbstractC2904ai3.b(0, 2, c7639sQ, null, PU1.d(c2527Yh1, 10, c7639sQ, R.string.settings_voice_brain_server_url, c7639sQ));
                    String str6 = (String) interfaceC6123mk6.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
                    InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, 1.0f);
                    c7639sQ.b0(563073986);
                    Object objQ5 = c7639sQ.Q();
                    C6536oI c6536oI5 = c6536oI;
                    if (objQ5 == c6536oI5) {
                        interfaceC6123mk5 = interfaceC6123mk6;
                        objQ5 = new G82(interfaceC6123mk5, interfaceC6123mk10, interfaceC6123mk9, 1);
                        c7639sQ.l0(objQ5);
                    } else {
                        interfaceC6123mk5 = interfaceC6123mk6;
                    }
                    c7639sQ.r(false);
                    interfaceC6123mk3 = interfaceC6123mk5;
                    c6536oI2 = c6536oI5;
                    IH.i(str6, (InterfaceC0139Bi0) objQ5, interfaceC3170bi1D3, false, false, null, null, NP.a, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ, 12583344, 12582912, 0, 1965944);
                } else {
                    interfaceC6123mk3 = interfaceC6123mk6;
                    c6536oI2 = c6536oI;
                }
                c7639sQ.r(false);
                float f14 = 10;
                AbstractC2904ai3.b(0, 2, c7639sQ, null, PU1.d(c2527Yh1, f14, c7639sQ, R.string.settings_voice_brain_model, c7639sQ));
                InterfaceC6123mk1 interfaceC6123mk11 = this.W;
                String str7 = (String) interfaceC6123mk11.getValue();
                C1041Jz2 c1041Jz2N2 = AbstractC2904ai3.n(c7639sQ);
                InterfaceC3170bi1 interfaceC3170bi1D4 = d.d(c2527Yh1, 1.0f);
                c7639sQ.b0(563103539);
                Object objQ6 = c7639sQ.Q();
                InterfaceC6123mk1 interfaceC6123mk12 = this.d0;
                C6536oI c6536oI6 = c6536oI2;
                if (objQ6 == c6536oI6) {
                    interfaceC6123mk4 = interfaceC6123mk9;
                    HD1 hd1 = new HD1(interfaceC6123mk11, interfaceC6123mk10, interfaceC6123mk4, interfaceC6123mk12, 2);
                    c7639sQ.l0(hd1);
                    objQ6 = hd1;
                } else {
                    interfaceC6123mk4 = interfaceC6123mk9;
                }
                c7639sQ.r(false);
                InterfaceC6123mk1 interfaceC6123mk13 = interfaceC6123mk3;
                InterfaceC6123mk1 interfaceC6123mk14 = interfaceC6123mk4;
                IH.i(str7, (InterfaceC0139Bi0) objQ6, interfaceC3170bi1D4, false, false, null, null, ZF2.m(1527930232, c7639sQ, new GA1(8, enumC2746a8, interfaceC6123mk13)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N2, c7639sQ, 12583344, 12582912, 0, 1965944);
                c7639sQ.b0(563124640);
                if (this.P) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    InterfaceC6123mk1 interfaceC6123mk15 = this.e0;
                    C2221Vj c2221Vj = (C2221Vj) interfaceC6123mk15.getValue();
                    CG2 cg2 = this.Q;
                    if (c2221Vj != null) {
                        String str8 = c2221Vj.a;
                        strA = AbstractC8011tn2.o(str8) ? cg2.a(new Object[0], R.string.settings_voice_auto_not_picked) : cg2.a(new Object[]{str8}, R.string.settings_voice_auto_named);
                    }
                    C2221Vj c2221Vj2 = (C2221Vj) interfaceC6123mk15.getValue();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (c2221Vj2 == null || AbstractC8011tn2.o(c2221Vj2.a)) {
                        strA2 = cg2.a(new Object[0], R.string.settings_voice_auto_age_unpicked);
                    } else {
                        long j3 = c2221Vj2.b;
                        if (j3 <= 0) {
                            strA2 = cg2.a(new Object[0], R.string.settings_voice_auto_age_untested);
                        } else {
                            long jC = AbstractC9316yf3.c((jCurrentTimeMillis - j3) / 60000, 0L);
                            if (jC < 2) {
                                strA2 = cg2.a(new Object[0], R.string.settings_voice_auto_age_now);
                            } else {
                                strA2 = jC < 120 ? cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_auto_age_min) : cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_auto_age_hours);
                            }
                        }
                    }
                    String strJ = AbstractC5952m63.j(R.string.settings_voice_auto_line, new Object[]{strA, strA2}, c7639sQ);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                float f15 = 6;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f15));
                InterfaceC6123mk1 interfaceC6123mk16 = this.f0;
                AbstractC3248c11.c(AbstractC5952m63.i(((Boolean) interfaceC6123mk16.getValue()).booleanValue() ? R.string.settings_voice_common_loading : R.string.settings_voice_brain_pick_list, c7639sQ), new C2239Vn1((C3639dU) wu, this.f0, this.g0, this.U, this.T, this.W, this.Z, 1), null, null, !((Boolean) interfaceC6123mk16.getValue()).booleanValue() && (AbstractC8011tn2.o((String) interfaceC6123mk13.getValue()) ^ true), 0L, c7639sQ, 0, 44);
                int i7 = 2;
                AbstractC2904ai3.b(0, 2, c7639sQ, null, PU1.d(c2527Yh1, f14, c7639sQ, R.string.settings_voice_brain_api_key, c7639sQ));
                InterfaceC6123mk1 interfaceC6123mk17 = this.g0;
                String str9 = (String) interfaceC6123mk17.getValue();
                c7639sQ.b0(563169089);
                Object objQ7 = c7639sQ.Q();
                if (objQ7 == c6536oI6) {
                    objQ7 = new G82(interfaceC6123mk17, interfaceC6123mk10, interfaceC6123mk14, i7);
                    c7639sQ.l0(objQ7);
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ7;
                c7639sQ.r(false);
                if (AbstractC8011tn2.o((String) interfaceC6123mk17.getValue())) {
                    InterfaceC6123mk1 interfaceC6123mk18 = this.h0;
                    if (!AbstractC8011tn2.o((String) interfaceC6123mk18.getValue())) {
                        c7639sQ.b0(563173646);
                        strC = AbstractC5952m63.j(R.string.settings_voice_common_key_saved, new Object[]{(String) interfaceC6123mk18.getValue()}, c7639sQ);
                        c7639sQ.r(false);
                    } else {
                        strC = PU1.c(c7639sQ, 563176291, R.string.settings_voice_brain_key_hint, c7639sQ, false);
                    }
                } else {
                    strC = PU1.c(c7639sQ, 563176291, R.string.settings_voice_brain_key_hint, c7639sQ, false);
                }
                AbstractC4510gi3.e(str9, interfaceC0139Bi0, strC, false, SK2.R, c7639sQ, 27696);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC6647oh3.g() ? 16 : f14));
                Ki3 ki3 = AbstractC8255ui.a;
                if (AbstractC6647oh3.g()) {
                    f14 = 12;
                }
                C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.g(f14), C8289uq0.X, c7639sQ, 0);
                int i8 = c7639sQ.P;
                AB1 ab1N5 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD3 = C4962iQ.b;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD3);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B3);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N5);
                MP mp7 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp7);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C5);
                boolean zBooleanValue = ((Boolean) interfaceC6123mk10.getValue()).booleanValue();
                InterfaceC6123mk1 interfaceC6123mk19 = this.i0;
                boolean z3 = !((Boolean) interfaceC6123mk19.getValue()).booleanValue();
                C3653dX1 c3653dX6 = c3653dX1;
                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC6647oh3.g() ? c3653dX6.a(true) : c2527Yh1;
                C3639dU c3639dU = (C3639dU) wu;
                C1833Rq c1833Rq = (C1833Rq) interfaceC0035Ai0;
                Context context = this.U;
                boolean z4 = this.P;
                InterfaceC6123mk1 interfaceC6123mk20 = this.T;
                InterfaceC6123mk1 interfaceC6123mk21 = this.W;
                InterfaceC6123mk1 interfaceC6123mk22 = this.j0;
                InterfaceC6123mk1 interfaceC6123mk23 = this.g0;
                C2527Yh1 c2527Yh6 = c2527Yh1;
                InterfaceC6123mk1 interfaceC6123mk24 = this.b0;
                InterfaceC6123mk1 interfaceC6123mk25 = this.k0;
                InterfaceC6123mk1 interfaceC6123mk26 = this.d0;
                CG2 cg3 = this.Q;
                S72 s72 = this.l0;
                InterfaceC6123mk1 interfaceC6123mk27 = this.e0;
                C5412k6 c5412k6 = this.R;
                AbstractC4510gi3.d(zBooleanValue, z3, interfaceC3170bi1A, new KM2(context, z4, c3639dU, interfaceC6123mk20, interfaceC6123mk21, interfaceC6123mk22, interfaceC6123mk23, interfaceC6123mk10, c1833Rq, interfaceC6123mk24, interfaceC6123mk25, interfaceC6123mk26, cg3, s72, interfaceC6123mk27, c5412k6, interfaceC6123mk19, this.h0, this.m0), c7639sQ, 0, 0);
                InterfaceC6123mk1 interfaceC6123mk28 = this.n0;
                AbstractC3248c11.c(AbstractC5952m63.i((((Boolean) interfaceC6123mk28.getValue()).booleanValue() || (z4 && ((Boolean) interfaceC6123mk25.getValue()).booleanValue())) ? R.string.settings_voice_common_testing : R.string.settings_voice_common_test, c7639sQ), new NM2(z4, c3639dU, this.Y, interfaceC6123mk25, interfaceC6123mk26, cg3, s72, context, interfaceC6123mk23, interfaceC6123mk20, interfaceC6123mk27, interfaceC6123mk24, interfaceC6123mk28, c5412k6, interfaceC6123mk21, c1833Rq), AbstractC6647oh3.g() ? c3653dX6.a(true) : c2527Yh6, AbstractC6647oh3.g() ? AbstractC6726p03.f0() : null, (((Boolean) interfaceC6123mk28.getValue()).booleanValue() || (z4 && ((Boolean) interfaceC6123mk25.getValue()).booleanValue())) ? false : true, 0L, c7639sQ, 0, 32);
                if (((Boolean) AbstractC6494o8.h(c7639sQ, true, 563368624, interfaceC6123mk19)).booleanValue()) {
                    String strI2 = AbstractC5952m63.i(R.string.settings_voice_brain_locking, c7639sQ);
                    f2 = 18.0f;
                    f3 = 13.0f;
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI2, androidx.compose.foundation.layout.a.q(c2527Yh6, 0.0f, 8, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 48, 0, 65528);
                    c2527Yh2 = c2527Yh6;
                    f = f15;
                    String strD = PU1.d(c2527Yh2, f, c7639sQ, R.string.settings_voice_common_cancel, c7639sQ);
                    c7639sQ.b0(563384578);
                    Object objQ8 = c7639sQ.Q();
                    if (objQ8 == c6536oI6) {
                        objQ8 = new C5372jx2(this.m0, 7);
                        c7639sQ.l0(objQ8);
                    }
                    c7639sQ.r(false);
                    AbstractC3248c11.c(strD, (InterfaceC0035Ai0) objQ8, null, null, true, 0L, c7639sQ, 24624, 44);
                } else {
                    c2527Yh2 = c2527Yh6;
                    f = f15;
                    f2 = 18.0f;
                    f3 = 13.0f;
                }
                c7639sQ.r(false);
                String str10 = (String) this.j0.getValue();
                c7639sQ.b0(563386328);
                if (str10 != null) {
                    ZA2 za2B2 = C6536oI.b0(f3, f2, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(str10, androidx.compose.foundation.layout.a.q(c2527Yh2, 0.0f, 8, 0.0f, 0.0f, 13), C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 48, 0, 65528);
                }
                c7639sQ.r(false);
                T7 t7 = (T7) interfaceC6123mk14.getValue();
                if (t7 == null) {
                    t7 = (T7) interfaceC6123mk12.getValue();
                }
                c7639sQ.b0(563392073);
                if (t7 != null) {
                    ZA2 za2B3 = C6536oI.b0(f3, f2, C1794Rg0.T, 0.0f);
                    if (t7.a) {
                        C4506gi.a.a();
                        j = C4506gi.c().n;
                    } else {
                        C4506gi.a.a();
                        j = C4506gi.c().o;
                    }
                    DA2.b(t7.b, androidx.compose.foundation.layout.a.q(c2527Yh2, 0.0f, 8, 0.0f, 0.0f, 13), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ, 48, 0, 65528);
                }
                c7639sQ.r(false);
                AbstractC2904ai3.f(null, c7639sQ, 0);
                String strI3 = AbstractC5952m63.i(R.string.settings_voice_brain_think, c7639sQ);
                C5412k6 c5412k7 = this.R;
                boolean z5 = c5412k7.e;
                C1833Rq c1833Rq2 = (C1833Rq) interfaceC0035Ai0;
                Context context2 = this.U;
                InterfaceC6123mk1 interfaceC6123mk29 = this.b0;
                AbstractC2904ai3.k(strI3, z5, new C8369v8(context2, c1833Rq2, interfaceC6123mk29, 1), null, null, false, "voice_engine.thinking", c7639sQ, 1572864, 56);
                List list = AbstractC2110Uh0.a;
                if (AbstractC2110Uh0.c(c5412k7.b)) {
                    int[] iArrD = AbstractC0094Ax.D(2);
                    int length = iArrD.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            i = 0;
                            break;
                        }
                        i = iArrD[i9];
                        if (PU1.a(i).equals(c5412k7.m)) {
                            break;
                        }
                        i9++;
                    }
                    int i10 = i == 0 ? 1 : i;
                    AbstractC2904ai3.f(null, c7639sQ, 0);
                    AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_voice_routing_title, c7639sQ));
                    AbstractC2904ai3.e(AbstractC5952m63.i(R.string.settings_voice_routing_fastest, c7639sQ), null, i10 == 1, new OM2(i10, context2, c1833Rq2, interfaceC6123mk29, 0), null, false, null, null, false, null, "voice_engine.brain", c7639sQ, 48, 6, 1008);
                    AbstractC2904ai3.e(PU1.d(c2527Yh2, f, c7639sQ, R.string.settings_voice_routing_default, c7639sQ), null, i10 == 2, new OM2(i10, context2, c1833Rq2, interfaceC6123mk29, 1), null, false, null, null, false, null, "voice_engine.brain", c7639sQ, 48, 6, 1008);
                }
            }
        }
        return UG2.a;
    }
}

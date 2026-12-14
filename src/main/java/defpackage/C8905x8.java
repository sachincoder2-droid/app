package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: x8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8905x8 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8905x8(int i, Set set, Set set2, FT0 ft0, ZR0 zr0, ArrayList arrayList, int i2) {
        super(3);
        this.Q = i;
        this.S = set;
        this.T = set2;
        this.U = ft0;
        this.V = zr0;
        this.W = arrayList;
        this.R = i2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:103:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:104:0x0675  */
    /* JADX WARN: Code duplicated, block: B:106:0x067f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:83:0x030f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0316  */
    /* JADX WARN: Code duplicated, block: B:86:0x031a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0335  */
    /* JADX WARN: Code duplicated, block: B:95:0x0345  */
    /* JADX WARN: Code duplicated, block: B:98:0x05db  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object obj4;
        MP mp;
        KF0 kf0;
        C3118bX1 c3118bX1B;
        int i;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C6986pz0 c6986pz0B;
        float f;
        ZA2 za2G;
        long jD;
        long j;
        Object obj5;
        UG2 ug2 = UG2.a;
        Object obj6 = this.U;
        Object obj7 = this.S;
        int i2 = this.R;
        Object obj8 = this.W;
        Object obj9 = this.V;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        Object obj10 = this.T;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                    return ug2;
                }
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj6;
                Ve3.a((S72) obj7, (C5412k6) obj10, this.Q, (KF0) interfaceC0035Ai0, c7639sQ, 3080);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC6647oh3.g() ? 12 : 6));
                c7639sQ.b0(-1117751395);
                boolean zG = AbstractC6647oh3.g();
                C5412k6 c5412k6 = (C5412k6) obj10;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj8;
                Context context = (Context) obj9;
                InterfaceC5041ii interfaceC5041ii = c7639sQ.a;
                if (!zG) {
                    c7639sQ.r(false);
                    KF0 kf1 = (KF0) interfaceC0035Ai0;
                    AbstractC2904ai3.e("Gemini voice", null, i2 == 1, new C8101u8(context, kf1, 1), null, false, null, null, false, null, "voice_engine.mouth", c7639sQ, 54, 6, 1008);
                    float f2 = 8;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(f2), C8289uq0.X, c7639sQ, 6);
                    int i3 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B2);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp2);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                    c7639sQ.b0(-1617209962);
                    EnumC2427Xi1[] enumC2427Xi1ArrValues = EnumC2427Xi1.values();
                    int length = enumC2427Xi1ArrValues.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        EnumC2427Xi1 enumC2427Xi1 = enumC2427Xi1ArrValues[i4];
                        String str = enumC2427Xi1.P;
                        boolean z = ((EnumC2427Xi1) interfaceC6123mk1.getValue()) == enumC2427Xi1;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        G93.b(str, z, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), new C8637w8(context, enumC2427Xi1, kf1, interfaceC6123mk1, 0), c7639sQ, 0);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    AbstractC9301yc3.b(c5412k6, kf1, c7639sQ, 0);
                    return ug2;
                }
                boolean z2 = i2 == 1;
                float f3 = 14;
                InterfaceC3170bi1 interfaceC3170bi1P = a.p(AbstractC6647oh3.f(d.d(c2527Yh1, 1.0f), z2 ? KH.S : KH.R, 24), f3, 10, f3, f3);
                MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                int i5 = c7639sQ.P;
                AB1 ab1N3 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                boolean z3 = interfaceC5041ii instanceof InterfaceC5041ii;
                if (!z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                MP mp3 = C4962iQ.f;
                Ve3.g(c7639sQ, mp3, mmA);
                MP mp4 = C4962iQ.e;
                Ve3.g(c7639sQ, mp4, ab1N3);
                MP mp5 = C4962iQ.g;
                if (!c7639sQ.O) {
                    obj4 = "invalid weight 1.0; must be greater than zero";
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    }
                    mp = C4962iQ.d;
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                    kf0 = (KF0) interfaceC0035Ai0;
                    InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(d.h(d.d(c2527Yh1, 1.0f), 48, 0.0f, 2), false, null, null, new C8101u8(context, kf0, 0), 7);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    i = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
                    if (z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp3, c3118bX1B);
                    Ve3.g(c7639sQ, mp4, ab1N);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp5);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                    c6986pz0B = AbstractC4778hi3.b;
                    if (c6986pz0B == null) {
                        C6450nz0 c6450nz0 = new C6450nz0("Rounded.SettingsVoice", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i6 = ZJ2.a;
                        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                        C0724Gy1 c0724Gy1G = AbstractC3708dj.g(8.0f, 24.0f, 8.0f, 24.0f);
                        c0724Gy1G.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        c0724Gy1G.m(0.0f);
                        c0724Gy1G.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        c0724Gy1G.f(0.0f);
                        c0724Gy1G.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        c0724Gy1G.m(0.0f);
                        c0724Gy1G.c(7.0f, 23.55f, 7.45f, 24.0f, 8.0f, 24.0f);
                        AbstractC7896tN0.k(c0724Gy1G, 12.0f, 24.0f, 12.0f, 24.0f);
                        c0724Gy1G.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        c0724Gy1G.m(0.0f);
                        c0724Gy1G.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        c0724Gy1G.f(0.0f);
                        c0724Gy1G.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        c0724Gy1G.m(0.0f);
                        c0724Gy1G.c(11.0f, 23.55f, 11.45f, 24.0f, 12.0f, 24.0f);
                        AbstractC7896tN0.k(c0724Gy1G, 16.0f, 24.0f, 16.0f, 24.0f);
                        c0724Gy1G.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        c0724Gy1G.m(0.0f);
                        c0724Gy1G.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        c0724Gy1G.f(0.0f);
                        c0724Gy1G.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        c0724Gy1G.m(0.0f);
                        c0724Gy1G.c(15.0f, 23.55f, 15.45f, 24.0f, 16.0f, 24.0f);
                        c0724Gy1G.b();
                        c0724Gy1G.i(9.0f, 10.0f);
                        c0724Gy1G.l(4.0f);
                        c0724Gy1G.d(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
                        c0724Gy1G.k(3.0f, 1.34f, 3.0f, 3.0f);
                        c0724Gy1G.m(6.0f);
                        c0724Gy1G.d(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
                        c0724Gy1G.j(9.0f, 11.66f, 9.0f, 10.0f);
                        c0724Gy1G.b();
                        c0724Gy1G.i(17.91f, 10.0f);
                        c0724Gy1G.d(0.61f, 0.0f, 1.09f, 0.54f, 1.0f, 1.14f);
                        c0724Gy1G.d(-0.49f, 3.0f, -2.89f, 5.34f, -5.91f, 5.78f);
                        c0724Gy1G.l(19.0f);
                        c0724Gy1G.d(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        c0724Gy1G.f(0.0f);
                        c0724Gy1G.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        c0724Gy1G.m(-2.08f);
                        c0724Gy1G.d(-3.02f, -0.44f, -5.42f, -2.78f, -5.91f, -5.78f);
                        c0724Gy1G.d(-0.1f, -0.6f, 0.39f, -1.14f, 1.0f, -1.14f);
                        c0724Gy1G.f(0.0f);
                        c0724Gy1G.d(0.49f, 0.0f, 0.9f, 0.36f, 0.98f, 0.85f);
                        c0724Gy1G.c(7.48f, 13.21f, 9.53f, 15.0f, 12.0f, 15.0f);
                        c0724Gy1G.k(4.52f, -1.79f, 4.93f, -4.15f);
                        c0724Gy1G.c(17.01f, 10.36f, 17.42f, 10.0f, 17.91f, 10.0f);
                        c0724Gy1G.g(17.91f, 10.0f);
                        c0724Gy1G.b();
                        C6450nz0.a(c6450nz0, c0724Gy1G.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        c6986pz0B = c6450nz0.b();
                        AbstractC4778hi3.b = c6986pz0B;
                    }
                    ZH.c(c6986pz0B, 44, 16, z2, false, 22, c7639sQ, 197040, 16);
                    f = 12;
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                    za2G = C8289uq0.G(16.0f, C1794Rg0.X, 0.0f);
                    if (z2) {
                        jD = KH.S.a().d;
                    } else {
                        jD = AbstractC8407vH.d();
                    }
                    j = jD;
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException(obj4.toString());
                    }
                    DA2.b("Gemini voice", new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2G, c7639sQ, 6, 0, 65528);
                    ZH.h(z2, 0.0f, null, c7639sQ, 0, 6);
                    c7639sQ.r(true);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                    ZH.i(AbstractC0450Ei.Q(EnumC2427Xi1.values()), (EnumC2427Xi1) interfaceC6123mk1.getValue(), G1.h0, new C8369v8(context, kf0, interfaceC6123mk1, 0), null, c7639sQ, 392);
                    c7639sQ.r(true);
                    AbstractC9301yc3.b(c5412k6, kf0, c7639sQ, 0);
                    c7639sQ.r(false);
                    return ug2;
                }
                obj4 = "invalid weight 1.0; must be greater than zero";
                AbstractC6494o8.n(i5, c7639sQ, i5, mp5);
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                kf0 = (KF0) interfaceC0035Ai0;
                InterfaceC3170bi1 interfaceC3170bi1E2 = androidx.compose.foundation.a.e(d.h(d.d(c2527Yh1, 1.0f), 48, 0.0f, 2), false, null, null, new C8101u8(context, kf0, 0), 7);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E2);
                if (z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp3, c3118bX1B);
                Ve3.g(c7639sQ, mp4, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i, c7639sQ, i, mp5);
                } else {
                    AbstractC6494o8.n(i, c7639sQ, i, mp5);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                c6986pz0B = AbstractC4778hi3.b;
                if (c6986pz0B == null) {
                    C6450nz0 c6450nz1 = new C6450nz0("Rounded.SettingsVoice", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i7 = ZJ2.a;
                    C0453Ei2 c0453Ei3 = new C0453Ei2(C8427vM.b);
                    C0724Gy1 c0724Gy1G2 = AbstractC3708dj.g(8.0f, 24.0f, 8.0f, 24.0f);
                    c0724Gy1G2.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    c0724Gy1G2.m(0.0f);
                    c0724Gy1G2.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    c0724Gy1G2.f(0.0f);
                    c0724Gy1G2.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    c0724Gy1G2.m(0.0f);
                    c0724Gy1G2.c(7.0f, 23.55f, 7.45f, 24.0f, 8.0f, 24.0f);
                    AbstractC7896tN0.k(c0724Gy1G2, 12.0f, 24.0f, 12.0f, 24.0f);
                    c0724Gy1G2.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    c0724Gy1G2.m(0.0f);
                    c0724Gy1G2.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    c0724Gy1G2.f(0.0f);
                    c0724Gy1G2.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    c0724Gy1G2.m(0.0f);
                    c0724Gy1G2.c(11.0f, 23.55f, 11.45f, 24.0f, 12.0f, 24.0f);
                    AbstractC7896tN0.k(c0724Gy1G2, 16.0f, 24.0f, 16.0f, 24.0f);
                    c0724Gy1G2.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    c0724Gy1G2.m(0.0f);
                    c0724Gy1G2.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    c0724Gy1G2.f(0.0f);
                    c0724Gy1G2.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    c0724Gy1G2.m(0.0f);
                    c0724Gy1G2.c(15.0f, 23.55f, 15.45f, 24.0f, 16.0f, 24.0f);
                    c0724Gy1G2.b();
                    c0724Gy1G2.i(9.0f, 10.0f);
                    c0724Gy1G2.l(4.0f);
                    c0724Gy1G2.d(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
                    c0724Gy1G2.k(3.0f, 1.34f, 3.0f, 3.0f);
                    c0724Gy1G2.m(6.0f);
                    c0724Gy1G2.d(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
                    c0724Gy1G2.j(9.0f, 11.66f, 9.0f, 10.0f);
                    c0724Gy1G2.b();
                    c0724Gy1G2.i(17.91f, 10.0f);
                    c0724Gy1G2.d(0.61f, 0.0f, 1.09f, 0.54f, 1.0f, 1.14f);
                    c0724Gy1G2.d(-0.49f, 3.0f, -2.89f, 5.34f, -5.91f, 5.78f);
                    c0724Gy1G2.l(19.0f);
                    c0724Gy1G2.d(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                    c0724Gy1G2.f(0.0f);
                    c0724Gy1G2.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                    c0724Gy1G2.m(-2.08f);
                    c0724Gy1G2.d(-3.02f, -0.44f, -5.42f, -2.78f, -5.91f, -5.78f);
                    c0724Gy1G2.d(-0.1f, -0.6f, 0.39f, -1.14f, 1.0f, -1.14f);
                    c0724Gy1G2.f(0.0f);
                    c0724Gy1G2.d(0.49f, 0.0f, 0.9f, 0.36f, 0.98f, 0.85f);
                    c0724Gy1G2.c(7.48f, 13.21f, 9.53f, 15.0f, 12.0f, 15.0f);
                    c0724Gy1G2.k(4.52f, -1.79f, 4.93f, -4.15f);
                    c0724Gy1G2.c(17.01f, 10.36f, 17.42f, 10.0f, 17.91f, 10.0f);
                    c0724Gy1G2.g(17.91f, 10.0f);
                    c0724Gy1G2.b();
                    C6450nz0.a(c6450nz1, c0724Gy1G2.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c6986pz0B = c6450nz1.b();
                    AbstractC4778hi3.b = c6986pz0B;
                }
                ZH.c(c6986pz0B, 44, 16, z2, false, 22, c7639sQ, 197040, 16);
                f = 12;
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                za2G = C8289uq0.G(16.0f, C1794Rg0.X, 0.0f);
                if (z2) {
                    jD = KH.S.a().d;
                } else {
                    jD = AbstractC8407vH.d();
                }
                j = jD;
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(obj4.toString());
                }
                DA2.b("Gemini voice", new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2G, c7639sQ, 6, 0, 65528);
                ZH.h(z2, 0.0f, null, c7639sQ, 0, 6);
                c7639sQ.r(true);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                ZH.i(AbstractC0450Ei.Q(EnumC2427Xi1.values()), (EnumC2427Xi1) interfaceC6123mk1.getValue(), G1.h0, new C8369v8(context, kf0, interfaceC6123mk1, 0), null, c7639sQ, 392);
                c7639sQ.r(true);
                AbstractC9301yc3.b(c5412k6, kf0, c7639sQ, 0);
                c7639sQ.r(false);
                return ug2;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ2, 48);
                    int i8 = c7639sQ2.P;
                    AB1 ab1N4 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD2);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B3);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N4);
                    MP mp6 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ2, i8, mp6);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C4);
                    int i9 = AbstractC8452vS0.c;
                    AbstractC7956tb3.n(AbstractC8452vS0.b((ZR0) obj9), null, c7639sQ2, 0);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh1, 4));
                    int i10 = this.Q;
                    if (i10 >= 0) {
                        List list = (List) obj8;
                        if (i10 <= AbstractC6820pM.f(list)) {
                            obj5 = list.get(i10);
                        } else {
                            obj5 = "?";
                        }
                    } else {
                        obj5 = "?";
                    }
                    Set set = (Set) obj7;
                    DA2.b((String) obj5, null, set.contains(Integer.valueOf(i10)) ? C0247Cj0.k : C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, i10 == i2 ? AbstractC0143Bj0.N : AbstractC0143Bj0.M, c7639sQ2, 0, 3120, 55290);
                    c7639sQ2.r(true);
                    if (set.contains(Integer.valueOf(i10))) {
                        c7639sQ2.b0(-1324305689);
                        DA2.b(AbstractC5952m63.i(R.string.toolsui_plobby_seat_left, c7639sQ2), null, C0247Cj0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.U, c7639sQ2, 0, 1575936, 57338);
                        c7639sQ2.r(false);
                    } else if (((Set) obj10).contains(Integer.valueOf(i10))) {
                        c7639sQ2.b0(-1324160857);
                        DA2.b(AbstractC5952m63.i(R.string.toolsui_plobby_seat_away, c7639sQ2), null, C0247Cj0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.U, c7639sQ2, 0, 1575936, 57338);
                        c7639sQ2.r(false);
                    } else {
                        c7639sQ2.b0(-1324018195);
                        DA2.b(AbstractC5952m63.j(R.string.toolsui_ludo_home_count, new Object[]{String.valueOf(((FT0) obj6).g(i10))}, c7639sQ2), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.U, c7639sQ2, 0, 1575936, 57338);
                        c7639sQ2.r(false);
                    }
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8905x8(S72 s72, C5412k6 c5412k6, int i, KF0 kf0, int i2, Context context, InterfaceC6123mk1 interfaceC6123mk1) {
        super(3);
        this.S = s72;
        this.T = c5412k6;
        this.Q = i;
        this.U = kf0;
        this.R = i2;
        this.V = context;
        this.W = interfaceC6123mk1;
    }
}

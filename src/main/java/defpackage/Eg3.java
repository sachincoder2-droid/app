package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Eg3 {
    public static C6986pz0 a = null;
    public static final int b = 9;
    public static final int c = 6;
    public static final int d = 10;
    public static final int e = 5;
    public static final int f = 15;
    public static final int g = 48;

    public static final void a(C8387vC c8387vC, int i, C7147qa2 c7147qa2, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, C6879pa2 c6879pa2, int i2, C6879pa2 c6879pa3, String str, InterfaceC0139Bi0 interfaceC0139Bi1, C7639sQ c7639sQ, int i3, int i4, int i5) {
        c7639sQ.d0(2095045436);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        C6879pa2 c6879pa4 = (i5 & 64) != 0 ? null : c6879pa2;
        int i6 = (i5 & 128) != 0 ? 1 - i : i2;
        C6879pa2 c6879pa5 = (i5 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : c6879pa3;
        InterfaceC0139Bi0 interfaceC0139Bi2 = (i5 & 1024) != 0 ? C9616zn.m0 : interfaceC0139Bi1;
        InterfaceC2142Up0 interfaceC2142Up0 = (InterfaceC2142Up0) c7639sQ.l(CQ.j);
        c7639sQ.b0(537397109);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (objQ == obj) {
            objQ = R03.d(500);
            c7639sQ.l0(objQ);
        }
        C8322uy1 c8322uy1 = (C8322uy1) objQ;
        Object objI = AbstractC9355yo2.i(537398899, c7639sQ, false);
        if (objI == obj) {
            objI = R03.d(0);
            c7639sQ.l0(objI);
        }
        C8322uy1 c8322uy2 = (C8322uy1) objI;
        Object objI2 = AbstractC9355yo2.i(537400627, c7639sQ, false);
        if (objI2 == obj) {
            objI2 = R03.d(0);
            c7639sQ.l0(objI2);
        }
        C8322uy1 c8322uy3 = (C8322uy1) objI2;
        Object objI3 = AbstractC9355yo2.i(537402292, c7639sQ, false);
        if (objI3 == obj) {
            objI3 = T03.h(Boolean.FALSE, H53.Y);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(537404013, c7639sQ, false);
        if (objI4 == obj) {
            objI4 = PU0.a(0.0f);
            c7639sQ.l0(objI4);
        }
        C2505Yc c2505Yc = (C2505Yc) objI4;
        Object objI5 = AbstractC9355yo2.i(537405590, c7639sQ, false);
        if (objI5 == obj) {
            objI5 = S03.e(-1L);
            c7639sQ.l0(objI5);
        }
        C8590vy1 c8590vy1 = (C8590vy1) objI5;
        Object objI6 = AbstractC9355yo2.i(537411042, c7639sQ, false);
        if (objI6 == obj) {
            objI6 = S03.e(c7147qa2 != null ? c7147qa2.a : -1L);
            c7639sQ.l0(objI6);
        }
        C8590vy1 c8590vy2 = (C8590vy1) objI6;
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk1O = T03.o(interfaceC0139Bi0, c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1O2 = T03.o(c8387vC, c7639sQ);
        boolean z2 = true;
        InterfaceC6123mk1 interfaceC6123mk1O3 = T03.o(Boolean.valueOf(z && c8590vy1.h() < 0), c7639sQ);
        A03.e(c7639sQ, new C8923xC((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), null), UG2.a);
        A03.e(c7639sQ, new AC(c7147qa2, interfaceC0139Bi2, c2505Yc, c8590vy2, c8590vy1, interfaceC2142Up0, null), c7147qa2 != null ? Long.valueOf(c7147qa2.a) : null);
        A03.f(c8387vC, Boolean.valueOf(z), new BC(z, c8387vC, i, c8322uy1, null), c7639sQ);
        InterfaceC3170bi1 interfaceC3170bi1E = a.e(d.d(c2527Yh1, 1.0f), 1.0f);
        c7639sQ.b0(537481142);
        boolean z3 = (((i3 & 1879048192) ^ 805306368) > 536870912 && c7639sQ.g(str)) || (i3 & 805306368) == 536870912;
        Object objQ2 = c7639sQ.Q();
        if (z3 || objQ2 == obj) {
            objQ2 = new R8(str, 5);
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1E, false, (InterfaceC0139Bi0) objQ2);
        Integer numValueOf = Integer.valueOf(i);
        c7639sQ.b0(537485646);
        boolean zG = c7639sQ.g(interfaceC6123mk1O3);
        if ((((i3 & 112) ^ 48) <= 32 || !c7639sQ.e(i)) && (i3 & 48) != 32) {
            z2 = false;
        }
        boolean zG2 = zG | z2 | c7639sQ.g(interfaceC6123mk1O2) | c7639sQ.g(interfaceC6123mk1O);
        Object objQ3 = c7639sQ.Q();
        if (zG2 || objQ3 == obj) {
            Object dc = new DC(i, interfaceC6123mk1O3, c8322uy1, interfaceC6123mk1, c8322uy2, c8322uy3, interfaceC6123mk1O2, interfaceC6123mk1O, null);
            c7639sQ.l0(dc);
            objQ3 = dc;
        }
        c7639sQ.r(false);
        AbstractC6106mg3.a(AbstractC2456Xp2.a(interfaceC3170bi1B, numValueOf, (InterfaceC0555Fi0) objQ3), new EC(i, c7147qa2, c2505Yc, c8387vC, z, c6879pa5, c6879pa4, i6, c8590vy1, c8590vy2, c8322uy1, interfaceC6123mk1, c8322uy3, c8322uy2), c7639sQ, 0);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new FC(c8387vC, i, c7147qa2, z, interfaceC0139Bi0, c2527Yh1, c6879pa4, i6, c6879pa5, str, interfaceC0139Bi2, i3, i4, i5);
        }
    }

    public static final void b(InterfaceC2990b30 interfaceC2990b30, C1498Ok0 c1498Ok0, int i, C6879pa2 c6879pa2, long j, float f2, boolean z) {
        long j2 = ((((long) c6879pa2.a) * 1794867) / 1000) + 618086;
        C5911ly1 c5911ly1 = i == 1 ? new C5911ly1(Long.valueOf(3031040 - j2), 2550170L) : new C5911ly1(Long.valueOf(j2), 480870L);
        long jLongValue = ((Number) c5911ly1.O).longValue();
        long jLongValue2 = ((Number) c5911ly1.P).longValue();
        List list = C4906iC.a;
        long j3 = (((long) 1000) * 18432) / 1000;
        int i2 = c6879pa2.b;
        long jB = (AbstractC8517vg3.b(i2) * j3) / 16384;
        long jB2 = (AbstractC8517vg3.b(i2 + 9000) * j3) / 16384;
        C5911ly1 c5911ly2 = i == 1 ? new C5911ly1(Long.valueOf(-jB), Long.valueOf(-jB2)) : new C5911ly1(Long.valueOf(jB), Long.valueOf(jB2));
        double dLongValue = ((Number) c5911ly2.O).longValue();
        double dLongValue2 = ((Number) c5911ly2.P).longValue();
        double dA = AbstractC9316yf3.a(Math.hypot(dLongValue, dLongValue2), 1.0d);
        double dH = ((double) ((AbstractC9316yf3.h(f2, 0.0f, 1.0f) * 380) + 120)) * 4096.0d;
        long jA = c1498Ok0.a(jLongValue, jLongValue2);
        long jA2 = c1498Ok0.a(((long) ((dLongValue / dA) * dH)) + jLongValue, ((long) ((dLongValue2 / dA) * dH)) + jLongValue2);
        interfaceC2990b30.y(j, jA, jA2, C2088Ub2.d(interfaceC2990b30.d()) * 0.007f, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : z ? Ki3.q(new float[]{18.0f, 12.0f}) : null, 1.0f, null, 3);
        interfaceC2990b30.G(j, C2088Ub2.d(interfaceC2990b30.d()) * 0.009f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA2, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
    }

    public static final void c(InterfaceC2990b30 interfaceC2990b30, long j, float f2, int i, float f3) {
        char c2;
        C5911ly1 c5911ly1;
        float f4 = f2 * f3;
        if (f4 <= 0.5f) {
            return;
        }
        interfaceC2990b30.G(AbstractC4902iB.r, f4, (120 & 4) != 0 ? interfaceC2990b30.b0() : C1935Sp1.i(j, R73.a(0.12f * f4, 0.16f * f4)), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
        if (i < 9) {
            c2 = 0;
        } else {
            c2 = i < 18 ? (char) 1 : (char) 2;
        }
        if (c2 != 0) {
            c5911ly1 = c2 != 1 ? new C5911ly1(new C8427vM(AbstractC4902iB.n), new C8427vM(AbstractC4902iB.o)) : new C5911ly1(new C8427vM(AbstractC4902iB.l), new C8427vM(AbstractC4902iB.m));
        } else {
            c5911ly1 = new C5911ly1(new C8427vM(AbstractC4902iB.j), new C8427vM(AbstractC4902iB.k));
        }
        long j2 = ((C8427vM) c5911ly1.O).a;
        long j3 = ((C8427vM) c5911ly1.P).a;
        List listI = AbstractC6820pM.i(new C8427vM(C8427vM.b(1.0f, j2)), new C8427vM(j2));
        float f5 = 0.3f * f4;
        InterfaceC2990b30.W(interfaceC2990b30, C0675Gm0.Q(listI, C1935Sp1.h(j, R73.a(f5, f5)), 1.4f * f4, 8), f4, j, 120);
        interfaceC2990b30.G(j3, f4 * 0.72f, (120 & 4) != 0 ? interfaceC2990b30.b0() : j, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f4 * 0.1f, 0.0f, 0, 0, null, 30), null, 3);
        interfaceC2990b30.G(C8427vM.b(0.6f, j3), f4 * 0.4f, (120 & 4) != 0 ? interfaceC2990b30.b0() : j, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f4 * 0.07f, 0.0f, 0, 0, null, 30), null, 3);
    }

    public static final void d(InterfaceC2990b30 interfaceC2990b30, long j, float f2, C8427vM c8427vM) {
        interfaceC2990b30.G(AbstractC4902iB.r, f2, (120 & 4) != 0 ? interfaceC2990b30.b0() : C1935Sp1.i(j, R73.a(0.1f * f2, 0.14f * f2)), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
        interfaceC2990b30.G(c8427vM != null ? c8427vM.a : AbstractC4902iB.p, f2, (120 & 4) != 0 ? interfaceC2990b30.b0() : j, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
        long j2 = AbstractC4902iB.q;
        interfaceC2990b30.G(j2, f2 * 0.82f, (120 & 4) != 0 ? interfaceC2990b30.b0() : j, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f2 * 0.08f, 0.0f, 0, 0, null, 30), null, 3);
        float f3 = f2 * 0.06f;
        interfaceC2990b30.G(j2, f2 * 0.45f, (120 & 4) != 0 ? interfaceC2990b30.b0() : j, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f3, 0.0f, 0, 0, null, 30), null, 3);
        for (int i = 0; i < 4; i++) {
            double d2 = ((((double) i) * 3.141592653589793d) / ((double) 2)) + 0.7853981633974483d;
            long j3 = AbstractC4902iB.q;
            double d3 = f2;
            double d4 = 0.45f;
            long jI = C1935Sp1.i(j, R73.a((float) (Math.cos(d2) * d3 * d4), (float) (d4 * Math.sin(d2) * d3)));
            double d5 = 0.78f;
            interfaceC2990b30.y(j3, jI, C1935Sp1.i(j, R73.a((float) (Math.cos(d2) * d3 * d5), (float) (Math.sin(d2) * d3 * d5))), f3, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
        }
    }

    public static final long e(int i, C1498Ok0 c1498Ok0, double d2, double d3) {
        if (i == 0) {
            return c1498Ok0.b(d2, d3);
        }
        if (i != 1) {
            return i != 2 ? c1498Ok0.b(d3, d2) : c1498Ok0.b(d2, 3031040 - d3);
        }
        return c1498Ok0.b(3031040 - d3, d2);
    }

    public static char f(char c2) {
        char c3 = 'a';
        if ('a' > c2 || c2 >= '{') {
            c3 = 'A';
            if ('A' > c2 || c2 >= '[') {
                if ('0' <= c2 && c2 < ':') {
                    return '#';
                }
                if (c2 == '.' || c2 == '_' || c2 == '-') {
                    return c2;
                }
                return '?';
            }
        }
        return c3;
    }

    public static ArrayList g(String str) {
        char cCharAt;
        char cCharAt2;
        ArrayList arrayList = new ArrayList(2);
        int i = 0;
        while (i < str.length()) {
            if (str.charAt(i) == '[') {
                int i2 = i + 1;
                int i3 = i2;
                while (i3 < str.length() && (('a' <= (cCharAt = str.charAt(i3)) && cCharAt < '{') || (('A' <= (cCharAt2 = str.charAt(i3)) && cCharAt2 < '[') || str.charAt(i3) == '_'))) {
                    i3++;
                }
                if (i3 > i2 && i3 < str.length() && str.charAt(i3) == ']') {
                    int i4 = i3 + 1;
                    arrayList.add(str.substring(i, i4));
                    i = i4;
                }
            }
            i++;
        }
        return arrayList;
    }

    public static final void h(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }
}

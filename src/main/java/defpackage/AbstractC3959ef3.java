package defpackage;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import java.io.IOException;

/* JADX INFO: renamed from: ef3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3959ef3 {
    public static final Integer a(int i) {
        return new Integer(i);
    }

    public static final void b(C2922an0 c2922an0, YJ2 yj2) {
        int size = yj2.X.size();
        for (int i = 0; i < size; i++) {
            AbstractC3067bK2 abstractC3067bK2 = (AbstractC3067bK2) yj2.X.get(i);
            if (abstractC3067bK2 instanceof C3602dK2) {
                C0932Iy1 c0932Iy1 = new C0932Iy1();
                C3602dK2 c3602dK2 = (C3602dK2) abstractC3067bK2;
                c0932Iy1.d = c3602dK2.P;
                c0932Iy1.n = true;
                c0932Iy1.c();
                c0932Iy1.s.l(c3602dK2.Q);
                c0932Iy1.c();
                c0932Iy1.c();
                c0932Iy1.b = c3602dK2.R;
                c0932Iy1.c();
                c0932Iy1.c = c3602dK2.S;
                c0932Iy1.c();
                c0932Iy1.g = c3602dK2.T;
                c0932Iy1.c();
                c0932Iy1.e = c3602dK2.U;
                c0932Iy1.c();
                c0932Iy1.f = c3602dK2.V;
                c0932Iy1.o = true;
                c0932Iy1.c();
                c0932Iy1.h = c3602dK2.W;
                c0932Iy1.o = true;
                c0932Iy1.c();
                c0932Iy1.i = c3602dK2.X;
                c0932Iy1.o = true;
                c0932Iy1.c();
                c0932Iy1.j = c3602dK2.Y;
                c0932Iy1.o = true;
                c0932Iy1.c();
                c0932Iy1.k = c3602dK2.Z;
                c0932Iy1.p = true;
                c0932Iy1.c();
                c0932Iy1.l = c3602dK2.a0;
                c0932Iy1.p = true;
                c0932Iy1.c();
                c0932Iy1.m = c3602dK2.b0;
                c0932Iy1.p = true;
                c0932Iy1.c();
                c2922an0.e(i, c0932Iy1);
            } else if (abstractC3067bK2 instanceof YJ2) {
                C2922an0 c2922an1 = new C2922an0();
                YJ2 yj3 = (YJ2) abstractC3067bK2;
                c2922an1.k = yj3.O;
                c2922an1.c();
                c2922an1.l = yj3.P;
                c2922an1.s = true;
                c2922an1.c();
                c2922an1.o = yj3.S;
                c2922an1.s = true;
                c2922an1.c();
                c2922an1.p = yj3.T;
                c2922an1.s = true;
                c2922an1.c();
                c2922an1.q = yj3.U;
                c2922an1.s = true;
                c2922an1.c();
                c2922an1.r = yj3.V;
                c2922an1.s = true;
                c2922an1.c();
                c2922an1.m = yj3.Q;
                c2922an1.s = true;
                c2922an1.c();
                c2922an1.n = yj3.R;
                c2922an1.s = true;
                c2922an1.c();
                c2922an1.f = yj3.W;
                c2922an1.g = true;
                c2922an1.c();
                b(c2922an1, yj3);
                c2922an0.e(i, c2922an1);
            }
        }
    }

    public static FM1 c(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return FM1.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return FM1.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return FM1.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return FM1.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return FM1.SPDY_3;
        }
        if (str.equals("quic")) {
            return FM1.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    public static final C3334cK2 d(C6986pz0 c6986pz0, C7639sQ c7639sQ) {
        C0482Eq c0482Eq;
        GY gy = (GY) c7639sQ.l(CQ.f);
        boolean zF = c7639sQ.f((((long) Float.floatToRawIntBits(gy.a())) & 4294967295L) | (((long) Float.floatToRawIntBits(c6986pz0.j)) << 32));
        Object objQ = c7639sQ.Q();
        if (zF || objQ == C6300nQ.a) {
            C2922an0 c2922an0 = new C2922an0();
            b(c2922an0, c6986pz0.f);
            long jA = AbstractC4986iW.a(gy.C(c6986pz0.b), gy.C(c6986pz0.c));
            float fD = c6986pz0.d;
            if (Float.isNaN(fD)) {
                fD = C2088Ub2.d(jA);
            }
            float fB = c6986pz0.e;
            if (Float.isNaN(fB)) {
                fB = C2088Ub2.b(jA);
            }
            long jA2 = AbstractC4986iW.a(fD, fB);
            C3334cK2 c3334cK2 = new C3334cK2(c2922an0);
            long j = c6986pz0.g;
            if (j != 16) {
                int i = Build.VERSION.SDK_INT;
                int i2 = c6986pz0.h;
                c0482Eq = new C0482Eq(j, i2, i >= 29 ? C0586Fq.a.a(j, i2) : new PorterDuffColorFilter(Qh3.n(j), T93.d(i2)));
            } else {
                c0482Eq = null;
            }
            c3334cK2.e.setValue(new C2088Ub2(jA));
            c3334cK2.f.setValue(Boolean.valueOf(c6986pz0.i));
            UJ2 uj2 = c3334cK2.g;
            uj2.g.setValue(c0482Eq);
            uj2.i.setValue(new C2088Ub2(jA2));
            uj2.c = c6986pz0.a;
            c7639sQ.l0(c3334cK2);
            objQ = c3334cK2;
        }
        return (C3334cK2) objQ;
    }
}

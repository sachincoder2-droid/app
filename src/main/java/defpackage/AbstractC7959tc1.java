package defpackage;

import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: tc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7959tc1 {
    public static final C8514vg0 a;
    public static final C8514vg0 b;

    static {
        List listI = AbstractC6820pM.i(400, 500, 600, 700, 800, 900);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            C1794Rg0 c1794Rg0 = new C1794Rg0(iIntValue);
            if (1 > iIntValue || iIntValue >= 1001) {
                throw new IllegalArgumentException(AbstractC6494o8.j("'wght' value must be in [1, 1000]. Actual: ", iIntValue).toString());
            }
            arrayList.add(new C6586oU1(R.font.nunito, c1794Rg0, 0, new C1690Qg0(new C1586Pg0(iIntValue)), 0));
        }
        a = new C8514vg0(arrayList);
        b = new C8514vg0(Arrays.asList(AbstractC3558d93.a(R.font.inter_regular, C1794Rg0.S), AbstractC3558d93.a(R.font.inter_medium, C1794Rg0.T), AbstractC3558d93.a(R.font.inter_semibold, C1794Rg0.U), AbstractC3558d93.a(R.font.inter_bold, C1794Rg0.V)));
    }

    public static final void a(JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        AM am;
        c7639sQ.d0(-1332948971);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            F91 f91C = C4506gi.c();
            long j = C8427vM.d;
            if (f91C.t) {
                am = BM.e();
            } else {
                C7204qm2 c7204qm2 = BM.a;
                long j2 = AbstractC8695wM.t;
                am = new AM(j2, AbstractC8695wM.j, AbstractC8695wM.u, AbstractC8695wM.k, AbstractC8695wM.e, AbstractC8695wM.w, AbstractC8695wM.l, AbstractC8695wM.x, AbstractC8695wM.m, AbstractC8695wM.H, AbstractC8695wM.p, AbstractC8695wM.I, AbstractC8695wM.q, AbstractC8695wM.a, AbstractC8695wM.g, AbstractC8695wM.y, AbstractC8695wM.n, AbstractC8695wM.G, AbstractC8695wM.o, j2, AbstractC8695wM.f, AbstractC8695wM.d, AbstractC8695wM.b, AbstractC8695wM.h, AbstractC8695wM.c, AbstractC8695wM.i, AbstractC8695wM.r, AbstractC8695wM.s, AbstractC8695wM.v, AbstractC8695wM.z, AbstractC8695wM.F, AbstractC8695wM.A, AbstractC8695wM.B, AbstractC8695wM.C, AbstractC8695wM.D, AbstractC8695wM.E);
            }
            long j3 = f91C.k;
            long jB = C8427vM.b(0.16f, j3);
            long j4 = f91C.t ? j : C8427vM.b;
            long j5 = f91C.m;
            long jB2 = C8427vM.b(0.16f, j5);
            int i3 = i2;
            long j6 = f91C.j;
            long jB3 = C8427vM.b(0.6f, j6);
            long jB4 = C8427vM.b(0.6f, C8427vM.b);
            long j7 = f91C.o;
            long jB5 = C8427vM.b(0.16f, j7);
            long j8 = f91C.o;
            long j9 = am.D;
            long j10 = f91C.l;
            long j11 = f91C.k;
            long j12 = f91C.i;
            long j13 = f91C.p;
            long j14 = f91C.m;
            long j15 = f91C.f;
            long j16 = f91C.h;
            AM am2 = new AM(j3, j, jB, j10, j11, j10, j, j12, j13, j5, j4, jB2, j14, j15, j13, j16, j13, j12, f91C.q, j11, j13, j15, j7, j, jB5, j8, j6, jB3, jB4, j9, am.E, j16, j12, j12, f91C.g, j15);
            c7639sQ.b0(-1126410835);
            QW1 qw1B = RW1.b(AbstractC7156qc1.b);
            c4506gi.a();
            QW1 qw1B2 = RW1.b(C4506gi.b().P * 14);
            c4506gi.a();
            QW1 qw1B3 = RW1.b(C4506gi.b().P * 18);
            c4506gi.a();
            H92 h92 = new H92(qw1B, qw1B2, qw1B3, RW1.b(C4506gi.b().P * 24), RW1.b(AbstractC7156qc1.g));
            c7639sQ.r(false);
            c7639sQ.b0(-1364671760);
            C7334rG2 c7334rG2 = new C7334rG2(C6536oI.O(), C6536oI.O(), C6536oI.Q(), C6536oI.O(), C6536oI.Q(), C6536oI.S(), C6536oI.S(), C6536oI.N(), C6536oI.L(), C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), C6536oI.L(), C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), C6536oI.R());
            c7639sQ.r(false);
            AbstractC7137qY0.a(am2, h92, c7334rG2, jn, c7639sQ, (i3 << 9) & 7168);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O8(jn, i, 1);
        }
    }
}

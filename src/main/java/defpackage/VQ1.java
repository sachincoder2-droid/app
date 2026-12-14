package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VQ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;
    public final /* synthetic */ double T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VQ1(NR1 nr1, double d, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nr1;
        this.T = d;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        VQ1 vq1 = (VQ1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        vq1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new VQ1(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        boolean z2;
        long j;
        Gg3.i(obj);
        NR1 nr1 = this.S;
        double d = this.T;
        long j2 = this.U;
        C4795hn c4795hn = nr1.D;
        synchronized (c4795hn) {
            z = ((Long) c4795hn.d) != null;
        }
        boolean z3 = !z;
        C4795hn c4795hn2 = nr1.D;
        synchronized (c4795hn2) {
            try {
                if (!Double.isNaN(d) && d > 0.0d) {
                    long j3 = ((long) (d * 1000.0d)) - j2;
                    Long l = (Long) c4795hn2.d;
                    if (l == null || j2 - c4795hn2.a > 300000 || j3 > l.longValue()) {
                        c4795hn2.d = Long.valueOf(j3);
                        c4795hn2.a = j2;
                    }
                    long j4 = c4795hn2.b;
                    c4795hn2.c = (j4 <= 0 || j2 < j4) ? -1L : j2 - j4;
                    c4795hn2.b = 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            C4795hn c4795hn3 = nr1.D;
            synchronized (c4795hn3) {
                z2 = ((Long) c4795hn3.d) != null;
            }
            if (z2 && (nr1.B instanceof C1233Lw)) {
                C4795hn c4795hn4 = nr1.D;
                synchronized (c4795hn4) {
                    j = c4795hn4.c;
                }
                NR1.F("RING clock known rtt=" + j + "ms");
            }
        }
        if (nr1.B instanceof C1233Lw) {
            nr1.d(C3759dw.h);
        }
        return UG2.a;
    }
}

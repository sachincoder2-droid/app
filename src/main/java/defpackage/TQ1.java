package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class TQ1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ NR1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TQ1(NR1 nr1, int i) {
        super(0);
        this.P = i;
        this.Q = nr1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Long lValueOf;
        Object nu1;
        Object nu2;
        switch (this.P) {
            case 0:
                NR1 nr1 = this.Q;
                nr1.A("link changed");
                AbstractC5030if3.f(nr1.e, null, 0, new SQ1(nr1, null), 3);
                return UG2.a;
            case 1:
                C4795hn c4795hn = this.Q.D;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                synchronized (c4795hn) {
                    Long l = (Long) c4795hn.d;
                    lValueOf = null;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        long j = c4795hn.a;
                        if (jElapsedRealtime - j <= 300000) {
                            lValueOf = Long.valueOf(jLongValue + Math.max(jElapsedRealtime, j));
                        }
                    }
                }
                return lValueOf;
            case 2:
                return Boolean.valueOf(this.Q.v);
            case 3:
                try {
                    FV1 fv1 = this.Q.E;
                    nu1 = fv1 != null ? Boolean.valueOf(((BV1) fv1).d()) : null;
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Boolean bool = (Boolean) (nu1 instanceof NU1 ? null : nu1);
                return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            case 4:
                try {
                    FV1 fv2 = this.Q.E;
                    nu2 = fv2 != null ? Boolean.valueOf(((BV1) fv2).b()) : null;
                    break;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                Boolean bool2 = (Boolean) (nu2 instanceof NU1 ? null : nu2);
                return Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
            case 5:
                return C5434kA1.s.x(this.Q.a);
            default:
                return HA1.i.j(this.Q.a);
        }
    }
}

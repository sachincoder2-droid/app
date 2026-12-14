package defpackage;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Ft1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0600Ft1 extends AbstractC4201fa2 {
    public final /* synthetic */ int d = 0;

    public /* synthetic */ C0600Ft1(Class cls) {
        super(cls);
    }

    @Override // defpackage.AbstractC4201fa2
    public final AbstractC8202uW2 c() {
        switch (this.d) {
            case 0:
                return new C0704Gt1((UUID) this.a, (C9006xW2) this.b, (Set) this.c);
            default:
                C9006xW2 c9006xW2 = (C9006xW2) this.b;
                if (!c9006xW2.q) {
                    return new C6242nB1((UUID) this.a, c9006xW2, (Set) this.c);
                }
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited".toString());
        }
    }

    public C0600Ft1(Class cls, long j, TimeUnit timeUnit) {
        super(cls);
        C9006xW2 c9006xW2 = (C9006xW2) this.b;
        long millis = timeUnit.toMillis(j);
        c9006xW2.getClass();
        if (millis < 900000) {
            Ki3.w().getClass();
        }
        long jC = AbstractC9316yf3.c(millis, 900000L);
        long jC2 = AbstractC9316yf3.c(millis, 900000L);
        if (jC < 900000) {
            Ki3.w().getClass();
        }
        c9006xW2.h = AbstractC9316yf3.c(jC, 900000L);
        if (jC2 < 300000) {
            Ki3.w().getClass();
        }
        if (jC2 > c9006xW2.h) {
            Ki3.w().getClass();
        }
        c9006xW2.i = AbstractC9316yf3.j(jC2, 300000L, c9006xW2.h);
    }
}

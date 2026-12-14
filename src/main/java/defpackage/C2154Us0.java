package defpackage;

import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: Us0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2154Us0 extends AbstractC2064Tv2 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2154Us0(String str, int i, Object obj) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.AbstractC2064Tv2
    public final long a() {
        switch (this.e) {
            case 0:
                C2466Xs0 c2466Xs0 = (C2466Xs0) this.f;
                c2466Xs0.getClass();
                try {
                    c2466Xs0.m0.w(2, 0, false);
                    return -1L;
                } catch (IOException e) {
                    c2466Xs0.c(2, 2, e);
                    return -1L;
                }
            case 1:
                V20 v20 = (V20) this.f;
                long jNanoTime = System.nanoTime();
                int i = 0;
                long j = Long.MIN_VALUE;
                C5490kO1 c5490kO1 = null;
                int i2 = 0;
                for (C5490kO1 c5490kO2 : (ConcurrentLinkedQueue) v20.e) {
                    synchronized (c5490kO2) {
                        if (v20.b(c5490kO2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - c5490kO2.q;
                            if (j2 > j) {
                                c5490kO1 = c5490kO2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = v20.b;
                if (j < j3 && i <= v20.a) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                synchronized (c5490kO1) {
                    if (!c5490kO1.p.isEmpty()) {
                        return 0L;
                    }
                    if (c5490kO1.q + j != jNanoTime) {
                        return 0L;
                    }
                    c5490kO1.j = true;
                    ((ConcurrentLinkedQueue) v20.e).remove(c5490kO1);
                    AbstractC5471kJ2.e(c5490kO1.d);
                    if (!((ConcurrentLinkedQueue) v20.e).isEmpty()) {
                        return 0L;
                    }
                    ((C2584Yv2) v20.c).a();
                    return 0L;
                }
            default:
                ((InterfaceC0035Ai0) this.f).a();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2154Us0(V20 v20, String str) {
        super(str, true);
        this.e = 1;
        this.f = v20;
    }
}

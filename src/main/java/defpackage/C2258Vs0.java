package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: renamed from: Vs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2258Vs0 extends AbstractC2064Tv2 {
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2258Vs0(String str, Object obj, long j, int i) {
        super(str, true);
        this.e = i;
        this.g = obj;
        this.f = j;
    }

    @Override // defpackage.AbstractC2064Tv2
    public final long a() {
        C2466Xs0 c2466Xs0;
        boolean z;
        LS2 ls2;
        switch (this.e) {
            case 0:
                synchronized (((C2466Xs0) this.g)) {
                    c2466Xs0 = (C2466Xs0) this.g;
                    long j = c2466Xs0.b0;
                    long j2 = c2466Xs0.a0;
                    if (j < j2) {
                        z = true;
                    } else {
                        c2466Xs0.a0 = j2 + 1;
                        z = false;
                    }
                }
                if (z) {
                    c2466Xs0.c(2, 2, null);
                    return -1L;
                }
                try {
                    c2466Xs0.m0.w(1, 0, false);
                    break;
                } catch (IOException e) {
                    c2466Xs0.c(2, 2, e);
                }
                return this.f;
            default:
                C7098qO1 c7098qO1 = (C7098qO1) this.g;
                synchronized (c7098qO1) {
                    try {
                        if (!c7098qO1.t && (ls2 = c7098qO1.j) != null) {
                            int i = c7098qO1.w ? c7098qO1.u : -1;
                            c7098qO1.u++;
                            c7098qO1.w = true;
                            if (i != -1) {
                                StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                                sb.append(c7098qO1.c);
                                sb.append("ms (after ");
                                c7098qO1.d(new SocketTimeoutException(AbstractC3708dj.l(sb, i - 1, " successful ping/pongs)")), null);
                            } else {
                                try {
                                    ls2.c(9, C1849Ru.R);
                                } catch (IOException e2) {
                                    c7098qO1.d(e2, null);
                                }
                            }
                            break;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return this.f;
        }
    }
}

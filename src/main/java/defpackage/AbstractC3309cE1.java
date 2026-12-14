package defpackage;

import java.util.List;

/* JADX INFO: renamed from: cE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3309cE1 {
    public static final List a = AbstractC6820pM.i(30000L, 60000L, 300000L, 900000L, 3600000L);

    public static long a(C3042bE1 c3042bE1, long j, long j2) {
        long j3 = c3042bE1.b;
        if (j3 <= 0) {
            return 0L;
        }
        long jC = j3 - AbstractC9316yf3.c(j2 - c3042bE1.d, 0L);
        long j4 = c3042bE1.c;
        return AbstractC9316yf3.j(Math.max(jC, j >= j4 ? j3 - (j - j4) : 0L), 0L, c3042bE1.b);
    }
}

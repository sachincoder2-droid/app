package defpackage;

import android.os.SystemClock;
import java.util.Set;

/* JADX INFO: renamed from: bQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3091bQ2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5766lQ1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ C5498kQ1 S;
    public final /* synthetic */ C4696hQ1 T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3091bQ2(C5766lQ1 c5766lQ1, boolean z, int i, C5498kQ1 c5498kQ1, C4696hQ1 c4696hQ1, long j) {
        super(2);
        this.P = c5766lQ1;
        this.Q = z;
        this.R = i;
        this.S = c5498kQ1;
        this.T = c4696hQ1;
        this.U = j;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        boolean z;
        C5499kQ2 c5499kQ2 = (C5499kQ2) obj;
        long jLongValue = ((Number) obj2).longValue();
        Set set = C5767lQ2.a;
        C3626dQ2 c3626dQ2 = C3626dQ2.a;
        EnumC4697hQ2 enumC4697hQ2C = C5767lQ2.c(c5499kQ2, System.currentTimeMillis() - SystemClock.elapsedRealtime(), C3626dQ2.i(), this.Q, this.R);
        this.P.O = enumC4697hQ2C;
        long j = c5499kQ2.q;
        this.S.O = jLongValue - j;
        if (enumC4697hQ2C == EnumC4697hQ2.KILLED) {
            long j2 = c5499kQ2.A;
            if (j2 <= 0 || j2 < j) {
                z = false;
            } else {
                long j3 = this.U;
                if (j3 > 0) {
                    long j4 = j3 - j2;
                    if (0 > j4 || j4 >= 10001) {
                        z = false;
                    }
                }
                z = true;
            }
        } else {
            z = false;
        }
        C4696hQ1 c4696hQ1 = this.T;
        c4696hQ1.O = z;
        int iOrdinal = enumC4697hQ2C.ordinal();
        if (iOrdinal != 2) {
            if (iOrdinal == 5) {
                return C5499kQ2.a(c5499kQ2, 0L, 0L, 0, 0, 0, 0, 0, c5499kQ2.h + 1, 0, 0L, 0L, 0L, 0L, 0L, jLongValue, 0L, 0L, 0L, 0, jLongValue, 0L, 0, 0L, 0L, 0L, null, 0L, c4696hQ1.O ? jLongValue : c5499kQ2.B, 133676927);
            }
            if (iOrdinal != 6 && iOrdinal != 7) {
                return c5499kQ2;
            }
        }
        return C5767lQ2.e(c5499kQ2, jLongValue);
    }
}

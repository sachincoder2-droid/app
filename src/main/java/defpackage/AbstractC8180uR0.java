package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: uR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8180uR0 implements Iterable, TE0 {
    public final long O;
    public final long P;
    public final long Q;

    public AbstractC8180uR0(long j, long j2) {
        this.O = j;
        if (j < j2) {
            long j3 = j2 % 1;
            long j4 = j % 1;
            long j5 = ((j3 < 0 ? j3 + 1 : j3) - (j4 < 0 ? j4 + 1 : j4)) % 1;
            j2 -= j5 < 0 ? j5 + 1 : j5;
        }
        this.P = j2;
        this.Q = 1L;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C8448vR0(this.O, this.P, this.Q);
    }
}

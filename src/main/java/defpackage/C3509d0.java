package defpackage;

import java.util.RandomAccess;

/* JADX INFO: renamed from: d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3509d0 extends AbstractC3776e0 implements RandomAccess {
    public final AbstractC3776e0 O;
    public final int P;
    public final int Q;

    public C3509d0(AbstractC3776e0 abstractC3776e0, int i, int i2) {
        this.O = abstractC3776e0;
        this.P = i;
        U73.c(i, i2, abstractC3776e0.d());
        this.Q = i2 - i;
    }

    @Override // defpackage.J
    public final int d() {
        return this.Q;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.Q;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
        }
        return this.O.get(this.P + i);
    }
}

package defpackage;

import android.util.SparseArray;

/* JADX INFO: renamed from: ag1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2892ag1 {
    public final SparseArray a;
    public C4389gG2 b;

    public C2892ag1(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(C4389gG2 c4389gG2, int i, int i2) {
        int iA = c4389gG2.a(i);
        SparseArray sparseArray = this.a;
        C2892ag1 c2892ag1 = sparseArray == null ? null : (C2892ag1) sparseArray.get(iA);
        if (c2892ag1 == null) {
            c2892ag1 = new C2892ag1(1);
            sparseArray.put(c4389gG2.a(i), c2892ag1);
        }
        if (i2 > i) {
            c2892ag1.a(c4389gG2, i + 1, i2);
        } else {
            c2892ag1.b = c4389gG2;
        }
    }
}

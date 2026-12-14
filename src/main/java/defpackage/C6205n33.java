package defpackage;

import java.util.Objects;

/* JADX INFO: renamed from: n33, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6205n33 extends AbstractC9415z23 {
    public final transient Object[] Q;
    public final transient int R;
    public final transient int S = 1;

    public C6205n33(Object[] objArr, int i) {
        this.Q = objArr;
        this.R = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Zg3.e(i, this.S);
        Object obj = this.Q[i + i + this.R];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.S;
    }
}

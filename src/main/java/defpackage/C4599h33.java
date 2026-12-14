package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: h33, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4599h33 extends AbstractC9415z23 {
    public final /* synthetic */ C5133j33 Q;

    public C4599h33(C5133j33 c5133j33) {
        this.Q = c5133j33;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        C5133j33 c5133j33 = this.Q;
        Zg3.e(i, c5133j33.S);
        int i2 = i + i;
        Object[] objArr = c5133j33.R;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q.S;
    }
}

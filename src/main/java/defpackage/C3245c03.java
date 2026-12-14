package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: c03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3245c03 extends IZ2 {
    public final /* synthetic */ C4048f03 Q;

    public C3245c03(C4048f03 c4048f03) {
        this.Q = c4048f03;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        C4048f03 c4048f03 = this.Q;
        AbstractC6379nh3.b(i, c4048f03.S);
        int i2 = i + i;
        Object[] objArr = c4048f03.R;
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

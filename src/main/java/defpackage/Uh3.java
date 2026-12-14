package defpackage;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes.dex */
public final class Uh3 extends Oe3 {
    public final /* synthetic */ C8527vi3 Q;

    public Uh3(C8527vi3 c8527vi3) {
        this.Q = c8527vi3;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        C8527vi3 c8527vi3 = this.Q;
        AbstractC5040ih3.h(i, c8527vi3.S);
        int i2 = i + i;
        Object[] objArr = c8527vi3.R;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q.S;
    }
}

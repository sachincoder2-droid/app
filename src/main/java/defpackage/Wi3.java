package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Wi3 extends Oe3 {
    public final transient Object[] Q;
    public final transient int R;
    public final transient int S = 1;

    public Wi3(Object[] objArr, int i) {
        this.Q = objArr;
        this.R = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC5040ih3.h(i, this.S);
        Object obj = this.Q[i + i + this.R];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.S;
    }
}

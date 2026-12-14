package defpackage;

/* JADX INFO: renamed from: sF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7598sF2 extends AbstractC7063qF2 {
    public final GB1 R;

    public C7598sF2(GB1 gb1) {
        this.R = gb1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.Q;
        this.Q = i + 2;
        Object[] objArr = this.O;
        return new C2223Vj1(this.R, objArr[i], objArr[i + 1]);
    }
}

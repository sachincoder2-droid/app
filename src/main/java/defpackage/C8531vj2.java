package defpackage;

/* JADX INFO: renamed from: vj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8531vj2 extends TB0 {
    public int O;
    public final /* synthetic */ C8263uj2 P;

    public C8531vj2(C8263uj2 c8263uj2) {
        this.P = c8263uj2;
    }

    @Override // defpackage.TB0
    public final int a() {
        int i = this.O;
        this.O = i + 1;
        return this.P.e(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O < this.P.g();
    }
}

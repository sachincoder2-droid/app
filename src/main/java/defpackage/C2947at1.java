package defpackage;

/* JADX INFO: renamed from: at1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2947at1 extends AbstractC2902ai1 implements InterfaceC7340rI0 {
    public InterfaceC0139Bi0 b0;
    public long c0;

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return true;
    }

    @Override // defpackage.InterfaceC7340rI0
    public final void t(long j) {
        if (C3568dC0.a(this.c0, j)) {
            return;
        }
        this.b0.k(new C3568dC0(j));
        this.c0 = j;
    }
}

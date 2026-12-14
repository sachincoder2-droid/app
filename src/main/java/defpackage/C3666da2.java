package defpackage;

/* JADX INFO: renamed from: da2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3666da2 extends AbstractC9133y0 {
    public long a;
    public C2181Uz b;

    @Override // defpackage.AbstractC9133y0
    public final boolean a(AbstractC8865x0 abstractC8865x0) {
        C3398ca2 c3398ca2 = (C3398ca2) abstractC8865x0;
        if (this.a >= 0) {
            return false;
        }
        long j = c3398ca2.W;
        if (j < c3398ca2.X) {
            c3398ca2.X = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.AbstractC9133y0
    public final InterfaceC4174fU[] b(AbstractC8865x0 abstractC8865x0) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((C3398ca2) abstractC8865x0).w(j);
    }
}

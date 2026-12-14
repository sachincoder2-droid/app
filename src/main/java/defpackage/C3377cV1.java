package defpackage;

/* JADX INFO: renamed from: cV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3377cV1 implements InterfaceC9407z10 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4448gV1 P;

    public /* synthetic */ C3377cV1(C4448gV1 c4448gV1, int i) {
        this.O = i;
        this.P = c4448gV1;
    }

    @Override // defpackage.InterfaceC9407z10
    public final double d(double d) {
        switch (this.O) {
            case 0:
                C4448gV1 c4448gV1 = this.P;
                return AbstractC9316yf3.g(c4448gV1.k.d(d), c4448gV1.e, c4448gV1.f);
            default:
                C4448gV1 c4448gV2 = this.P;
                return c4448gV2.n.d(AbstractC9316yf3.g(d, c4448gV2.e, c4448gV2.f));
        }
    }
}

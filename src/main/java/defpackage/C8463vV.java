package defpackage;

/* JADX INFO: renamed from: vV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8463vV extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ OE2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8463vV(OE2 oe2, int i) {
        super(1);
        this.P = i;
        this.Q = oe2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return Boolean.valueOf(!AbstractC2894ag3.b(obj, this.Q.d.getValue()));
            case 1:
                return new QE2(this.Q, 0);
            default:
                return new QE2(this.Q, 1);
        }
    }
}

package defpackage;

/* JADX INFO: renamed from: vw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8583vw2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ PO0 Q;
    public final /* synthetic */ boolean R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8583vw2(PO0 po0, boolean z, int i) {
        super(3);
        this.P = i;
        this.Q = po0;
        this.R = z;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    Y83.b(this.Q, this.R, c7639sQ, 0);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    Y83.b(this.Q, this.R, c7639sQ2, 0);
                }
                break;
        }
        return UG2.a;
    }
}

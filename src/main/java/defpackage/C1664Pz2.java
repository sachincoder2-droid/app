package defpackage;

/* JADX INFO: renamed from: Pz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1664Pz2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1664Pz2(int i, long j, InterfaceC0555Fi0 interfaceC0555Fi0) {
        super(2);
        this.P = i;
        this.Q = j;
        this.R = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2184Uz2.c(this.Q, this.R, c7639sQ, 0);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC2184Uz2.c(this.Q, this.R, c7639sQ2, 0);
                }
                break;
        }
        return UG2.a;
    }
}

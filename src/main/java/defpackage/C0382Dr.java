package defpackage;

/* JADX INFO: renamed from: Dr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0382Dr extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ boolean R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0382Dr(int i, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z) {
        super(2);
        this.P = i;
        this.Q = interfaceC0035Ai0;
        this.R = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC6905pf3.c(this.Q, null, !this.R, null, null, null, null, null, null, AbstractC3080bO.e, c7639sQ, 805306368, 506);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC6905pf3.c(this.Q, null, !this.R, null, null, null, null, null, null, AbstractC3080bO.b, c7639sQ2, 805306368, 506);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    AbstractC6905pf3.c(this.Q, null, !this.R, null, null, null, null, null, null, AbstractC3080bO.k, c7639sQ3, 805306368, 506);
                }
                break;
            default:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    Ze3.a(this.Q, null, false, null, null, ZF2.m(138121613, c7639sQ4, new C1110Kr(this.R, 3)), c7639sQ4, 196608, 30);
                }
                break;
        }
        return UG2.a;
    }
}

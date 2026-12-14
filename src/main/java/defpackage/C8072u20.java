package defpackage;

/* JADX INFO: renamed from: u20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8072u20 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8072u20(InterfaceC0555Fi0 interfaceC0555Fi0, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                C9489zJ1 c9489zJ1 = (C9489zJ1) obj;
                this.Q.j(c9489zJ1, Float.valueOf(C1935Sp1.e(AbstractC7158qc3.l(c9489zJ1, false))));
                c9489zJ1.a();
                break;
            default:
                this.Q.j((InterfaceC3024bA) obj, null);
                break;
        }
        return UG2.a;
    }
}

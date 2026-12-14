package defpackage;

/* JADX INFO: renamed from: rR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7376rR0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0937Iz2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7376rR0(InterfaceC0937Iz2 interfaceC0937Iz2, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC0937Iz2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.c(((C1935Sp1) obj).a);
                break;
            default:
                C9489zJ1 c9489zJ1 = (C9489zJ1) obj;
                this.Q.e(AbstractC7158qc3.l(c9489zJ1, false));
                c9489zJ1.a();
                break;
        }
        return UG2.a;
    }
}

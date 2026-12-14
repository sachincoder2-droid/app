package defpackage;

/* JADX INFO: renamed from: uq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8290uq1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0068Aq1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8290uq1(C0068Aq1 c0068Aq1, int i) {
        super(0);
        this.P = i;
        this.Q = c0068Aq1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.d();
                break;
            case 1:
                this.Q.c();
                break;
            default:
                this.Q.d();
                break;
        }
        return UG2.a;
    }
}

package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CU extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4901iA2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CU(C4901iA2 c4901iA2, int i) {
        super(0);
        this.P = i;
        this.Q = c4901iA2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.n();
                return Boolean.TRUE;
            case 1:
                this.Q.h(true);
                return Boolean.TRUE;
            case 2:
                this.Q.d(true);
                return Boolean.TRUE;
            case 3:
                this.Q.f();
                return Boolean.TRUE;
            case 4:
                C4901iA2 c4901iA2 = this.Q;
                c4901iA2.d(true);
                c4901iA2.m();
                return UG2.a;
            case 5:
                C4901iA2 c4901iA3 = this.Q;
                c4901iA3.f();
                c4901iA3.m();
                return UG2.a;
            case 6:
                C4901iA2 c4901iA4 = this.Q;
                c4901iA4.n();
                c4901iA4.m();
                return UG2.a;
            default:
                this.Q.o();
                return UG2.a;
        }
    }
}

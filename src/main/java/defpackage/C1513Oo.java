package defpackage;

/* JADX INFO: renamed from: Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1513Oo extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C1617Po Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1513Oo(C1617Po c1617Po, int i) {
        super(0);
        this.P = i;
        this.Q = c1617Po;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.S0();
                break;
            default:
                C1617Po c1617Po = this.Q;
                ((InterfaceC3437ci1) c1617Po.b0).f(c1617Po);
                break;
        }
        return UG2.a;
    }
}

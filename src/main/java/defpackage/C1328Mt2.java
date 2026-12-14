package defpackage;

/* JADX INFO: renamed from: Mt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1328Mt2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ AbstractC8575vu2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C1328Mt2(HH0 hh0, AbstractC8575vu2 abstractC8575vu2, int i) {
        super(0);
        this.P = i;
        this.Q = (InterfaceC0139Bi0) hh0;
        this.R = abstractC8575vu2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.k(((C7503ru2) this.R).a);
                break;
            case 1:
                this.Q.k(((C7503ru2) this.R).a);
                break;
            case 2:
                this.Q.k(((C6968pu2) this.R).d);
                break;
            default:
                this.Q.k(((C6968pu2) this.R).d);
                break;
        }
        return UG2.a;
    }
}

package defpackage;

/* JADX INFO: renamed from: mA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5971mA2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C2836aU Q;
    public final /* synthetic */ C4901iA2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5971mA2(C2836aU c2836aU, C4901iA2 c4901iA2, int i) {
        super(0);
        this.P = i;
        this.Q = c2836aU;
        this.R = c4901iA2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.R.f();
                RB0.c(this.Q);
                break;
            case 1:
                this.R.d(false);
                RB0.c(this.Q);
                break;
            case 2:
                this.R.n();
                RB0.c(this.Q);
                break;
            default:
                this.R.o();
                RB0.c(this.Q);
                break;
        }
        return UG2.a;
    }
}

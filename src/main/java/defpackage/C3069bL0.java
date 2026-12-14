package defpackage;

/* JADX INFO: renamed from: bL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3069bL0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6549oL0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3069bL0(C6549oL0 c6549oL0, int i) {
        super(0);
        this.P = i;
        this.Q = c6549oL0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return C9644zu.i.n(this.Q.b);
            default:
                return C2801aL0.i.k(this.Q.b);
        }
    }
}

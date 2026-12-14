package defpackage;

/* JADX INFO: renamed from: mX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6061mX0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C9544zX0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6061mX0(C9544zX0 c9544zX0, int i) {
        super(0);
        this.P = i;
        this.Q = c9544zX0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return C9644zu.i.n(this.Q.b);
            case 1:
                return FT.h.p(this.Q.b);
            default:
                return new C9062xi2(this.Q.b);
        }
    }
}

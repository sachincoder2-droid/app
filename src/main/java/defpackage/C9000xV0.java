package defpackage;

/* JADX INFO: renamed from: xV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9000xV0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AV0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9000xV0(AV0 av0, int i) {
        super(0);
        this.P = i;
        this.Q = av0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return C9644zu.i.n(this.Q.b);
            default:
                return C5991mF2.g.y(this.Q.b);
        }
    }
}

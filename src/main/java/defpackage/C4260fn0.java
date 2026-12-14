package defpackage;

/* JADX INFO: renamed from: fn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4260fn0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6670on0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4260fn0(C6670on0 c6670on0, int i) {
        super(0);
        this.P = i;
        this.Q = c6670on0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return C9644zu.i.n(this.Q.b);
            default:
                return EH0.i.d(this.Q.b);
        }
    }
}

package defpackage;

/* JADX INFO: renamed from: ye1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9309ye1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C2203Ve1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9309ye1(C2203Ve1 c2203Ve1, int i) {
        super(0);
        this.P = i;
        this.Q = c2203Ve1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                if (this.Q.g == null) {
                    C2203Ve1 c2203Ve1 = this.Q;
                    synchronized (c2203Ve1.e) {
                        c2203Ve1.h();
                    }
                }
                return this.Q.i;
            case 1:
                this.Q.k();
                return UG2.a;
            case 2:
                return Boolean.valueOf(WM0.w.v(this.Q.a).s());
            case 3:
                return C2203Ve1.b(this.Q);
            default:
                return C2203Ve1.b(this.Q);
        }
    }
}

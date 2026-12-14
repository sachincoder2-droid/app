package defpackage;

/* JADX INFO: renamed from: Eh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0448Eh1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6343na2 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0448Eh1(C6343na2 c6343na2, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(1);
        this.P = i;
        this.Q = c6343na2;
        this.R = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                if (!this.Q.c()) {
                    this.R.a();
                }
                break;
            default:
                if (!this.Q.c()) {
                    this.R.a();
                }
                break;
        }
        return UG2.a;
    }
}

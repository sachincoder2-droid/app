package defpackage;

/* JADX INFO: renamed from: c70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3277c70 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3277c70(int i, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z) {
        super(1);
        this.P = i;
        this.Q = z;
        this.R = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                ((QU1) obj).e(!this.Q && ((Boolean) this.R.a()).booleanValue());
                break;
            case 1:
                if (this.Q) {
                    this.R.a();
                }
                break;
            default:
                if (this.Q) {
                    this.R.a();
                }
                break;
        }
        return UG2.a;
    }
}

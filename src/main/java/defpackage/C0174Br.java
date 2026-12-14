package defpackage;

/* JADX INFO: renamed from: Br, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0174Br extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0174Br(int i, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z) {
        super(0);
        this.P = i;
        this.Q = z;
        this.R = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                if (!this.Q) {
                    this.R.a();
                }
                break;
            case 1:
                if (!this.Q) {
                    this.R.a();
                }
                break;
            case 2:
                if (!this.Q) {
                    this.R.a();
                }
                break;
            case 3:
                if (this.Q) {
                    this.R.a();
                }
                break;
            case 4:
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

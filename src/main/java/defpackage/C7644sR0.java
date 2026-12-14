package defpackage;

/* JADX INFO: renamed from: sR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7644sR0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0937Iz2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7644sR0(InterfaceC0937Iz2 interfaceC0937Iz2, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC0937Iz2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.a();
                break;
            default:
                this.Q.onCancel();
                break;
        }
        return UG2.a;
    }
}

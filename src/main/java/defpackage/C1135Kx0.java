package defpackage;

/* JADX INFO: renamed from: Kx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1135Kx0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1135Kx0(int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, int i2) {
        super(0);
        this.P = i2;
        this.Q = i;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.R.setValue(Integer.valueOf(this.Q));
                this.S.setValue(Boolean.FALSE);
                break;
            default:
                this.R.setValue(Integer.valueOf(this.Q));
                this.S.setValue(Boolean.FALSE);
                break;
        }
        return UG2.a;
    }
}

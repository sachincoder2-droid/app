package defpackage;

/* JADX INFO: renamed from: w91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8644w91 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5286jd2 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8644w91(C5286jd2 c5286jd2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(0);
        this.P = i;
        this.Q = c5286jd2;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.R.setValue(null);
                this.S.setValue(this.Q);
                break;
            default:
                this.R.setValue(null);
                this.S.setValue(this.Q);
                break;
        }
        return UG2.a;
    }
}

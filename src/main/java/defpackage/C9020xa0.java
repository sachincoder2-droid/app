package defpackage;

/* JADX INFO: renamed from: xa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9020xa0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9020xa0(InterfaceC0139Bi0 interfaceC0139Bi0, String str, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC0139Bi0;
        this.R = str;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.S.setValue(null);
                this.Q.k(this.R);
                break;
            default:
                this.S.setValue(Boolean.FALSE);
                this.Q.k(this.R);
                break;
        }
        return UG2.a;
    }
}

package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GD1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GD1(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                MD1.h(this.Q, this.R, this.S, this.T);
                break;
            case 1:
                this.Q.setValue(null);
                this.R.setValue(null);
                this.S.setValue(null);
                this.T.setValue(Boolean.TRUE);
                break;
            case 2:
                this.Q.setValue(null);
                this.R.setValue(null);
                this.S.setValue(null);
                this.T.setValue(Boolean.TRUE);
                break;
            case 3:
                C9238yN2 c9238yN2 = C9238yN2.a;
                C9238yN2.m0(0.4f);
                Bf3.d(this.Q, C9238yN2.q);
                this.R.setValue(Float.valueOf(C9238yN2.A()));
                Bf3.e(this.S, 0.0f);
                this.T.setValue(C9238yN2.z());
                break;
            default:
                C9238yN2 c9238yN3 = C9238yN2.a;
                C9238yN2.m0(Bf3.h(this.Q));
                Bf3.d(this.Q, C9238yN2.q);
                this.R.setValue(Float.valueOf(C9238yN2.A()));
                Bf3.e(this.S, 0.0f);
                this.T.setValue(C9238yN2.z());
                break;
        }
        return UG2.a;
    }
}

package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Y90 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ C0835Ia0 R;
    public final /* synthetic */ C8322uy1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y90(InterfaceC0139Bi0 interfaceC0139Bi0, C0835Ia0 c0835Ia0, C8322uy1 c8322uy1, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC0139Bi0;
        this.R = c0835Ia0;
        this.S = c8322uy1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C0835Ia0 c0835Ia0 = this.R;
                C8322uy1 c8322uy1 = this.S;
                if (zBooleanValue) {
                    this.Q.k(new X90(c0835Ia0, c8322uy1, 0));
                } else {
                    AbstractC6494o8.p(c0835Ia0.a, "touch_guard_face", false);
                    A73.c(c8322uy1.h() + 1, c8322uy1);
                }
                break;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                C0835Ia0 c0835Ia1 = this.R;
                C8322uy1 c8322uy2 = this.S;
                if (zBooleanValue2) {
                    this.Q.k(new X90(c0835Ia1, c8322uy2, 1));
                } else {
                    AbstractC6494o8.p(c0835Ia1.a, "guardian_face", false);
                    A73.c(c8322uy2.h() + 1, c8322uy2);
                }
                break;
        }
        return UG2.a;
    }
}

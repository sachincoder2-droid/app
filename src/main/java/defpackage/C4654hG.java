package defpackage;

/* JADX INFO: renamed from: hG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4654hG extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ C8322uy1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C4654hG(HH0 hh0, C8322uy1 c8322uy1, int i) {
        super(0);
        this.P = i;
        this.Q = (InterfaceC0035Ai0) hh0;
        this.R = c8322uy1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C8322uy1 c8322uy1 = this.R;
                if (c8322uy1.h() != 0) {
                    AbstractC5307jh3.q(0, c8322uy1);
                } else {
                    this.Q.a();
                }
                break;
            default:
                C8322uy1 c8322uy2 = this.R;
                if (c8322uy2.h() != 0) {
                    AbstractC0762Hi.g(0, c8322uy2);
                } else {
                    this.Q.a();
                }
                break;
        }
        return UG2.a;
    }
}

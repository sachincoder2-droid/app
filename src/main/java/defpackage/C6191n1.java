package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6191n1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ WU S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ C8322uy1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6191n1(Context context, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = interfaceC6123mk1;
        this.S = c3639dU;
        this.T = interfaceC6123mk2;
        this.U = c8322uy1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractC4088f83.d((C3639dU) this.S, this.T, this.U, new C5923m1(this.Q, this.R, null, 0));
                break;
            case 1:
                AbstractC4088f83.d((C3639dU) this.S, this.T, this.U, new C5923m1(this.Q, this.R, null, 1));
                break;
            default:
                AbstractC4088f83.d((C3639dU) this.S, this.T, this.U, new C6459o1(null, this.R, this.Q));
                break;
        }
        return UG2.a;
    }
}

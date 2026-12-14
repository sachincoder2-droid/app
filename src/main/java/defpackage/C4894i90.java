package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: i90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4894i90 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ C8322uy1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4894i90(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, C8322uy1 c8322uy1) {
        super(0);
        this.Q = c3639dU;
        this.S = interfaceC6123mk1;
        this.T = context;
        this.R = c8322uy1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.S.setValue(Boolean.FALSE);
                AbstractC5030if3.f(this.Q, null, 0, new C4626h90(this.T, this.R, null), 3);
                break;
            default:
                Za3.e((C3639dU) this.Q, this.S, this.T, this.R);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4894i90(C3639dU c3639dU, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(0);
        this.Q = c3639dU;
        this.R = c8322uy1;
        this.S = interfaceC6123mk1;
        this.T = context;
    }
}

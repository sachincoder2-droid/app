package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: hv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4828hv0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4828hv0(C3639dU c3639dU, Context context, int i) {
        super(0);
        this.P = i;
        this.Q = c3639dU;
        this.R = context;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractC5030if3.f(this.Q, null, 0, new C4560gv0(this.R, null), 3);
                break;
            case 1:
                AbstractC5030if3.f(this.Q, null, 0, new C4149fN2(this.R, null), 3);
                break;
            case 2:
                AbstractC5030if3.f(this.Q, null, 0, new C4417gN2(this.R, null), 3);
                break;
            case 3:
                AbstractC5030if3.f(this.Q, null, 0, new C4953iN2(this.R, null), 3);
                break;
            default:
                AbstractC5030if3.f(this.Q, null, 0, new C5219jN2(this.R, null), 3);
                break;
        }
        return UG2.a;
    }
}

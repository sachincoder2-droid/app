package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: hx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4838hx2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ C1029Jw2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4838hx2(Context context, C1029Jw2 c1029Jw2, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = c1029Jw2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        Context context = this.Q;
        C1029Jw2 c1029Jw2 = this.R;
        switch (this.P) {
            case 0:
                C2276Vw2 c2276Vw2 = C2276Vw2.a;
                C2276Vw2.r(c1029Jw2.a, context, false);
                break;
            default:
                C2276Vw2 c2276Vw3 = C2276Vw2.a;
                C2276Vw2.r(c1029Jw2.a, context, true);
                break;
        }
        return ug2;
    }
}

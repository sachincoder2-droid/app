package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class P32 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ C3532d42 R;
    public final /* synthetic */ InterfaceC2142Up0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P32(Context context, C3532d42 c3532d42, InterfaceC2142Up0 interfaceC2142Up0, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = c3532d42;
        this.S = interfaceC2142Up0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C3663da c3663da = new C3663da(1, this.S, InterfaceC2142Up0.class, "performHapticFeedback", "performHapticFeedback-CdsT49E(I)V", 0, 16);
                S32.h(this.Q, this.R, c3663da);
                break;
            default:
                C3663da c3663da2 = new C3663da(1, this.S, InterfaceC2142Up0.class, "performHapticFeedback", "performHapticFeedback-CdsT49E(I)V", 0, 17);
                S32.h(this.Q, this.R, c3663da2);
                break;
        }
        return UG2.a;
    }
}

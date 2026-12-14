package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class BR2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BR2(int i, int i2, Serializable serializable, Object obj, Object obj2) {
        super(2);
        this.P = i2;
        this.R = obj;
        this.S = serializable;
        this.T = obj2;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.Q | 1);
                WatchmanActivity watchmanActivity = WatchmanActivity.q0;
                ((WatchmanActivity) this.R).l((String) this.S, (InterfaceC6289nN0) this.T, c7639sQ, iE);
                break;
            default:
                int iE2 = Gf3.e(this.Q | 1);
                AbstractC7981tg3.d((C9529zT1) this.R, (C7038q92) ((InterfaceC0035Ai0) this.S), (C0761Hh2) ((InterfaceC0035Ai0) this.T), c7639sQ, iE2);
                break;
        }
        return UG2.a;
    }
}

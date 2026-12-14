package defpackage;

import com.getmaya.android.tapsend.TapReceiveActivity;

/* JADX INFO: renamed from: Kt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1121Kt2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ TapReceiveActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1121Kt2(TapReceiveActivity tapReceiveActivity, int i) {
        super(1);
        this.P = i;
        this.Q = tapReceiveActivity;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        TapReceiveActivity tapReceiveActivity = this.Q;
        switch (this.P) {
            case 0:
                int i = TapReceiveActivity.l0;
                tapReceiveActivity.l().a((String) obj);
                break;
            default:
                int i2 = TapReceiveActivity.l0;
                tapReceiveActivity.l().f((String) obj);
                tapReceiveActivity.finish();
                break;
        }
        return ug2;
    }
}

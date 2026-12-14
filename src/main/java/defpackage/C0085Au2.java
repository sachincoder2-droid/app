package defpackage;

import com.getmaya.android.tapsend.TapSendActivity;
import java.util.Set;

/* JADX INFO: renamed from: Au2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0085Au2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ TapSendActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0085Au2(TapSendActivity tapSendActivity, int i) {
        super(0);
        this.P = i;
        this.Q = tapSendActivity;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return C1852Ru2.i.r(this.Q);
            case 1:
                Set set = TapSendActivity.n0;
                TapSendActivity tapSendActivity = this.Q;
                C1852Ru2 c1852Ru2L = tapSendActivity.l();
                C1228Lu2 c1228Lu2 = c1852Ru2L.f;
                c1852Ru2L.d(C2060Tu2.b);
                if (c1228Lu2 != null) {
                    C1852Ru2.j(c1228Lu2);
                }
                tapSendActivity.finish();
                return UG2.a;
            case 2:
                Set set2 = TapSendActivity.n0;
                TapSendActivity tapSendActivity2 = this.Q;
                tapSendActivity2.l().g();
                tapSendActivity2.finish();
                return UG2.a;
            case 3:
                Set set3 = TapSendActivity.n0;
                this.Q.l().h();
                return UG2.a;
            default:
                Set set4 = TapSendActivity.n0;
                this.Q.m();
                return UG2.a;
        }
    }
}

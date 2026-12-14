package defpackage;

import com.getmaya.android.tapsend.TapSendActivity;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Bu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0189Bu2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ TapSendActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0189Bu2(TapSendActivity tapSendActivity, int i) {
        super(2);
        this.P = i;
        this.Q = tapSendActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        UG2 ug2 = UG2.a;
        int i = 6;
        int i2 = 0;
        TapSendActivity tapSendActivity = this.Q;
        int i3 = 2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    Set set = TapSendActivity.n0;
                    AbstractC4088f83.h((AbstractC6168mv2) I2.f(tapSendActivity.l().c, c7639sQ).getValue(), (List) tapSendActivity.j0.getValue(), (List) tapSendActivity.k0.getValue(), tapSendActivity.getIntent().getIntExtra("tapsend_skipped", 0), new C0085Au2(tapSendActivity, 1), new C0085Au2(tapSendActivity, i3), new C0085Au2(tapSendActivity, 3), new C2316Wg2(tapSendActivity, i), new C0085Au2(tapSendActivity, 4), c7639sQ, 576);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7959tc1.a(ZF2.m(-185968659, c7639sQ2, new C0189Bu2(tapSendActivity, i2)), c7639sQ2, 6);
                }
                break;
        }
        return ug2;
    }
}

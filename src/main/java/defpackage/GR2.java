package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;

/* JADX INFO: loaded from: classes.dex */
public final class GR2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WatchmanActivity Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GR2(WatchmanActivity watchmanActivity, String str, int i) {
        super(2);
        this.P = i;
        this.Q = watchmanActivity;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    WatchmanActivity watchmanActivity = this.Q;
                    InterfaceC6123mk1 interfaceC6123mk1B = T03.b(watchmanActivity.i0, c7639sQ);
                    int i = ((C9522zR2) interfaceC6123mk1B.getValue()).a;
                    int i2 = ((C9522zR2) interfaceC6123mk1B.getValue()).b;
                    String str = ((C9522zR2) interfaceC6123mk1B.getValue()).c;
                    int i3 = ((C9522zR2) interfaceC6123mk1B.getValue()).d;
                    Integer num = ((C9522zR2) interfaceC6123mk1B.getValue()).e;
                    boolean z = Je3.l(watchmanActivity).b != 4;
                    WatchmanActivity.m(this.Q, i, i2, str, i3, num, this.R, z, new FR2(watchmanActivity, 0), new FR2(watchmanActivity, 1), c7639sQ, 1073741824);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7959tc1.a(ZF2.m(1185565016, c7639sQ2, new GR2(this.Q, this.R, 0)), c7639sQ2, 6);
                }
                break;
        }
        return UG2.a;
    }
}

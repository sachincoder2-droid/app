package defpackage;

import com.getmaya.android.tapsend.TapShareActivity;

/* JADX INFO: renamed from: tv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8043tv2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ TapShareActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8043tv2(TapShareActivity tapShareActivity, int i) {
        super(2);
        this.P = i;
        this.Q = tapShareActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    TapShareActivity tapShareActivity = this.Q;
                    I2.b((Y92) tapShareActivity.i0.getValue(), new C7775sv2(tapShareActivity, 0), new C7775sv2(tapShareActivity, 1), new C7775sv2(tapShareActivity, 2), c7639sQ, 0);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7959tc1.a(ZF2.m(-1502608307, c7639sQ2, new C8043tv2(this.Q, 0)), c7639sQ2, 6);
                }
                break;
        }
        return UG2.a;
    }
}

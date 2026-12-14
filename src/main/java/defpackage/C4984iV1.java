package defpackage;

import com.getmaya.android.ring.RingActivity;

/* JADX INFO: renamed from: iV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4984iV1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ RingActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4984iV1(RingActivity ringActivity, int i) {
        super(0);
        this.P = i;
        this.Q = ringActivity;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        RingActivity ringActivity = this.Q;
        switch (this.P) {
            case 0:
                int i = RingActivity.j0;
                ringActivity.l();
                break;
            default:
                int i2 = RingActivity.j0;
                ringActivity.l();
                break;
        }
        return ug2;
    }
}

package defpackage;

import com.getmaya.android.tapsend.TapShareActivity;
import java.util.List;

/* JADX INFO: renamed from: sv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7775sv2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ TapShareActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7775sv2(TapShareActivity tapShareActivity, int i) {
        super(0);
        this.P = i;
        this.Q = tapShareActivity;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                TapShareActivity tapShareActivity = this.Q;
                tapShareActivity.j0.set(true);
                tapShareActivity.finish();
                break;
            case 1:
                this.Q.finish();
                break;
            default:
                TapShareActivity tapShareActivity2 = this.Q;
                List list = tapShareActivity2.l0;
                if (!list.isEmpty()) {
                    AbstractC5030if3.f(AbstractC8790wh3.a(tapShareActivity2), null, 0, new C9115xv2(tapShareActivity2.getApplicationContext(), tapShareActivity2, list, null), 3);
                }
                break;
        }
        return UG2.a;
    }
}

package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.ui.facelock.FaceLockActivity;
import java.util.Set;

/* JADX INFO: renamed from: ma0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6073ma0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ FaceLockActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6073ma0(FaceLockActivity faceLockActivity, int i) {
        super(2);
        this.P = i;
        this.Q = faceLockActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        UG2 ug2 = UG2.a;
        FaceLockActivity faceLockActivity = this.Q;
        int i = 0;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    int i2 = FaceLockActivity.l0;
                    c7639sQ.Z(1501300658, faceLockActivity.m());
                    String strI = AbstractC5952m63.i(R.string.settings_safety_lock_this_app, c7639sQ);
                    String str = (String) faceLockActivity.j0.getValue();
                    if (AbstractC8011tn2.o(str)) {
                        str = strI;
                    }
                    Set set = AbstractC0731Ha0.a;
                    AbstractC0419Ea0.a(str, "app:".concat(faceLockActivity.m()), new C5805la0(faceLockActivity, i), new C5805la0(faceLockActivity, 1), null, null, null, null, c7639sQ, 0, 240);
                    c7639sQ.r(false);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7959tc1.a(ZF2.m(-813958818, c7639sQ2, new C6073ma0(faceLockActivity, i)), c7639sQ2, 6);
                }
                break;
        }
        return ug2;
    }
}

package defpackage;

import com.getmaya.android.ui.facelock.FaceLockActivity;
import java.util.Set;

/* JADX INFO: renamed from: la0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5805la0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ FaceLockActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5805la0(FaceLockActivity faceLockActivity, int i) {
        super(0);
        this.P = i;
        this.Q = faceLockActivity;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                FaceLockActivity faceLockActivity = this.Q;
                faceLockActivity.k0 = true;
                C0939Ja0 c0939Ja0 = C0939Ja0.a;
                Set set = AbstractC0731Ha0.a;
                String strConcat = "app:".concat(faceLockActivity.m());
                synchronized (c0939Ja0) {
                    C0939Ja0.e(Long.MAX_VALUE, strConcat);
                }
                faceLockActivity.finish();
                return UG2.a;
            default:
                FaceLockActivity.l(this.Q);
                return UG2.a;
        }
    }
}

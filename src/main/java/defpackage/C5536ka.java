package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;

/* JADX INFO: renamed from: ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5536ka extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6608oa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5536ka(C6608oa c6608oa, int i) {
        super(0);
        this.P = i;
        this.Q = c6608oa;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        int actionMasked;
        switch (this.P) {
            case 0:
                C6608oa c6608oa = this.Q;
                MotionEvent motionEvent = c6608oa.b1;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    c6608oa.c1 = SystemClock.uptimeMillis();
                    c6608oa.post(c6608oa.f1);
                }
                return UG2.a;
            default:
                return this.Q.get_viewTreeOwners();
        }
    }
}

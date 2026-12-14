package defpackage;

import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9555za extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0106Ba Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9555za(C0106Ba c0106Ba, int i) {
        super(1);
        this.P = i;
        this.Q = c0106Ba;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                C0106Ba c0106Ba = this.Q;
                return Boolean.valueOf(c0106Ba.d.getParent().requestSendAccessibilityEvent(c0106Ba.d, (AccessibilityEvent) obj));
            default:
                R02 r02 = (R02) obj;
                C0106Ba c0106Ba2 = this.Q;
                c0106Ba2.getClass();
                if (r02.P.contains(r02)) {
                    c0106Ba2.d.getSnapshotObserver().a(r02, c0106Ba2.M, new D1(3, r02, c0106Ba2));
                }
                return UG2.a;
        }
    }
}

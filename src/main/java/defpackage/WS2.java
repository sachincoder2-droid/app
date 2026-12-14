package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class WS2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ MayaAccessibilityService P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ C9632zr S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WS2(MayaAccessibilityService mayaAccessibilityService, int i, int i2, C9632zr c9632zr, int i3) {
        super(1);
        this.P = mayaAccessibilityService;
        this.Q = i;
        this.R = i2;
        this.S = c9632zr;
        this.T = i3;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        this.P.getClass();
        C9632zr c9632zrE = MayaAccessibilityService.e((AccessibilityNodeInfo) obj);
        boolean z = false;
        if (c9632zrE != null) {
            if (c9632zrE.d > this.Q) {
                if (c9632zrE.b < this.R) {
                    double d = (c9632zrE.a + c9632zrE.c) / 2;
                    this.S.getClass();
                    if (d > (((double) this.T) * 0.3d) + ((double) 0)) {
                        z = true;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}

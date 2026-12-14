package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: renamed from: uB0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8116uB0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaAccessibilityService Q;
    public final /* synthetic */ C9632zr R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8116uB0(MayaAccessibilityService mayaAccessibilityService, C9632zr c9632zr, int i) {
        super(1);
        this.P = i;
        this.Q = mayaAccessibilityService;
        this.R = c9632zr;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z;
        CharSequence text;
        switch (this.P) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                MayaAccessibilityService mayaAccessibilityService = this.Q;
                mayaAccessibilityService.getClass();
                C9632zr c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo);
                if (c9632zrE == null) {
                    z = false;
                } else if (!this.R.b(c9632zrE.d(), c9632zrE.e()) || (text = accessibilityNodeInfo.getText()) == null || AbstractC8011tn2.o(text) || !mayaAccessibilityService.y(accessibilityNodeInfo)) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                this.Q.getClass();
                return Boolean.valueOf(AbstractC2894ag3.b(MayaAccessibilityService.e(accessibilityNodeInfo2), this.R) && accessibilityNodeInfo2.isClickable());
        }
    }
}

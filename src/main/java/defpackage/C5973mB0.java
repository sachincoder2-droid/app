package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: renamed from: mB0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5973mB0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ BB0 Q;
    public final /* synthetic */ MayaAccessibilityService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5973mB0(BB0 bb0, MayaAccessibilityService mayaAccessibilityService, int i) {
        super(0);
        this.P = i;
        this.Q = bb0;
        this.R = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return BB0.a(this.Q, this.R);
            case 1:
                C8441vP1 c8441vP1R = this.Q.r(this.R);
                if (AbstractC4635hB0.j(c8441vP1R) == 4) {
                    return c8441vP1R;
                }
                return null;
            case 2:
                C8441vP1 c8441vP1R2 = this.Q.r(this.R);
                if (AbstractC4635hB0.j(c8441vP1R2) != 3) {
                    return c8441vP1R2;
                }
                return null;
            case 3:
                this.Q.getClass();
                return (AccessibilityNodeInfo) AbstractC6552oM.K(BB0.B(this.R, "layout_comment_thread_edittext_multiline"));
            case 4:
                this.Q.getClass();
                return (AccessibilityNodeInfo) AbstractC6552oM.K(BB0.B(this.R, "layout_comment_thread_post_button_icon"));
            default:
                this.Q.getClass();
                return (AccessibilityNodeInfo) AbstractC6552oM.K(BB0.B(this.R, "clips_tab"));
        }
    }
}

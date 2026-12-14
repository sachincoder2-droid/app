package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: renamed from: Dh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0345Dh2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C1488Oh2 Q;
    public final /* synthetic */ MayaAccessibilityService R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0345Dh2(C1488Oh2 c1488Oh2, MayaAccessibilityService mayaAccessibilityService, String str, int i) {
        super(0);
        this.P = i;
        this.Q = c1488Oh2;
        this.R = mayaAccessibilityService;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        CharSequence text;
        String string;
        String string2;
        switch (this.P) {
            case 0:
                this.Q.getClass();
                return C1488Oh2.d(this.R, this.S);
            default:
                String strConcat = "com.instagram.android:id/".concat("action_bar_title");
                this.Q.getClass();
                AccessibilityNodeInfo accessibilityNodeInfoD = C1488Oh2.d(this.R, strConcat);
                if (accessibilityNodeInfoD == null || (text = accessibilityNodeInfoD.getText()) == null || (string = text.toString()) == null || (string2 = AbstractC5868ln2.s0(string).toString()) == null || !string2.equalsIgnoreCase(this.S)) {
                    return null;
                }
                return string2;
        }
    }
}

package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: renamed from: rZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7407rZ extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ MayaAccessibilityService Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7407rZ(MayaAccessibilityService mayaAccessibilityService, String str) {
        super(1);
        this.Q = mayaAccessibilityService;
        this.R = str;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        CharSequence contentDescription;
        String string;
        String string2;
        boolean z;
        boolean zC;
        String str = this.R;
        MayaAccessibilityService mayaAccessibilityService = this.Q;
        switch (this.P) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                CharSequence text = accessibilityNodeInfo.getText();
                return Boolean.valueOf(!((text == null || (string2 = text.toString()) == null || !AbstractC5868ln2.x(string2, str, true)) && ((contentDescription = accessibilityNodeInfo.getContentDescription()) == null || (string = contentDescription.toString()) == null || !AbstractC5868ln2.x(string, str, true))) && mayaAccessibilityService.y(accessibilityNodeInfo));
            default:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                CharSequence contentDescription2 = accessibilityNodeInfo2.getContentDescription();
                if (contentDescription2 == null) {
                    contentDescription2 = accessibilityNodeInfo2.getText();
                }
                String string3 = contentDescription2 != null ? contentDescription2.toString() : null;
                if (mayaAccessibilityService.y(accessibilityNodeInfo2)) {
                    LQ1 lq1 = AbstractC8145uI1.a;
                    CharSequence text2 = accessibilityNodeInfo2.getText();
                    if (text2 == null) {
                        text2 = accessibilityNodeInfo2.getContentDescription();
                    }
                    if (AbstractC8145uI1.a(text2 != null ? text2.toString() : null) == null) {
                        String strB = AbstractC8145uI1.b(string3);
                        String strB2 = AbstractC8145uI1.b(str);
                        if (strB2.length() != 0 && strB.length() > strB2.length()) {
                            if (AbstractC5868ln2.x(string3 == null ? "" : string3, "प्रायोजित", false) || AbstractC8011tn2.u(strB, "sponsored", false) || AbstractC5868ln2.x(strB, " sponsored ", false) || AbstractC8011tn2.l(strB, " sponsored", false) || (AbstractC8011tn2.u(strB, "ad ", false) && !AbstractC8011tn2.u(strB2, "ad ", false))) {
                                zC = false;
                            } else {
                                zC = AbstractC8145uI1.c(string3, str);
                            }
                        } else {
                            zC = false;
                        }
                        z = zC;
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7407rZ(String str, MayaAccessibilityService mayaAccessibilityService) {
        super(1);
        this.R = str;
        this.Q = mayaAccessibilityService;
    }
}

package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: lB0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5705lB0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaAccessibilityService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5705lB0(MayaAccessibilityService mayaAccessibilityService, int i) {
        super(1);
        this.P = i;
        this.Q = mayaAccessibilityService;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String string;
        String string2;
        String string3;
        boolean z = false;
        MayaAccessibilityService mayaAccessibilityService = this.Q;
        switch (this.P) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                if (AbstractC2894ag3.b(contentDescription != null ? contentDescription.toString() : null, "Playback") && accessibilityNodeInfo.isClickable() && mayaAccessibilityService.y(accessibilityNodeInfo)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                return Boolean.valueOf(MayaAccessibilityService.a(mayaAccessibilityService, (AccessibilityNodeInfo) obj));
            case 2:
                return Boolean.valueOf(MayaAccessibilityService.a(mayaAccessibilityService, (AccessibilityNodeInfo) obj));
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo2)) {
                    LQ1 lq1 = AbstractC8145uI1.a;
                    CharSequence text = accessibilityNodeInfo2.getText();
                    if (text == null) {
                        text = accessibilityNodeInfo2.getContentDescription();
                    }
                    if (AbstractC8145uI1.a(text != null ? text.toString() : null) != null) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 4:
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo3.isClickable() && mayaAccessibilityService.y(accessibilityNodeInfo3)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                AccessibilityNodeInfo accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo4)) {
                    CharSequence contentDescription2 = accessibilityNodeInfo4.getContentDescription();
                    string = contentDescription2 != null ? contentDescription2.toString() : null;
                    if (AbstractC8011tn2.u(AbstractC5868ln2.s0(string != null ? string : "").toString().toLowerCase(Locale.ROOT), "like button", false)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 6:
                AccessibilityNodeInfo accessibilityNodeInfo5 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo5)) {
                    CharSequence contentDescription3 = accessibilityNodeInfo5.getContentDescription();
                    string = contentDescription3 != null ? contentDescription3.toString() : null;
                    if (AbstractC8011tn2.u(AbstractC5868ln2.s0(string != null ? string : "").toString().toLowerCase(Locale.ROOT), "reels, tab", false)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 7:
                AccessibilityNodeInfo accessibilityNodeInfo6 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo6) && accessibilityNodeInfo6.isClickable()) {
                    CharSequence contentDescription4 = accessibilityNodeInfo6.getContentDescription();
                    if (contentDescription4 == null) {
                        contentDescription4 = accessibilityNodeInfo6.getText();
                    }
                    if (contentDescription4 != null && (string2 = contentDescription4.toString()) != null && (string3 = AbstractC5868ln2.s0(string2).toString()) != null && string3.equalsIgnoreCase("Send")) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 8:
                AccessibilityNodeInfo accessibilityNodeInfo7 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo7) && AbstractC2894ag3.b(accessibilityNodeInfo7.getViewIdResourceName(), "com.instagram.android:id/".concat("row_search_user_username"))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                AccessibilityNodeInfo accessibilityNodeInfo8 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo8) && AbstractC2894ag3.b(accessibilityNodeInfo8.getViewIdResourceName(), "com.instagram.android:id/".concat("row_search_keyword_subtitle"))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 10:
                AccessibilityNodeInfo accessibilityNodeInfo9 = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo9.isEditable() && mayaAccessibilityService.y(accessibilityNodeInfo9)) {
                    List list = AbstractC4057f22.a;
                    CharSequence contentDescription5 = accessibilityNodeInfo9.getContentDescription();
                    if (AbstractC4057f22.a(contentDescription5 != null ? contentDescription5.toString() : null)) {
                        z = true;
                    } else {
                        CharSequence text2 = accessibilityNodeInfo9.getText();
                        if (AbstractC4057f22.a(text2 != null ? text2.toString() : null)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 11:
                AccessibilityNodeInfo accessibilityNodeInfo10 = (AccessibilityNodeInfo) obj;
                List list2 = UT2.a;
                mayaAccessibilityService.getClass();
                if (!UT2.b(MayaAccessibilityService.A(accessibilityNodeInfo10))) {
                    CharSequence text3 = accessibilityNodeInfo10.getText();
                    z = UT2.b(text3 != null ? text3.toString() : null);
                }
                return Boolean.valueOf(z);
            case 12:
                AccessibilityNodeInfo accessibilityNodeInfo11 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo11)) {
                    CharSequence contentDescription6 = accessibilityNodeInfo11.getContentDescription();
                    string = contentDescription6 != null ? contentDescription6.toString() : null;
                    String lowerCase = AbstractC5868ln2.s0(string != null ? string : "").toString().toLowerCase(Locale.ROOT);
                    if (AbstractC8011tn2.u(lowerCase, "like this video", false) || lowerCase.equals("like")) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case TYPE_UINT32_VALUE:
                AccessibilityNodeInfo accessibilityNodeInfo12 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo12) && accessibilityNodeInfo12.getContentDescription() != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                AccessibilityNodeInfo accessibilityNodeInfo13 = (AccessibilityNodeInfo) obj;
                if (mayaAccessibilityService.y(accessibilityNodeInfo13) && accessibilityNodeInfo13.getContentDescription() != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}

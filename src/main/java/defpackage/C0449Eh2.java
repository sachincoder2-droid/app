package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Locale;

/* JADX INFO: renamed from: Eh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0449Eh2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C1488Oh2 Q;
    public final /* synthetic */ MayaAccessibilityService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0449Eh2(C1488Oh2 c1488Oh2, MayaAccessibilityService mayaAccessibilityService, int i) {
        super(0);
        this.P = i;
        this.Q = c1488Oh2;
        this.R = mayaAccessibilityService;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf  */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        CharSequence text;
        String string;
        DB0 db0;
        switch (this.P) {
            case 0:
                String strConcat = "com.instagram.android:id/".concat("layout_comment_thread_post_button_icon");
                this.Q.getClass();
                return C1488Oh2.d(this.R, strConcat);
            case 1:
                String strConcat2 = "com.instagram.android:id/".concat("profile_header_follow_button");
                this.Q.getClass();
                AccessibilityNodeInfo accessibilityNodeInfoD = C1488Oh2.d(this.R, strConcat2);
                if (accessibilityNodeInfoD == null || (text = accessibilityNodeInfoD.getText()) == null || (string = text.toString()) == null) {
                    return null;
                }
                String lowerCase = AbstractC5868ln2.s0(string).toString().toLowerCase(Locale.ROOT);
                DB0 db1 = DB0.Q;
                DB0 db2 = DB0.P;
                switch (lowerCase) {
                    case "follow":
                        db0 = DB0.O;
                        break;
                    case "requested":
                        db0 = db1;
                        break;
                    case "following":
                        db0 = db2;
                        break;
                    case "follow back":
                        db0 = DB0.O;
                        break;
                    default:
                        db0 = DB0.R;
                        break;
                }
                if (db0 == db2 || db0 == db1) {
                    return db0;
                }
                return null;
            case 2:
                String strConcat3 = "com.instagram.android:id/".concat("row_thread_composer_edittext");
                this.Q.getClass();
                return C1488Oh2.d(this.R, strConcat3);
            case 3:
                String strConcat4 = "com.instagram.android:id/".concat("row_thread_composer_edittext");
                this.Q.getClass();
                AccessibilityNodeInfo accessibilityNodeInfoD2 = C1488Oh2.d(this.R, strConcat4);
                if (accessibilityNodeInfoD2 == null) {
                    return null;
                }
                try {
                    accessibilityNodeInfoD2.refresh();
                    break;
                } catch (Throwable unused) {
                }
                CharSequence text2 = accessibilityNodeInfoD2.getText();
                String string2 = text2 != null ? text2.toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                if (string2.length() == 0 || AbstractC8011tn2.u(string2, "Message", false)) {
                    return Boolean.TRUE;
                }
                return null;
            default:
                String strConcat5 = "com.instagram.android:id/".concat("action_bar_search_edit_text");
                this.Q.getClass();
                return C1488Oh2.d(this.R, strConcat5);
        }
    }
}

package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class YZ1 {
    public static final LinkedHashMap a = new LinkedHashMap();
    public static final HashMap b = new HashMap();
    public static SZ1 c;
    public static long d;
    public static long e;

    public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        String string2;
        String string3;
        String string4;
        StringBuilder sb = new StringBuilder();
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        String str = "-";
        if (viewIdResourceName == null) {
            viewIdResourceName = "-";
        }
        sb.append(viewIdResourceName);
        sb.append('|');
        CharSequence className = accessibilityNodeInfo.getClassName();
        if (className == null) {
            className = "-";
        }
        sb.append(className);
        sb.append('|');
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || (string4 = text.toString()) == null || (string = AbstractC5868ln2.s0(string4).toString()) == null) {
            string = "-";
        }
        sb.append(string);
        sb.append('|');
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null && (string2 = contentDescription.toString()) != null && (string3 = AbstractC5868ln2.s0(string2).toString()) != null) {
            str = string3;
        }
        sb.append(str);
        return sb.toString();
    }

    public static void b() {
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            try {
                if (!linkedHashMap.isEmpty()) {
                    e = System.currentTimeMillis();
                }
                linkedHashMap.clear();
                b.clear();
                c = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

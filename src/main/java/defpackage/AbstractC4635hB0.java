package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: hB0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4635hB0 {
    public static final List a = AbstractC6820pM.i("bottom_sheet_drag_handle_frame", "layout_comment_thread_edittext_multiline");
    public static final Set b = B52.i("next", "up", "upar", "uppar", "upper", "ooper", "agli", "agla", "agle", "aage");
    public static final Set c = B52.i("agli", "agla", "upar", "uppar", "अगली", "अगला", "ऊपर", "उपर", "आगे");
    public static final Set d = B52.i("previous", "prev", "back", "down", "niche", "neeche", "nichey", "neche", "pichhli", "pichli", "pichla", "pichhla", "peeche", "piche", "wapas");
    public static final Set e = B52.i("pichhl", "pichl", "peeche", "niche", "neeche", "पिछली", "पिछला", "पीछे", "नीचे", "निचे");

    static {
        B52.i("open", "next", "previous", "prev", "back", "like", "unlike", "auto_scroll_on", "auto_scroll", "auto", "auto_on", "autoscroll", "auto_scroll_off", "auto_off", "skip_ads_on", "skip_ads", "skip_ads_off");
    }

    public static String a(C8441vP1 c8441vP1) {
        String strE = e(c8441vP1);
        if (strE == null) {
            return null;
        }
        String str = c8441vP1.g;
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        return NK.g(strE, "|", string);
    }

    public static String b(C8441vP1 c8441vP1) {
        String string;
        String string2;
        String str = c8441vP1.f;
        if (str != null && (string2 = AbstractC5868ln2.s0(str).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                return string2;
            }
        }
        String str2 = c8441vP1.e;
        if (str2 == null || (string = AbstractC5868ln2.s0(str2).toString()) == null || !AbstractC8011tn2.u(string, "Reel by ", true)) {
            return null;
        }
        String string3 = AbstractC5868ln2.s0(string.substring(8)).toString();
        if (string3.length() > 0) {
            return string3;
        }
        return null;
    }

    public static boolean c(String str, String str2) {
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String string2 = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
        String str3 = string2 != null ? string2 : "";
        return string.length() > 0 && str3.length() > 0 && !string.equals(str3);
    }

    public static boolean d(C8441vP1 c8441vP1) {
        String str = c8441vP1.e;
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String str2 = c8441vP1.f;
        String string2 = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
        String str3 = string2 != null ? string2 : "";
        if (string.length() == 0 || str3.length() == 0) {
            return false;
        }
        if (!AbstractC8011tn2.u(string, "Reel by ", true)) {
            return true;
        }
        String string3 = AbstractC5868ln2.s0(string.substring(8)).toString();
        return string3.length() == 0 || AbstractC8011tn2.u(str3, string3, true);
    }

    public static String e(C8441vP1 c8441vP1) {
        String str = c8441vP1.e;
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        String str2 = c8441vP1.f;
        String string2 = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
        return NK.g(string, "|", string2 != null ? string2 : "");
    }

    public static boolean f(C8441vP1 c8441vP1) {
        String string;
        String str = c8441vP1.l;
        return !(str == null || (string = AbstractC5868ln2.w0(str).toString()) == null || !AbstractC8011tn2.u(string, "Sponsored", true)) || c8441vP1.m;
    }

    public static boolean g(int i) {
        return i == 4 || i == 5;
    }

    public static int h(C8441vP1 c8441vP1) {
        if (c8441vP1.i == 1) {
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = c8441vP1.j;
            if (AbstractC2894ag3.b(bool2, bool)) {
                return 1;
            }
            if (AbstractC2894ag3.b(bool2, Boolean.FALSE) && AbstractC8011tn2.n(c8441vP1.k, "Like")) {
                return 2;
            }
        }
        return 3;
    }

    public static String i(String str) {
        if (str == null) {
            str = "";
        }
        return AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(str.toLowerCase(Locale.ROOT)).replaceAll(" ")).toString();
    }

    public static int j(C8441vP1 c8441vP1) {
        if (!AbstractC2894ag3.b(c8441vP1.a, "com.instagram.android")) {
            return 1;
        }
        if (!c8441vP1.b) {
            return 2;
        }
        if (c8441vP1.d) {
            return 3;
        }
        return c8441vP1.c ? 4 : 5;
    }

    public static int k(String str, List list) {
        String strI = i(str);
        if (strI.length() == 0 || list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(i((String) it.next()), strI, false) && (i = i + 1) < 0) {
                AbstractC6820pM.p();
                throw null;
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:27:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:1: B:17:0x0033->B:28:?, LOOP_END, SYNTHETIC] */
    public static final boolean l(ArrayList arrayList, String str, Set set, Set set2) {
        Set set3;
        Iterator it;
        if (arrayList.isEmpty()) {
            set3 = set2;
            if (!(set3 instanceof Collection) && set3.isEmpty()) {
                return false;
            }
            it = set3.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
                }
            }
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (set.contains((String) it2.next())) {
            }
        }
        set3 = set2;
        if (!(set3 instanceof Collection)) {
        }
        it = set3.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
            }
        }
        return false;
        return true;
    }

    public static boolean m(EnumC5004ia1 enumC5004ia1) {
        return (enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S) ? false : true;
    }
}

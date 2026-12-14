package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: mo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6140mo2 {
    public static final List a = AbstractC6820pM.i("send", "post", "submit", "search", "reply", "publish", "share comment", "bhejo", "bhejen", "bheje", "भेजें", "भेजे", "भेजो", "पोस्ट", "খুঁজুন", "পাঠান");
    public static final List b = AbstractC6820pM.i("mic", "voice", "record", "audio", "emoji", "sticker", "gif", "attach", "camera", "gallery", "photo", "plus", "add", "more", "menu", "back", "close", "cancel", "clear", "profile", "repost");

    public static boolean a(String str, String str2) {
        return Pattern.compile("(^|[^a-z])" + Pattern.quote(str2) + "([^a-z]|$)").matcher(str).find();
    }

    public static boolean b(C9632zr c9632zr, C2493Xz c2493Xz) {
        C9632zr c9632zr2 = c2493Xz.e;
        return c9632zr2.e() >= c9632zr.b + (-48) && c9632zr2.e() <= c9632zr.d + 48;
    }

    public static boolean c(C2493Xz c2493Xz) {
        String strF = f(c2493Xz);
        List list = b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (a(strF, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(String str, String str2) {
        return (str2 == null || str2.equals(str) || !AbstractC2894ag3.b(AbstractC5868ln2.v0(str2, '\n', '\r', ' '), AbstractC5868ln2.u0(str).toString())) ? false : true;
    }

    public static C2493Xz e(C9632zr c9632zr, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            C2493Xz c2493Xz = (C2493Xz) obj;
            if (c2493Xz.f && c2493Xz.h && !c2493Xz.g) {
                C9632zr c9632zr2 = c2493Xz.e;
                if (!AbstractC2894ag3.b(c9632zr2, c9632zr) && b(c9632zr, c2493Xz) && c9632zr2.d() > c9632zr.d() && c2493Xz.c().equals("(no label)") && !c(c2493Xz)) {
                    arrayList2.add(obj);
                }
            }
        }
        return (C2493Xz) AbstractC6552oM.i0(arrayList2);
    }

    public static String f(C2493Xz c2493Xz) {
        String str = c2493Xz.d;
        return AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{c2493Xz.b, c2493Xz.c, str != null ? str.replace('_', ' ') : null}), " ", null, null, null, 62).toLowerCase(Locale.ROOT);
    }
}

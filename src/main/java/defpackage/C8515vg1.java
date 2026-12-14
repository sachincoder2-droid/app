package defpackage;

import java.nio.charset.StandardCharsets;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: vg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8515vg1 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("EEE, d MMM yyyy HH:mm:ss Z", Locale.ENGLISH);

    public static List a(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{',', ';', ' ', '\n'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5868ln2.t0(AbstractC5868ln2.s0((String) it.next()).toString(), '<', '>'));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (d((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        return AbstractC6552oM.C(arrayList3);
    }

    public static String b(String str, String str2, List list, List list2, String str3, String str4, String str5) {
        String str6 = ZonedDateTime.now().format(a);
        C3348cO0 c3348cO0 = new C3348cO0();
        String string = AbstractC5868ln2.s0(str).toString();
        String strC = c(str2);
        if (strC.length() != 0) {
            string = AbstractC7055qD2.k(strC, " <", string, ">");
        }
        c3348cO0.add("From: " + string);
        c3348cO0.add("To: ".concat(AbstractC6552oM.Q(list, ", ", null, null, null, 62)));
        if (!list2.isEmpty()) {
            c3348cO0.add("Cc: ".concat(AbstractC6552oM.Q(list2, ", ", null, null, null, 62)));
        }
        c3348cO0.add("Subject: " + c(str3));
        c3348cO0.add("Date: ".concat(str6));
        c3348cO0.add("Message-ID: <" + str5 + ">");
        c3348cO0.add("MIME-Version: 1.0");
        c3348cO0.add("Content-Type: text/plain; charset=UTF-8");
        c3348cO0.add("Content-Transfer-Encoding: base64");
        return AbstractC7055qD2.k(AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO0), "\r\n", null, null, null, 62), "\r\n\r\n", AbstractC6552oM.Q(AbstractC5868ln2.w(76, Base64.getEncoder().encodeToString(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str4, "\r\n", "\n", false), "\r", "\n", false), "\n", "\r\n", false).getBytes(StandardCharsets.UTF_8))), "\r\n", null, null, null, 62), "\r\n");
    }

    public static String c(String str) {
        String string = AbstractC5868ln2.s0(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "\r", " ", false), "\n", " ", false)).toString();
        if (string.length() == 0) {
            return "";
        }
        for (int i = 0; i < string.length(); i++) {
            char cCharAt = string.charAt(i);
            if (' ' > cCharAt || cCharAt >= 127) {
                return AbstractC6079mb1.e("=?UTF-8?B?", Base64.getEncoder().encodeToString(string.getBytes(StandardCharsets.UTF_8)), "?=");
            }
        }
        return string;
    }

    public static boolean d(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        int length = string.length();
        if (3 > length || length >= 255) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < string.length(); i2++) {
            if (string.charAt(i2) == '@') {
                i++;
            }
        }
        if (i != 1) {
            return false;
        }
        List listE0 = AbstractC5868ln2.e0(string, new String[]{"@"});
        String str2 = (String) listE0.get(0);
        String str3 = (String) listE0.get(1);
        if (str2.length() == 0 || str3.length() == 0) {
            return false;
        }
        for (int i3 = 0; i3 < string.length(); i3++) {
            char cCharAt = string.charAt(i3);
            if (Qg3.j(cCharAt) || cCharAt == '<' || cCharAt == '>' || cCharAt == ',') {
                return false;
            }
        }
        return (!AbstractC5868ln2.y(str3, '.') || AbstractC5868ln2.f0(str3, '.') || AbstractC5868ln2.C(str3, '.')) ? false : true;
    }
}

package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: lq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5878lq0 {
    public static final C5878lq0 a = new C5878lq0();
    public static final C8791wi b = new C8791wi();
    public static String c;
    public static String d;
    public static long e;

    public final synchronized String a() {
        C8791wi c8791wi = b;
        if (c8791wi.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (C5610kq0 c5610kq0 : AbstractC6552oM.m0(5, AbstractC6552oM.q0(c8791wi))) {
            String str = c5610kq0.c ? "you replied, in " : "";
            String str2 = c5610kq0.a;
            if (AbstractC8011tn2.o(str2)) {
                str2 = "unknown";
            }
            String str3 = "- (" + str + ((Object) str2) + ") " + AbstractC5868ln2.p0(260, AbstractC5868ln2.s0(c5610kq0.b.replace('\n', ' ')).toString());
            if (sb.length() + str3.length() > 1800) {
                break;
            }
            sb.append(str3);
            sb.append('\n');
        }
        return AbstractC5868ln2.s0(sb.toString()).toString();
    }

    public final synchronized String b() {
        Object objPrevious;
        String str;
        try {
            List listQ0 = AbstractC6552oM.q0(b);
            ListIterator listIterator = listQ0.listIterator(listQ0.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                C5610kq0 c5610kq0 = (C5610kq0) objPrevious;
                if (!c5610kq0.c && (!AbstractC8011tn2.o(c5610kq0.a))) {
                    break;
                }
            }
            C5610kq0 c5610kq1 = (C5610kq0) objPrevious;
            str = c5610kq1 != null ? c5610kq1.a : null;
            if (str == null) {
                str = "";
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }
}

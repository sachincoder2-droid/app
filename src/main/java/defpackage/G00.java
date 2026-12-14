package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class G00 {
    public static final LQ1 a = new LQ1("(?<!\\d)(\\d{4})[ -]?(\\d{4})[ -]?(\\d{4})(?!\\d)");
    public static final LQ1 b = new LQ1("\\b([A-Z]{5})(\\d{4})([A-Z])\\b");
    public static final LQ1 c = new LQ1("(?<!\\d)(?:\\d[ -]?){12,18}(\\d{4})(?!\\d)");
    public static final LQ1 d = new LQ1("(?im)^.*\\b(password|passcode|otp|cvv|upi\\s?pin|mpin|atm\\s?pin)\\b.*$");
    public static final LQ1 e = new LQ1("(?i)\\b(a/?c|account)\\s*(no\\.?|number|#)?\\s*[:.]?\\s*(\\d{6,14})(\\d{4})\\b");

    public static final void a(String str, StringBuilder sb, ArrayList arrayList) {
        String strL = AbstractC6494o8.l(sb);
        if (strL.length() > 0 && arrayList.size() < 999) {
            arrayList.add(str + strL);
        }
        sb.setLength(0);
    }

    public static String b(String str) {
        return b.f(a.f(c.f(e.f(d.g(str, "[hidden line]"), WR.m0), WR.n0), WR.o0), WR.p0);
    }
}

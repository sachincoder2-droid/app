package defpackage;

import java.util.List;

/* JADX INFO: renamed from: oU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6584oU {
    public static final List a = AbstractC6820pM.i("book", "call", "contact", "enquire", "enquiry", "inquiry", "quote", "whatsapp", "buy", "order", "get started", "start", "appointment", "consultation", "sign up", "register", "demo", "free", "download", "subscribe", "apply", "join", "sampark", "abhi", "message", "chat", "reserve", "schedule");
    public static final List b = AbstractC6820pM.i("review", "reviews", "testimonial", "testimonials", "rating", "rated", "years", "experience", "certified", "certificate", "clients", "customers", "guarantee", "guaranteed", "warranty", "award", "trusted", "iso", "since");
    public static final List c = AbstractC6820pM.i("welcome", "home", "homepage", "about", "about us", "hello", "untitled");

    public static boolean a(String str, String str2) {
        int i = 0;
        while (true) {
            int iL = AbstractC5868ln2.L(str, str2, i, false, 4);
            if (iL < 0) {
                return false;
            }
            boolean z = iL == 0 || !Character.isLetterOrDigit(str.charAt(iL + (-1)));
            int length = str2.length() + iL;
            boolean z2 = length >= str.length() || !Character.isLetterOrDigit(str.charAt(length));
            if (z && z2) {
                return true;
            }
            i = iL + 1;
        }
    }
}

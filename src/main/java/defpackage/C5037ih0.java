package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: ih0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5037ih0 {
    public static final List a;
    public static final List b;
    public static final List c;
    public static final List d;
    public static final List e;
    public static final List f;
    public static final List g;
    public static final List h;
    public static final List i;
    public static final List j;
    public static final List k;
    public static final List l;
    public static final List m;
    public static final Set n;

    static {
        EnumC4770hh0 enumC4770hh0 = EnumC4770hh0.OTP;
        C5911ly1 c5911ly1 = new C5911ly1(enumC4770hh0, AbstractC6820pM.i("otp", "one time password", "one-time password", "verification code", "verify code", "security code sent", "sms code", "ओटीपी", "one time code", "one-time code", "authentication code", "2fa code", "सत्यापन कोड"));
        C5911ly1 c5911ly2 = new C5911ly1(EnumC4770hh0.AADHAAR, AbstractC6820pM.i("aadhaar", "aadhar", "adhaar", "adhar", "uidai", "आधार"));
        C5911ly1 c5911ly3 = new C5911ly1(EnumC4770hh0.PAN, AbstractC6820pM.i("pan card", "pan number", "pan no", "permanent account number", "पैन कार्ड", "पैन नंबर"));
        EnumC4770hh0 enumC4770hh1 = EnumC4770hh0.CARD;
        C5911ly1 c5911ly4 = new C5911ly1(enumC4770hh1, AbstractC6820pM.i("card number", "card no", "credit card", "debit card", "cardnumber", "cc number", "cc-number", "cc-num", "कार्ड नंबर"));
        EnumC4770hh0 enumC4770hh2 = EnumC4770hh0.CVV;
        a = AbstractC6820pM.i(c5911ly1, c5911ly2, c5911ly3, c5911ly4, new C5911ly1(enumC4770hh2, AbstractC6820pM.i("cvv", "cvc", "cvv2", "card security code", "cc-csc")), new C5911ly1(EnumC4770hh0.BANK, AbstractC6820pM.i("bank account", "bank account number", "ifsc", "beneficiary account", "बैंक खाता", "bank khata")), new C5911ly1(EnumC4770hh0.SECRET_PIN, AbstractC6820pM.i("upi pin", "mpin", "m-pin", "atm pin", "card pin", "transaction pin", "upi-pin", "यूपीआई पिन")));
        b = AbstractC6820pM.i("pin code", "pincode", "pin-code", "postal", "zip", "zipcode", "postcode", "पिन कोड", "पिनकोड");
        c = AbstractC6820pM.i("ration", "voter", "membership", "loyalty", "library", "student", "employee", "id card", "health card", "aadhaar card", "aadhar card", "pan card", "holder", "cardholder", "name on card");
        d = AbstractC6820pM.i(new C5911ly1("one-time-code", enumC4770hh0), new C5911ly1("cc-number", enumC4770hh1), new C5911ly1("cc-csc", enumC4770hh2), new C5911ly1("cc-exp", EnumC4770hh0.CARD_EXPIRY));
        e = AbstractC6820pM.i("valid thru", "valid through", "exp month", "exp year", "expiry month", "expiry year", "card expiry", "mm yy", "mmyy", "cc exp");
        f = AbstractC6820pM.i("expiry", "expiration", "exp date", "expiry date");
        g = AbstractC6820pM.i("phone", "mobile", "mob", "contact", "whatsapp", "cell", "telephone", "tel", "मोबाइल", "फ़ोन", "फोन");
        h = AbstractC6820pM.i("email", "e-mail", "mail", "username", "user");
        i = AbstractC6820pM.i("submit", "submit form", "submit application", "pay", "pay now", "make payment", "proceed to pay", "proceed to payment", "place order", "place your order", "buy now", "book now", "confirm order", "confirm booking", "confirm payment", "complete purchase", "complete order", "checkout and pay", "donate", "send money", "transfer", "सबमिट", "भुगतान करें", "ऑर्डर करें");
        j = AbstractC6820pM.i("send", "send message", "post", "publish", "register", "sign up", "signup", "create account", "apply now", "subscribe", "delete", "delete account", "भेजें", "जमा करें", "रजिस्टर करें", "bhejo", "bhej do", "jama karo");
        k = AbstractC6820pM.i("search", "find", "go", "next", "previous", "prev", "back", "continue", "proceed", "login", "log in", "sign in", "signin", "otp", "get otp", "send otp", "resend", "resend otp", "verify", "verify otp", "get code", "send code", "add to cart", "add to bag", "add to basket", "add to wishlist", "wishlist", "apply coupon", "apply promo", "apply code", "check", "filter", "sort", "ok", "okay", "cancel", "close", "show", "view", "more", "load more", "skip", "खोजें", "खोज", "अगला", "आगे", "khojo", "aage", "agla");
        l = AbstractC6820pM.i("place order", "place your order", "buy now", "book now", "confirm order", "confirm booking", "complete order", "ऑर्डर करें");
        m = AbstractC6820pM.i("cash on delivery", "pay on delivery", "cash on delivery cod", "cod");
        n = B52.i("com.android.chrome", "com.chrome.beta", "com.chrome.dev", "com.sec.android.app.sbrowser", "com.microsoft.emmx", "org.mozilla.firefox", "com.opera.browser", "com.opera.mini.native", "com.brave.browser", "com.mi.globalbrowser", "com.heytap.browser", "com.UCMobile.intl", "com.duckduckgo.mobile.android", "com.vivo.browser", "com.android.browser");
    }

    public static boolean a(String str) {
        if (str == null || AbstractC8011tn2.o(str) || AbstractC5868ln2.s0(str).toString().length() > 40) {
            return false;
        }
        return AbstractC6642og3.h(AbstractC6642og3.g(str), i);
    }

    public static EnumC4770hh0 b(C4502gh0 c4502gh0) {
        EnumC4770hh0 enumC4770hh0;
        Object next;
        String str = c4502gh0.e;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Iterator it = d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC5868ln2.x(lowerCase, (CharSequence) ((C5911ly1) next).O, false));
            C5911ly1 c5911ly1 = (C5911ly1) next;
            if (c5911ly1 != null) {
                return (EnumC4770hh0) c5911ly1.P;
            }
        }
        String str2 = c4502gh0.d;
        String str3 = c4502gh0.a;
        String str4 = c4502gh0.b;
        String str5 = c4502gh0.f;
        String str6 = c4502gh0.c;
        List listI = AbstractC6820pM.i(str3, str4, str5, str6, str2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            String str7 = (String) obj;
            if (true ^ (str7 == null || AbstractC8011tn2.o(str7))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AbstractC6642og3.g((String) it2.next()));
        }
        List listI2 = AbstractC6820pM.i(str3, str5, str6);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listI2) {
            String str8 = (String) obj2;
            if (!(str8 == null || AbstractC8011tn2.o(str8))) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(AbstractC6642og3.g((String) it3.next()));
        }
        Iterator it4 = a.iterator();
        while (true) {
            boolean zHasNext = it4.hasNext();
            EnumC4770hh0 enumC4770hh1 = EnumC4770hh0.OTP;
            if (!zHasNext) {
                boolean zD = d(arrayList2, e);
                EnumC4770hh0 enumC4770hh2 = EnumC4770hh0.CARD_EXPIRY;
                if (zD) {
                    return enumC4770hh2;
                }
                if (c4502gh0.i && d(arrayList2, f)) {
                    return enumC4770hh2;
                }
                if (c4502gh0.h) {
                    return enumC4770hh1;
                }
                return null;
            }
            C5911ly1 c5911ly2 = (C5911ly1) it4.next();
            enumC4770hh0 = (EnumC4770hh0) c5911ly2.O;
            List list = (List) c5911ly2.P;
            if (d(arrayList2, list)) {
                if (enumC4770hh0 == enumC4770hh1 && !d(arrayList4, list)) {
                    if (c4502gh0.g) {
                        continue;
                    } else if (d(arrayList4, AbstractC6552oM.c0(h, g))) {
                        continue;
                    }
                }
                if (enumC4770hh0 != EnumC4770hh0.SECRET_PIN || !d(arrayList2, b)) {
                    if (enumC4770hh0 != EnumC4770hh0.CARD || !d(arrayList2, c)) {
                        break;
                    }
                }
            }
        }
        return enumC4770hh0;
    }

    public static EnumC4770hh0 c(String str, String str2, String str3, String str4) {
        return b(new C4502gh0(str, str2, str3, str4, null, null, 480));
    }

    public static final boolean d(ArrayList arrayList, List list) {
        Object next;
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!AbstractC6642og3.e(str, (String) next));
            if (((String) next) != null) {
                return true;
            }
        }
        return false;
    }
}

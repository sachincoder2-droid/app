package defpackage;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: sD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7587sD {
    public static final List a = AbstractC6552oM.q0(new ZB0(1, 8, 1));
    public static final FU0 b;
    public static final FU0 c;

    static {
        FU0 fu0 = new FU0();
        b(fu0, 0, "zero", "shunya", "shoonya", "sunya", "शून्य", "शुन्य", "সূন্য", "শূন্য");
        b(fu0, 1, "one", "won", "ek", "ekk", "एक", "এক");
        b(fu0, 2, "two", "to", "too", "do", "doh", "दो", "दुई", "dui", "দুই", "দু");
        b(fu0, 3, "three", "tree", "teen", "tin", "तीन", "তিন");
        b(fu0, 4, "four", "for", "char", "chaar", "चार", "চার");
        b(fu0, 5, "five", "paanch", "panch", "paach", "पांच", "पाच", "পাঁচ", "পাংচ", "পাচ");
        b(fu0, 6, "six", "chhe", "che", "chhah", "chah", "chhai", "chha", "chhoy", "chhay", "छह", "छः", "छे", "छै", "छ", "छय", "ছয়", "ছয়", "ছয়");
        b(fu0, 7, "seven", "saat", "sat", "सात", "সাত");
        b(fu0, 8, "eight", "aath", "ath", "aat", "आठ", "আট");
        b = fu0.b();
        FU0 fu1 = new FU0();
        a(fu1, EnumC7052qD.RED, "red", "laal", "lal", "लाल", "লাল", "rato", "रातो");
        a(fu1, EnumC7052qD.BLUE, "blue", "neela", "nila", "neeli", "nili", "neela", "नीला", "नीली", "निला", "নীল", "নীলা", "নিল", "निलो");
        a(fu1, EnumC7052qD.GREEN, "green", "hara", "hari", "harra", "हरा", "हरी", "সবুজ", "sobuj", "sabuj", "हरियो");
        a(fu1, EnumC7052qD.YELLOW, "yellow", "peela", "pila", "peeli", "pili", "पीला", "पीली", "पिला", "হলুদ", "holud", "halud", "पहेंलो", "पहेलो");
        a(fu1, EnumC7052qD.WHITE, "white", "safed", "safaid", "sufed", "सफेद", "सफ़ेद", "सफैद", "সাদা", "shada", "sada", "सेतो");
        a(fu1, EnumC7052qD.BLACK, "black", "kaala", "kala", "kaali", "kali", "काला", "काली", "কালো", "kalo", "कालो");
        c = fu1.b();
    }

    public static final void a(FU0 fu0, EnumC7052qD enumC7052qD, String... strArr) {
        for (String str : strArr) {
            fu0.put(c(str), enumC7052qD);
        }
    }

    public static final void b(FU0 fu0, int i, String... strArr) {
        for (String str : strArr) {
            fu0.put(c(str), Integer.valueOf(i));
        }
    }

    public static String c(String str) {
        return AbstractC8011tn2.r(AbstractC8011tn2.r(Normalizer.normalize(str, Normalizer.Form.NFC).toLowerCase(Locale.ROOT), "़", "", false), "়", "", false).replace((char) 2305, (char) 2306).replace((char) 2433, (char) 2434);
    }

    public static C7319rD d(PN1 pn1, C7319rD c7319rD) {
        C7319rD c7319rD2;
        do {
            List listL0 = AbstractC6552oM.l0(AbstractC6820pM.o(a, pn1), 3);
            C5954m70 c5954m70 = EnumC7052qD.W;
            c7319rD2 = new C7319rD(listL0, (EnumC7052qD) c5954m70.get(pn1.f(c5954m70.d())));
        } while (c7319rD2.equals(c7319rD));
        return c7319rD2;
    }
}

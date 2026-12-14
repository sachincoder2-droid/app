package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: g63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4346g63 {
    public static final byte[] a = {48, 49, 53, 0};
    public static final byte[] b = {48, 49, 48, 0};
    public static final byte[] c = {48, 48, 57, 0};
    public static final byte[] d = {48, 48, 53, 0};
    public static final byte[] e = {48, 48, 49, 0};
    public static final byte[] f = {48, 48, 49, 0};
    public static final byte[] g = {48, 48, 50, 0};

    public static final int a(int i, CharSequence charSequence) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int b(int i, CharSequence charSequence) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    public static int c(int i, int i2, int i3, int i4) {
        return i | (i2 << 6) | (i3 << 12) | (i4 << 15);
    }

    public static Q40 d(String str) {
        String string = AbstractC5868ln2.s0(AbstractC5868ln2.h0(str, '@', "").toLowerCase(Locale.ROOT)).toString();
        if (string.length() == 0) {
            return null;
        }
        if (string.equals("gmail.com") || string.equals("googlemail.com")) {
            return new Q40("smtp.gmail.com", 465, "Gmail: 2-Step Verification on karo, phir myaccount.google.com → Security → App passwords se 16-character password banao.");
        }
        if (string.equals("outlook.com") || string.equals("hotmail.com") || string.equals("live.com") || string.equals("msn.com")) {
            return new Q40("smtp-mail.outlook.com", 587, "Outlook: account.live.com → Security → App passwords.");
        }
        if (AbstractC8011tn2.l(string, "yahoo.com", false) || string.equals("ymail.com")) {
            return new Q40("smtp.mail.yahoo.com", 465, "Yahoo: Account Security → Generate app password.");
        }
        if (string.equals("zoho.com") || string.equals("zohomail.com")) {
            return new Q40("smtp.zoho.com", 465, "Zoho: Security → App passwords.");
        }
        if (string.equals("icloud.com") || string.equals("me.com")) {
            return new Q40("smtp.mail.me.com", 587, "iCloud: appleid.apple.com → Sign-In and Security → App-Specific Passwords.");
        }
        return string.equals("rediffmail.com") ? new Q40("smtp.rediffmail.com", 465, "") : new Q40("smtp.".concat(string), 465, "Apne IT/hosting se SMTP host aur port poochh lo.");
    }

    public static String e(int i) {
        int i2 = (i >> 12) & 7;
        StringBuilder sb = new StringBuilder();
        sb.append((char) ((i & 7) + 97));
        sb.append((char) (((i & 63) >> 3) + 49));
        String string = sb.toString();
        int i3 = i >> 6;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) ((i3 & 7) + 97));
        sb2.append((char) (((i3 & 63) >> 3) + 49));
        return NK.g(string, sb2.toString(), i2 != 0 ? String.valueOf(" pnbrqk".charAt(i2)) : "");
    }
}

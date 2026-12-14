package defpackage;

/* JADX INFO: renamed from: ik2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5053ik2 {
    public static final LQ1 a = new LQ1("\\[([^\\]\\[]+)\\]\\([^)\\s]*\\)");
    public static final LQ1 b = new LQ1("(?m)^[ \\t]*(?:[#>]+|[\\-*•][ \\t])[ \\t]*");
    public static final LQ1 c = new LQ1("[ \\t]+");
    public static final LQ1 d = new LQ1("(?:\\.\\s*)+\\.\\s");
    public static final LQ1 e = new LQ1("\\[[^\\]\\[\\n]+\\]:[ \\t]*");

    public static String a(String str) {
        Character chValueOf;
        if (AbstractC8011tn2.o(str)) {
            return "";
        }
        int iCharCount = 0;
        if (AbstractC5868ln2.x(str, "```", false)) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                int iL = AbstractC5868ln2.L(str, "```", i, false, 4);
                if (iL >= 0) {
                    sb.append((CharSequence) str, i, iL);
                    sb.append(' ');
                    int iL2 = AbstractC5868ln2.L(str, "```", iL + 3, false, 4);
                    if (iL2 < 0) {
                        break;
                    }
                    i = iL2 + 3;
                } else {
                    sb.append((CharSequence) str, i, str.length());
                    break;
                }
            }
            str = sb.toString();
        }
        String strG = b.g(a.f(e.g(str, ""), C0653Gg2.e0), "");
        StringBuilder sb2 = new StringBuilder(strG.length());
        while (iCharCount < strG.length()) {
            int iCodePointAt = strG.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if ((127744 <= iCodePointAt && iCodePointAt < 129792) || ((9728 <= iCodePointAt && iCodePointAt < 10176) || ((127462 <= iCodePointAt && iCodePointAt < 127488) || ((8592 <= iCodePointAt && iCodePointAt < 8704) || ((11008 <= iCodePointAt && iCodePointAt < 11264) || ((65024 <= iCodePointAt && iCodePointAt < 65040) || iCodePointAt == 8205 || iCodePointAt == 8419)))))) {
                sb2.append(' ');
            } else if (iCodePointAt != 42 && iCodePointAt != 96) {
                if (iCodePointAt == 10 || iCodePointAt == 13) {
                    int length = sb2.length() - 1;
                    if (length < 0) {
                        chValueOf = null;
                        break;
                    }
                    while (true) {
                        int i2 = length - 1;
                        char cCharAt = sb2.charAt(length);
                        if (!Qg3.j(cCharAt)) {
                            chValueOf = Character.valueOf(cCharAt);
                            break;
                        }
                        if (i2 < 0) {
                            chValueOf = null;
                            break;
                        }
                        length = i2;
                    }
                    if (chValueOf != null && !AbstractC5868ln2.y(".?!।", chValueOf.charValue()) && chValueOf.charValue() != ',' && chValueOf.charValue() != ':') {
                        sb2.append('.');
                    }
                    sb2.append(' ');
                } else {
                    sb2.appendCodePoint(iCodePointAt);
                }
            }
        }
        return AbstractC5868ln2.s0(d.g(c.g(sb2, " "), ". ")).toString();
    }
}

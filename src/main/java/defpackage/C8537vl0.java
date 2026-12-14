package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: vl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8537vl0 {
    public static final C0432Ed1 b;
    public static final C3208br2 c;
    public static final C3208br2 d;
    public final String a;

    static {
        Pattern pattern = C0432Ed1.d;
        b = AbstractC2983b13.b("application/json");
        c = new C3208br2(C2618Ze0.e0);
        d = new C3208br2(C2618Ze0.f0);
    }

    public C8537vl0(String str) {
        this.a = str;
    }

    public static AbstractC4788hl0 a(LT1 lt1) {
        AbstractC4788hl0 c4252fl0;
        try {
            GU1 gu1F = C0675Gm0.i().b(lt1).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                if (gu1F.c()) {
                    String strD = gu1F.T.d("Link");
                    if (strD == null) {
                        strD = null;
                    }
                    c4252fl0 = new C4520gl0(strY, strD);
                } else {
                    c4252fl0 = b(gu1F.R, strY, gu1F);
                }
                AbstractC8254uh3.a(gu1F, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            String message = e.getMessage();
            c4252fl0 = new C4252fl0(message != null ? message : "network");
        } catch (IllegalStateException e2) {
            String message2 = e2.getMessage();
            c4252fl0 = new C4252fl0(message2 != null ? message2 : "network");
        }
        return c4252fl0;
    }

    public static C3984el0 b(int i, String str, GU1 gu1) {
        C2558Yp0 c2558Yp0 = gu1.T;
        String strD = c2558Yp0.d("x-ratelimit-remaining");
        String str2 = strD == null ? null : strD;
        String strD2 = c2558Yp0.d("x-ratelimit-reset");
        if (strD2 == null) {
            strD2 = null;
        }
        Long lK = strD2 != null ? AbstractC7743sn2.k(strD2) : null;
        String strD3 = c2558Yp0.d("retry-after");
        if (strD3 == null) {
            strD3 = null;
        }
        return new C3984el0(i, str, str2, lK, strD3 != null ? AbstractC7743sn2.k(strD3) : null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static C3984el0 e(String str) {
        if (!AbstractC8011tn2.o(str)) {
            if (!AbstractC8011tn2.u(str, "http://", false) && !AbstractC8011tn2.u(str, "https://", false)) {
                if (AbstractC8011tn2.u(str, "/", false)) {
                    int length = str.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = str.charAt(i);
                        if (cCharAt != '#' && cCharAt != '\\' && cCharAt >= ' ' && cCharAt != 127) {
                        }
                    }
                    List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.l0(str, '?', str), new char[]{'/'}, 0, 6);
                    if (!listD0.isEmpty()) {
                        Iterator it = listD0.iterator();
                        while (it.hasNext()) {
                            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case 46:
                                    if (lowerCase.equals(".")) {
                                    }
                                    break;
                                case 1472:
                                    if (lowerCase.equals("..")) {
                                    }
                                    break;
                                case 37208:
                                    if (lowerCase.equals("%2e")) {
                                    }
                                    break;
                                case 1153494:
                                    if (lowerCase.equals("%2e.")) {
                                    }
                                    break;
                                case 1407594:
                                    if (lowerCase.equals(".%2e")) {
                                    }
                                    break;
                                case 1108500736:
                                    if (lowerCase.equals("%2e%2e")) {
                                    }
                                    break;
                            }
                        }
                    }
                }
            }
            return null;
        }
        return new C3984el0(-2, "", null, null, null);
    }

    public final AbstractC4788hl0 c(String str, String str2) {
        C3984el0 c3984el0E = e(str);
        if (c3984el0E != null) {
            return c3984el0E;
        }
        KT1 kt1F = f(str, str2);
        kt1F.b();
        return a(kt1F.a());
    }

    public final C2558Yp0 d(String str) {
        KA ka = new KA(1);
        ka.a("Authorization", "Bearer " + this.a);
        ka.a("Accept", str);
        ka.a("X-GitHub-Api-Version", "2022-11-28");
        ka.a("User-Agent", "Maya-Android");
        return ka.b();
    }

    public final KT1 f(String str, String str2) {
        KT1 kt1 = new KT1();
        if (!AbstractC8011tn2.u(str, "http", false)) {
            str = "https://api.github.com".concat(str);
        }
        kt1.f(str);
        kt1.c = d(str2).f();
        return kt1;
    }

    public final AbstractC4788hl0 g(String str, String str2, String str3) {
        C3984el0 c3984el0E = e(str2);
        if (c3984el0E != null) {
            return c3984el0E;
        }
        if (str3 == null) {
            str3 = "";
        }
        Charset charset = SD.a;
        C0432Ed1 c0432Ed1D = b;
        if (c0432Ed1D != null) {
            Charset charsetA = c0432Ed1D.a(null);
            if (charsetA == null) {
                Pattern pattern = C0432Ed1.d;
                c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = str3.getBytes(charset);
        int length = bytes.length;
        AbstractC5471kJ2.c(bytes.length, 0, length);
        NT1 nt1 = new NT1(c0432Ed1D, length, bytes, 0);
        KT1 kt1F = f(str2, "application/vnd.github+json");
        kt1F.d(str, nt1);
        return a(kt1F.a());
    }
}

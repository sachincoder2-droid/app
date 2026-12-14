package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: l22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5663l22 {
    public static final List a;
    public static final LQ1 b;
    public static final LQ1 c;
    public static final LQ1 d;
    public static final LQ1 e;
    public static final LQ1 f;
    public static final LQ1 g;
    public static final LQ1 h;
    public static final LQ1 i;
    public static final LQ1 j;
    public static final Set k;
    public static final List l;
    public static final LQ1 m;
    public static final LQ1 n;
    public static final ArrayList o;

    static {
        List listI = AbstractC6820pM.i(new C5127j22("AIza", 30), new C5127j22("sk-ant-", 16), new C5127j22("sk-", 20), new C5127j22("sk_live_", 16, "A-Za-z0-9"), new C5127j22("sk_test_", 16, "A-Za-z0-9"), new C5127j22("rk_live_", 16, "A-Za-z0-9"), new C5127j22("ghp_", 20, "A-Za-z0-9"), new C5127j22("gho_", 20, "A-Za-z0-9"), new C5127j22("ghu_", 20, "A-Za-z0-9"), new C5127j22("ghs_", 20, "A-Za-z0-9"), new C5127j22("ghr_", 20, "A-Za-z0-9"), new C5127j22("github_pat_", 20, "A-Za-z0-9_"), new C5127j22("xoxb-", 10), new C5127j22("xoxp-", 10), new C5127j22("xoxa-", 10), new C5127j22("xoxr-", 10), new C5127j22("xoxs-", 10), new C5127j22("xoxo-", 10), new C5127j22("EAA", 20, "A-Za-z0-9"), new C5127j22("AKIA", 16, "0-9A-Z"), new C5127j22("ASIA", 16, "0-9A-Z"), new C5127j22("hf_", 20, "A-Za-z0-9"), new C5127j22("gsk_", 20, "A-Za-z0-9"), new C5127j22("npm_", 30, "A-Za-z0-9"), new C5127j22("glpat-", 16));
        a = listI;
        b = new LQ1(AbstractC6552oM.Q(AbstractC6552oM.k0(listI, new C9086xo1(26)), "|", null, null, C7677sZ1.g0, 30));
        c = new LQ1("eyJ[A-Za-z0-9_\\-]{8,}\\.[A-Za-z0-9_\\-]{8,}\\.[A-Za-z0-9_\\-]{6,}");
        d = new LQ1("(?i)\\bbearer\\s+([A-Za-z0-9._~+/=\\-]{8,})");
        e = new LQ1("(?i)[?&](?:key|api_key|apikey|token|access_token|auth_token|secret|client_secret|password|pass|sig|signature)=([^&\\s#'\"]+)");
        f = new LQ1("[A-Za-z][A-Za-z0-9+.\\-]*://[^/\\s:@]+:([^@\\s/]+)@");
        g = new LQ1("(?i)(?<![A-Za-z0-9_\\-])--(?:token|password|passwd|pass|api-key|apikey|api_key|secret|auth-token|access-token|key)(?:=|\\s+)(\"[^\"]*\"|'[^']*'|[^\\s\"']+)");
        h = new LQ1("(?<![A-Za-z0-9_])([A-Za-z_][A-Za-z0-9_.\\-]*)\\s*=\\s*(\"[^\"]*\"|'[^']*'|[^\\s;&|]+)");
        i = new LQ1("\"([A-Za-z_][A-Za-z0-9_.\\-]*)\"\\s*:\\s*\"([^\"]*)\"");
        j = new LQ1("^\\s*(?:-\\s+)?([A-Za-z_][A-Za-z0-9_.\\-]*)\\s*:\\s+(\\S.*?)\\s*$");
        k = B52.i("KEY", "APIKEY", "TOKEN", "SECRET", "PASS", "PASSWD", "PASSWORD", "PASSPHRASE", "PRIVATEKEY", "CREDENTIALS_JSON");
        l = AbstractC6820pM.i(C7677sZ1.i0, C7677sZ1.k0, C7677sZ1.l0, C7677sZ1.m0, C7677sZ1.n0, C7677sZ1.p0, C7677sZ1.q0, C7677sZ1.r0, C7677sZ1.s0);
        m = new LQ1("-----BEGIN [A-Z0-9 ]*PRIVATE KEY-----");
        n = new LQ1("-----END [A-Z0-9 ]*PRIVATE KEY-----");
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(((C5127j22) it.next()).a);
        }
        o = AbstractC6552oM.d0("eyJ", arrayList);
    }

    public static final List a(LQ1 lq1, String str) {
        return Z42.n(Z42.k(LQ1.c(lq1, str), C5395k22.Q));
    }

    public static final boolean b(String str) {
        String strT0 = AbstractC5868ln2.t0(str, '\"', '\'');
        return strT0.length() == 0 || AbstractC8011tn2.u(strT0, "$", false) || AbstractC8011tn2.u(strT0, "/", false) || AbstractC8011tn2.u(strT0, "~/", false) || AbstractC8011tn2.u(strT0, "./", false) || AbstractC8011tn2.u(strT0, "<", false) || B52.i("true", "false", "yes", "no", "null", "none", "on", "off").contains(strT0.toLowerCase(Locale.ROOT));
    }

    public static boolean c(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 4);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (i2 > 0 && Character.isUpperCase(cCharAt) && Character.isLowerCase(str.charAt(i2 - 1))) {
                sb.append('_');
            }
            sb.append(cCharAt);
        }
        List listD0 = AbstractC5868ln2.d0(sb.toString().toUpperCase(Locale.ROOT), new char[]{'_', '-', '.'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (k.contains((String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}

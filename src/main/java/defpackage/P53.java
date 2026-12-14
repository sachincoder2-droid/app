package defpackage;

import java.net.ProtocolException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class P53 {
    public static final C3773dz1 a = new C3773dz1(0.13f, 0.44f, 0.87f, 0.8f);
    public static C6986pz0 b;

    public static final C6986pz0 a() {
        C6986pz0 c6986pz0 = b;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(3.0f, 17.46f);
        c0724Gy1.m(3.04f);
        c0724Gy1.d(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        c0724Gy1.f(3.04f);
        c0724Gy1.d(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
        c0724Gy1.g(17.81f, 9.94f);
        c0724Gy1.h(-3.75f, -3.75f);
        c0724Gy1.g(3.15f, 17.1f);
        c0724Gy1.d(-0.1f, 0.1f, -0.15f, 0.22f, -0.15f, 0.36f);
        c0724Gy1.b();
        c0724Gy1.i(20.71f, 7.04f);
        c0724Gy1.d(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        c0724Gy1.h(-2.34f, -2.34f);
        c0724Gy1.d(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        c0724Gy1.h(-1.83f, 1.83f);
        c0724Gy1.h(3.75f, 3.75f);
        c0724Gy1.h(1.83f, -1.83f);
        c0724Gy1.b();
        C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        b = c6986pz0B;
        return c6986pz0B;
    }

    public static C0991Jn0 b(String str) throws ProtocolException {
        int i;
        String strSubstring;
        boolean zU = AbstractC8011tn2.u(str, "HTTP/1.", false);
        FM1 fm1 = FM1.HTTP_1_0;
        if (zU) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                fm1 = FM1.HTTP_1_1;
            }
        } else {
            if (!AbstractC8011tn2.u(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
            }
            return new C0991Jn0(fm1, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static String c(List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                boolean z = false;
                if (iIntValue >= 0 && iIntValue < 9) {
                    z = true;
                }
                if (!z) {
                    return "That pattern has a point outside the grid.";
                }
            }
        }
        if (list.size() != AbstractC6552oM.t0(list).size()) {
            return "A dot can only be used once.";
        }
        if (list.size() < 4) {
            return "Use at least 4 dots — Android requires that too.";
        }
        if (list.size() > 9) {
            return "A pattern has at most 9 dots.";
        }
        return null;
    }
}

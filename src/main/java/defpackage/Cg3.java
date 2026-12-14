package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class Cg3 {
    public static AbstractC9204yF0 b(boolean z, boolean z2, int i, boolean z3, boolean z4, C8400vF0 c8400vF0, String str, long j) {
        if (c8400vF0 != null && AbstractC2894ag3.b(c8400vF0.b, str)) {
            long j2 = j - c8400vF0.c;
            if (0 <= j2 && j2 < 86400000) {
                return new C8668wF0(c8400vF0.a);
            }
        }
        C8936xF0 c8936xF0 = C8936xF0.a;
        if (z) {
            return c8936xF0;
        }
        EnumC8132uF0 enumC8132uF0 = EnumC8132uF0.MISSING;
        if (!z3) {
            return z4 ? c8936xF0 : new C8668wF0(enumC8132uF0);
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return z2 ? c8936xF0 : new C8668wF0(enumC8132uF0);
        }
        if (iC == 1 || iC == 2) {
            return c8936xF0;
        }
        if (iC == 3) {
            return new C8668wF0(EnumC8132uF0.SERVER_HAS_NONE);
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0150  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    public static C3834eC d(FW1 fw1, String str) {
        boolean z;
        C3567dC c3567dC;
        C3567dC c3567dC2;
        Object obj;
        boolean z2;
        Long l;
        String str2;
        String str3;
        Integer numE = Fg3.e(fw1.j(str));
        C8201uW1 c8201uW1G = fw1.g(str);
        C3032bC c3032bCF = Bg3.f(fw1.a, fw1.g);
        int iE = Bg3.e(fw1);
        GW1 gw1 = GW1.PLAYING;
        GW1 gw2 = fw1.h;
        boolean z3 = c3032bCF.b;
        C8387vC c8387vC = c3032bCF.a;
        if (gw2 != gw1 || numE == null || !z3 || c8387vC.b() || iE != 0) {
            z = false;
        } else if (c8387vC.f == numE.intValue()) {
            String str4 = fw1.e;
            if (str4.length() != 0) {
                if (!str4.equals(numE.intValue() == 1 ? "1" : "0")) {
                    z = false;
                }
            }
            z = true;
        } else {
            z = false;
        }
        int iOrdinal = gw2.ordinal();
        int i = 2;
        if (iOrdinal != 0) {
            String str5 = "";
            String str6 = fw1.j;
            CW1 cw1 = fw1.o;
            if (iOrdinal == 1) {
                if ((cw1 != null ? cw1.a : null) != null) {
                    c3567dC = new C3567dC(cw1.b, AbstractC2894ag3.b(Fg3.e(cw1.a), numE) ? 1 : 2, false);
                } else if (c8387vC.b()) {
                    if (numE != null) {
                        if (c8387vC.g == numE.intValue()) {
                            i = 1;
                        }
                    }
                    c3567dC = new C3567dC("pocketed", i, false);
                } else {
                    if (cw1 != null && (str2 = cw1.b) != null) {
                        str5 = str2;
                    } else if (str6 != null) {
                        str5 = str6;
                    }
                    c3567dC = new C3567dC(str5, 4, false);
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                c3567dC2 = null;
            } else {
                if (cw1 != null && (str3 = cw1.b) != null) {
                    str5 = str3;
                } else if (str6 != null) {
                    str5 = str6;
                }
                c3567dC = new C3567dC(str5, 3, false);
            }
            c3567dC2 = c3567dC;
        } else if (c8387vC.b() && z3) {
            if (numE != null) {
                if (c8387vC.g == numE.intValue()) {
                    i = 1;
                }
            }
            c3567dC = new C3567dC("pocketed", i, true);
            c3567dC2 = c3567dC;
        } else {
            c3567dC2 = null;
        }
        String str7 = c8201uW1G != null ? c8201uW1G.c : null;
        Iterator it = fw1.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object next = it.next();
            if (AbstractC2894ag3.b(((C8201uW1) next).a, str)) {
                obj = next;
                break;
            }
        }
        C8201uW1 c8201uW1 = (C8201uW1) obj;
        boolean z4 = str7 != null && fw1.l.contains(str7);
        long jLongValue = (str7 == null || (l = (Long) fw1.u.get(str7)) == null) ? 0L : l.longValue();
        Set set = fw1.q;
        if (numE == null) {
            z2 = false;
        } else {
            if (set.contains(numE.intValue() == 1 ? "1" : "0")) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return new C3834eC(fw1.a, fw1.h, numE, c8201uW1, c8201uW1G, c8387vC, (ArrayList) c3032bCF.c, z, c3032bCF.b, c3567dC2, z4, jLongValue, z2, str7 != null && set.contains(str7), fw1.r, fw1.d(), iE);
    }

    public static String j(String str) {
        if (str.length() == 0) {
            return "";
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(SD.a));
        StringBuilder sb = new StringBuilder(16);
        int iE = 0;
        while (iE < 8) {
            byte b = bArrDigest[iE];
            sb.append("0123456789abcdef".charAt((b & 255) >>> 4));
            iE = AbstractC3708dj.e("0123456789abcdef", b & 15, sb, iE, 1);
        }
        return sb.toString();
    }

    public void a(int i) {
        new Handler(Looper.getMainLooper()).post(new RunnableC6092me(this, i, 4));
    }

    public abstract void c();

    public abstract void e(int i);

    public abstract void f(Typeface typeface);

    public abstract void g(boolean z);

    public abstract void h(boolean z);

    public abstract void i();
}

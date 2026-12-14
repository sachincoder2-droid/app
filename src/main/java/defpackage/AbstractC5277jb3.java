package defpackage;

import android.content.Context;
import java.util.ConcurrentModificationException;

/* JADX INFO: renamed from: jb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5277jb3 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    public static String a(Context context) {
        String strP;
        String str = null;
        String strF = AbstractC0094Ax.f(context, "maya_guardian_models", 0, "chosen_model", null);
        if (strF == null) {
            C9238yN2 c9238yN2 = C9238yN2.a;
            strP = C9238yN2.p();
            if (strP != null && (strP.equals("rdn2b6s") || strP.equals("ecapa6s") || strP.equals("mvid1"))) {
                str = strP;
            }
            if (str == null) {
                strF = "rdn2b6s";
            } else {
                strF = str;
            }
        } else {
            if (!(!AbstractC8011tn2.o(strF))) {
                strF = null;
            }
            if (strF == null) {
                C9238yN2 c9238yN3 = C9238yN2.a;
                strP = C9238yN2.p();
                if (strP != null) {
                    str = strP;
                }
                if (str == null) {
                    strF = "rdn2b6s";
                } else {
                    strF = str;
                }
            }
        }
        return (strF.equals("ecapa6s") || strF.equals("mvid1")) ? "rdn2b6s" : strF;
    }

    public static final int b(C0346Di c0346Di, Object obj, int i) {
        int i2 = c0346Di.Q;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iO = AbstractC6190n03.o(i2, i, c0346Di.O);
            if (iO < 0 || AbstractC2894ag3.b(obj, c0346Di.P[iO])) {
                return iO;
            }
            int i3 = iO + 1;
            while (i3 < i2 && c0346Di.O[i3] == i) {
                if (AbstractC2894ag3.b(obj, c0346Di.P[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iO - 1; i4 >= 0 && c0346Di.O[i4] == i; i4--) {
                if (AbstractC2894ag3.b(obj, c0346Di.P[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        if (r2.equals("pro_max") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r2.equals("promax") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return defpackage.GB2.Q;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.GB2 c(java.lang.String r2) {
        /*
            if (r2 == 0) goto L13
            java.lang.CharSequence r2 = defpackage.AbstractC5868ln2.s0(r2)
            java.lang.String r2 = r2.toString()
            if (r2 == 0) goto L13
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r0)
            goto L14
        L13:
            r2 = 0
        L14:
            if (r2 == 0) goto L4a
            int r0 = r2.hashCode()
            r1 = -979806313(0xffffffffc5995797, float:-4906.9487)
            if (r0 == r1) goto L3f
            r1 = -309630766(0xffffffffed8b68d2, float:-5.393142E27)
            if (r0 == r1) goto L36
            r1 = 874513475(0x34200443, float:1.4902712E-7)
            if (r0 == r1) goto L2a
            goto L4a
        L2a:
            java.lang.String r0 = "licensed"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L33
            goto L4a
        L33:
            GB2 r2 = defpackage.GB2.P
            goto L4c
        L36:
            java.lang.String r0 = "pro_max"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L47
            goto L4a
        L3f:
            java.lang.String r0 = "promax"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L4a
        L47:
            GB2 r2 = defpackage.GB2.Q
            goto L4c
        L4a:
            GB2 r2 = defpackage.GB2.O
        L4c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC5277jb3.c(java.lang.String):GB2");
    }
}

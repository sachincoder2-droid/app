package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class Eh3 {
    public static C6986pz0 a;

    public static List a(String str, C5597kn c5597kn) {
        if (str.length() == 0) {
            return Q50.O;
        }
        if (c5597kn.a) {
            if (C5663l22.n.a(str)) {
                c5597kn.a = false;
            }
            return Collections.singletonList(new C4593h22(0, "[private key hidden]", str.length()));
        }
        if (C5663l22.m.a(str)) {
            c5597kn.a = !C5663l22.n.a(str);
            return Collections.singletonList(new C4593h22(0, "[private key hidden]", str.length()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = C5663l22.l.iterator();
        while (it.hasNext()) {
            AbstractC8159uM.u((Iterable) ((InterfaceC0139Bi0) it.next()).k(str), arrayList);
        }
        if (arrayList.size() > 1) {
            List<C4593h22> listK0 = AbstractC6552oM.k0(arrayList, new C4861i22(new C9086xo1(25), 0));
            arrayList = new ArrayList(listK0.size());
            for (C4593h22 c4593h22 : listK0) {
                C4593h22 c4593h23 = (C4593h22) AbstractC6552oM.S(arrayList);
                if (c4593h23 != null) {
                    int i = c4593h22.a;
                    int i2 = c4593h23.b;
                    if (i < i2) {
                        int i3 = c4593h22.b;
                        if (i3 > i2) {
                            arrayList.set(arrayList.size() - 1, new C4593h22(c4593h23.a, c4593h23.c, i3));
                        }
                    }
                }
                arrayList.add(c4593h22);
            }
        }
        return arrayList;
    }

    public static String b(String str) {
        String strI0 = AbstractC5868ln2.i0(str, "://", str);
        String strL0 = AbstractC5868ln2.l0(strI0, '/', strI0);
        String strL1 = AbstractC5868ln2.l0(strL0, '?', strL0);
        String strL2 = AbstractC5868ln2.l0(strL1, '#', strL1);
        String strJ0 = AbstractC5868ln2.j0(strL2, '@', strL2);
        return AbstractC5868ln2.s0(AbstractC5868ln2.l0(strJ0, ':', strJ0)).toString().toLowerCase(Locale.ROOT);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    public static String c(String str) {
        String strI0 = AbstractC5868ln2.i0(str, "://", str);
        int length = strI0.length();
        int i = 0;
        while (i < length) {
            char cCharAt = strI0.charAt(i);
            if (cCharAt == '/' || cCharAt == '?' || cCharAt == '#') {
                if (i < 0) {
                    return "";
                }
                return AbstractC5868ln2.v0(strI0.substring(i), '/');
            }
            i++;
        }
        i = -1;
        if (i < 0) {
            return "";
        }
        return AbstractC5868ln2.v0(strI0.substring(i), '/');
    }

    public static String d(String str) {
        String strF = f(str);
        String strI0 = AbstractC5868ln2.i0(str, "://", str);
        String strL0 = AbstractC5868ln2.l0(strI0, '/', strI0);
        String strL1 = AbstractC5868ln2.l0(strL0, '?', strL0);
        String strL2 = AbstractC5868ln2.l0(strL1, '#', strL1);
        String strJ0 = AbstractC5868ln2.j0(strL2, '@', strL2);
        String strJ1 = AbstractC5868ln2.y(strJ0, ':') ? AbstractC5868ln2.j0(strJ0, ':', strJ0) : "";
        if (strJ1.length() == 0) {
            return "";
        }
        if (strF.equals("https") && strJ1.equals("443")) {
            return "";
        }
        return (strF.equals("http") && strJ1.equals("80")) ? "" : strJ1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x003f, code lost:
    
        if (r4 != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0044, code lost:
    
        if (r4 != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return 4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int e(int r3, boolean r4) {
        /*
            if (r3 != 0) goto L4
            r3 = 1
            goto L47
        L4:
            int r0 = r3 / 100
            r1 = 2
            if (r0 != r1) goto Lb
            r3 = 7
            goto L47
        Lb:
            r0 = 429(0x1ad, float:6.01E-43)
            if (r3 != r0) goto L11
            r3 = 3
            goto L47
        L11:
            r0 = 500(0x1f4, float:7.0E-43)
            if (r3 < r0) goto L17
        L15:
            r3 = r1
            goto L47
        L17:
            r0 = 409(0x199, float:5.73E-43)
            r1 = 6
            if (r3 != r0) goto L21
            if (r4 == 0) goto L1f
            goto L15
        L1f:
            r3 = 5
            goto L47
        L21:
            r0 = 401(0x191, float:5.62E-43)
            r2 = 4
            if (r3 == r0) goto L44
            r0 = 403(0x193, float:5.65E-43)
            if (r3 != r0) goto L2b
            goto L44
        L2b:
            r0 = 400(0x190, float:5.6E-43)
            if (r3 == r0) goto L3f
            r0 = 404(0x194, float:5.66E-43)
            if (r3 == r0) goto L3f
            r0 = 410(0x19a, float:5.75E-43)
            if (r3 == r0) goto L3f
            r0 = 422(0x1a6, float:5.91E-43)
            if (r3 != r0) goto L3c
            goto L3f
        L3c:
            r3 = 8
            goto L47
        L3f:
            if (r4 == 0) goto L42
            goto L15
        L42:
            r3 = r2
            goto L47
        L44:
            if (r4 == 0) goto L42
            goto L15
        L47:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Eh3.e(int, boolean):int");
    }

    public static String f(String str) {
        int iL = AbstractC5868ln2.L(str, "://", 0, false, 6);
        return iL <= 0 ? "" : str.substring(0, iL).toLowerCase(Locale.ROOT);
    }
}

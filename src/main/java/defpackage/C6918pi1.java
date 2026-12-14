package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: pi1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6918pi1 {
    public int a;
    public int b;
    public volatile int c;

    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    public final String a(String str, String str2, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C3736dq0 c3736dq0A;
        String strC;
        String str3;
        String str4;
        String str5;
        synchronized (this) {
            int i = this.a + 1;
            C6918pi1 c6918pi1 = AbstractC7186qi1.a;
            c3736dq0A = AbstractC7186qi1.a(str, i - this.b, str2);
            if (z) {
                this.a = i;
                if (c3736dq0A.a == 2) {
                    this.b = i;
                }
            }
        }
        if (c3736dq0A.a == 1) {
            return null;
        }
        int i2 = this.c;
        int iC = AbstractC0094Ax.C(c3736dq0A.a);
        if (iC == 0) {
            strC = null;
        } else if (iC == 1) {
            C3302cC2 c3302cC2 = C3302cC2.a;
            if (i2 == 1) {
                str4 = "haha";
            } else if (i2 == 2) {
                str4 = "हाहा";
            } else if (i2 == 3) {
                str4 = "[laugh]";
            } else {
                if (i2 != 4) {
                    throw null;
                }
                str4 = "[laughs softly]";
            }
            strC = C3302cC2.c("moodLaughBack", new C5911ly1("laugh", str4));
        } else if (iC == 2) {
            C3302cC2 c3302cC3 = C3302cC2.a;
            strC = C3302cC2.c("moodLaughHold", new C5911ly1[0]);
        } else {
            if (iC != 3) {
                throw new C6288nN();
            }
            C3302cC2 c3302cC4 = C3302cC2.a;
            strC = C3302cC2.c("moodGentle", new C5911ly1[0]);
            if (strC != null) {
                if (i2 == 1 || i2 == 2) {
                    str5 = null;
                } else if (i2 == 3) {
                    str5 = "[calm]";
                } else {
                    if (i2 != 4) {
                        throw null;
                    }
                    str5 = "[softly]";
                }
                String strC2 = str5 != null ? C3302cC2.c("moodGentleTag", new C5911ly1("tag", str5)) : null;
                if (strC2 != null) {
                    strC = NK.g(strC, "\n", strC2);
                }
            } else {
                strC = null;
            }
        }
        if (z && interfaceC0139Bi0 != null) {
            int i3 = c3736dq0A.a;
            if (i3 == 1) {
                str3 = "NONE";
            } else if (i3 == 2) {
                str3 = "LAUGH";
            } else if (i3 == 3) {
                str3 = "HOLD";
            } else {
                if (i3 != 4) {
                    throw null;
                }
                str3 = "GENTLE";
            }
            Locale locale = Locale.ROOT;
            String lowerCase = str3.toLowerCase(locale);
            String str6 = c3736dq0A.b;
            String lowerCase2 = AbstractC6079mb1.l(this.c).toLowerCase(locale);
            boolean z2 = strC != null;
            StringBuilder sbN = AbstractC0094Ax.n("MOOD tone=", lowerCase, " why=", str6, " voice=");
            sbN.append(lowerCase2);
            sbN.append(" bundle=");
            sbN.append(z2);
            interfaceC0139Bi0.k(sbN.toString());
        }
        return strC;
    }
}

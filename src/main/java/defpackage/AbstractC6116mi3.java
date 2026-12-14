package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: mi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6116mi3 {
    public static C6986pz0 a;

    public static final HR0 a(HR0 hr0) {
        HI0 hi0 = hr0.Z.Z;
        while (true) {
            HI0 hi0S = hi0.s();
            if ((hi0S != null ? hi0S.Q : null) == null) {
                return ((AbstractC0472En1) hi0.k0.d).X0();
            }
            hi0.s();
            hi0 = hi0.s().Q;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x0093  */
    public static final ArrayList b(String str, ArrayList arrayList) {
        float fK;
        Locale locale;
        String lowerCase;
        C5911ly1 c5911ly1;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C7915tS c7915tS = (C7915tS) it.next();
            String str2 = c7915tS.a;
            Locale locale2 = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale2);
            String lowerCase3 = str2.toLowerCase(locale2);
            boolean zEquals = lowerCase3.equals(lowerCase2);
            String str3 = c7915tS.b;
            if (zEquals) {
                fK = 1.0f;
            } else {
                List listD0 = AbstractC5868ln2.d0(lowerCase3, new char[]{' '}, 0, 6);
                if (!listD0.isEmpty()) {
                    Iterator it2 = listD0.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (AbstractC2894ag3.b((String) it2.next(), lowerCase2)) {
                                fK = 0.95f;
                            }
                        } else if (AbstractC8011tn2.u(lowerCase3, lowerCase2, false)) {
                            fK = 0.9f;
                        } else {
                            locale = Locale.ROOT;
                            if (AbstractC8011tn2.u(str3.toLowerCase(locale), lowerCase2, false)) {
                                fK = 0.9f;
                            } else {
                                lowerCase = str3.toLowerCase(locale);
                                if (AbstractC5868ln2.x(AbstractC5868ln2.l0(lowerCase, '@', lowerCase), lowerCase2, false)) {
                                    fK = Z93.k(new C7131qW2(str, 7), str2);
                                } else {
                                    fK = Z93.k(new C7131qW2(str, 7), str2);
                                }
                            }
                        }
                    }
                } else if (AbstractC8011tn2.u(lowerCase3, lowerCase2, false)) {
                    locale = Locale.ROOT;
                    if (AbstractC8011tn2.u(str3.toLowerCase(locale), lowerCase2, false)) {
                        fK = 0.9f;
                    } else {
                        lowerCase = str3.toLowerCase(locale);
                        if (AbstractC5868ln2.x(AbstractC5868ln2.l0(lowerCase, '@', lowerCase), lowerCase2, false) || lowerCase2.length() < 3) {
                            fK = Z93.k(new C7131qW2(str, 7), str2);
                        } else {
                            fK = 0.8f;
                        }
                    }
                } else {
                    fK = 0.9f;
                }
            }
            if (fK >= 0.72f) {
                String str4 = c7915tS.a;
                if (str4.length() == 0) {
                    str4 = str3;
                }
                c5911ly1 = new C5911ly1(new C7647sS(str4, str3, c7915tS.c), Float.valueOf(fK));
            } else {
                c5911ly1 = null;
            }
            if (c5911ly1 != null) {
                arrayList2.add(c5911ly1);
            }
        }
        return arrayList2;
    }
}

package defpackage;

import java.text.Normalizer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes.dex */
public final class K42 {
    public static final K42 a = new K42();
    public static final LinkedHashMap b = new LinkedHashMap();
    public static final LinkedHashMap c = new LinkedHashMap();
    public static final String d = "@.:_+-#/|";

    public static boolean a() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            try {
                m(jCurrentTimeMillis);
                Collection<G42> collectionValues = linkedHashMap.values();
                z = false;
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    for (G42 g42 : collectionValues) {
                        C4133fJ2 c4133fJ2 = C4133fJ2.a;
                        if (!C4133fJ2.b(g42.b)) {
                            z = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static F42 b(K42 k42, String str, String str2) {
        F42 f42;
        long jCurrentTimeMillis = System.currentTimeMillis();
        k42.getClass();
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            try {
                m(jCurrentTimeMillis);
                String strE = e(str, str2);
                if (strE == null) {
                    String strP = p(str, str2);
                    f42 = (strP != null ? (H42) c.get(strP) : null) != null ? F42.P : F42.R;
                } else {
                    G42 g42 = (G42) PU0.d(strE, linkedHashMap);
                    C4133fJ2 c4133fJ2 = C4133fJ2.a;
                    if (C4133fJ2.b(g42.b)) {
                        linkedHashMap.remove(strE);
                        LinkedHashMap linkedHashMap2 = c;
                        linkedHashMap2.remove(strE);
                        linkedHashMap2.put(strE, new H42(jCurrentTimeMillis, g42.c, g42.d));
                        while (true) {
                            LinkedHashMap linkedHashMap3 = c;
                            if (linkedHashMap3.size() <= 16) {
                                break;
                            }
                            linkedHashMap3.remove(AbstractC6552oM.H(linkedHashMap3.keySet()));
                        }
                        f42 = F42.O;
                    } else {
                        f42 = F42.Q;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f42;
    }

    public static String e(String str, String str2) {
        String strH = h(str, str2);
        LinkedHashMap linkedHashMap = b;
        if (linkedHashMap.containsKey(strH)) {
            return strH;
        }
        String strI = i(str, str2);
        Object obj = null;
        for (Object obj2 : linkedHashMap.entrySet()) {
            if (AbstractC2894ag3.b(((G42) ((Map.Entry) obj2).getValue()).d, strI)) {
                obj = obj2;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return (String) entry.getKey();
        }
        return null;
    }

    public static boolean f(String str, String str2) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (b) {
            m(jCurrentTimeMillis);
            z = e(str, str2) != null;
        }
        return z;
    }

    public static boolean g(int i) {
        if ((65024 <= i && i < 65040) || (917760 <= i && i < 918000)) {
            return false;
        }
        if (Character.isLetterOrDigit(i)) {
            return true;
        }
        byte type = (byte) Character.getType(i);
        return type == 6 || type == 8 || type == 7;
    }

    public static String h(String str, String str2) {
        return NK.g(k(str), " ", k(str2));
    }

    public static String i(String str, String str2) {
        final StringBuilder sb = new StringBuilder(str.length());
        Normalizer.normalize(str, Normalizer.Form.NFC).toLowerCase(Locale.ROOT).codePoints().forEach(new IntConsumer() { // from class: E42
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                K42 k42 = K42.a;
                if (!K42.g(i)) {
                    if (i >= 128) {
                        return;
                    }
                    if (!AbstractC5868ln2.y(K42.d, (char) i)) {
                        return;
                    }
                }
                sb.appendCodePoint(i);
            }
        });
        return NK.g(sb.toString(), "\u0001", j(str2));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    public static String j(String str) {
        Character chValueOf;
        int[] array = Normalizer.normalize(str, Normalizer.Form.NFC).toLowerCase(Locale.ROOT).codePoints().toArray();
        StringBuilder sb = new StringBuilder(array.length);
        int length = array.length;
        for (int i = 0; i < length; i++) {
            int i2 = array[i];
            if (g(i2)) {
                sb.appendCodePoint(i2);
            } else {
                if (i2 == 58) {
                    chValueOf = Character.valueOf((char) i2);
                } else if (i2 != 8722 && i2 != 65123 && i2 != 65293) {
                    switch (i2) {
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                            chValueOf = Character.valueOf((char) i2);
                            break;
                        default:
                            switch (i2) {
                                case 8208:
                                case 8209:
                                case 8210:
                                case 8211:
                                case 8212:
                                    chValueOf = '-';
                                    break;
                                default:
                                    chValueOf = null;
                                    break;
                            }
                            break;
                    }
                } else {
                    chValueOf = '-';
                }
                if (chValueOf != null) {
                    char cCharValue = chValueOf.charValue();
                    if (i > 0 && i < array.length - 1 && Character.isDigit(array[i - 1]) && Character.isDigit(array[i + 1])) {
                        sb.append(cCharValue);
                    }
                }
            }
        }
        return sb.toString();
    }

    public static String k(String str) {
        return AbstractC2951au1.g("\\s+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), " ");
    }

    public static String l(F42 f42) {
        int i = f42 == null ? -1 : I42.a[f42.ordinal()];
        if (i != 1) {
            return i != 2 ? "" : " (confirmed=true aaya, par user ne ye exact cheez pehle suni hi nahi - ya to pehli call thi, ya text badal gaya, ya preview purana ho gaya - isliye rok diya.)";
        }
        return " (confirmed=true aaya, par preview ke baad user ki koi nayi baat mere paas abhi tak nahi pahunchi. Preview suna chuki ho to dobara mat padho: unke jawab ka intezaar karo, unke saaf 'haan' ke baad hi confirmed=true.)";
    }

    public static void m(long j) {
        Iterator it = b.entrySet().iterator();
        while (it.hasNext()) {
            if (Boolean.valueOf(j - ((G42) ((Map.Entry) it.next()).getValue()).a > 600000).booleanValue()) {
                it.remove();
            }
        }
        AbstractC8159uM.v(c.entrySet(), new C1873Sa(18, j), true);
    }

    public static void n(String str, String str2, boolean z) {
        synchronized (b) {
            try {
                String strP = p(str, str2);
                if (strP == null) {
                    return;
                }
                if (z) {
                    ((H42) PU0.d(strP, c)).d = Boolean.TRUE;
                } else {
                    c.remove(strP);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void o(K42 k42, String str, String str2, boolean z, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((i & 8) != 0) {
            z = false;
        }
        k42.getClass();
        String strH = h(str, str2);
        String strI = z ? i(str, str2) : null;
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            try {
                m(jCurrentTimeMillis);
                LinkedHashMap linkedHashMap2 = c;
                linkedHashMap2.remove(strH);
                if (strI != null) {
                    Iterator it = linkedHashMap2.entrySet().iterator();
                    while (it.hasNext()) {
                        if (AbstractC2894ag3.b(((H42) ((Map.Entry) it.next()).getValue()).c, strI)) {
                            it.remove();
                        }
                    }
                }
                linkedHashMap.remove(strH);
                linkedHashMap.put(strH, new G42(jCurrentTimeMillis, C4133fJ2.b.get(), k(str), strI));
                while (true) {
                    LinkedHashMap linkedHashMap3 = b;
                    if (linkedHashMap3.size() > 16) {
                        linkedHashMap3.remove(AbstractC6552oM.H(linkedHashMap3.keySet()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String p(String str, String str2) {
        String strH = h(str, str2);
        LinkedHashMap linkedHashMap = c;
        if (linkedHashMap.containsKey(strH)) {
            return strH;
        }
        String strI = i(str, str2);
        Object obj = null;
        for (Object obj2 : linkedHashMap.entrySet()) {
            if (AbstractC2894ag3.b(((H42) ((Map.Entry) obj2).getValue()).c, strI)) {
                obj = obj2;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return (String) entry.getKey();
        }
        return null;
    }

    public static String q(K42 k42, String str, String str2) {
        long jC;
        boolean zB;
        String str3;
        String str4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        k42.getClass();
        synchronized (b) {
            try {
                m(jCurrentTimeMillis);
                String strP = p(str, str2);
                H42 h42 = strP != null ? (H42) c.get(strP) : null;
                jC = h42 != null ? AbstractC9316yf3.c(jCurrentTimeMillis - h42.a, 0L) / ((long) 1000) : 0L;
                zB = h42 != null ? AbstractC2894ag3.b(h42.d, Boolean.TRUE) : false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zB) {
            str3 = "Ye abhi ";
            str4 = " second pehle ho chuka hai (user ki 'haan' pe) - dobara NAHI kiya, aur dobara mat poochho. User ko bas itna batao ki ho gaya.";
        } else {
            str3 = "Is par user ki 'haan' ";
            str4 = " second pehle wali call me lag chuki hai - wo call ho chuki ya abhi chal rahi hai, isliye ye dobara NAHI kiya. Dobara mat poochho: us call ka jo nateeja aaya (ya aayega) wahi user ko batao.";
        }
        return AbstractC2951au1.f(jC, str3, str4);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Enum c(String str, String str2, String str3, long j, boolean z, InterfaceC4174fU interfaceC4174fU) {
        J42 j42;
        Long l;
        K42 k42;
        int i;
        if (interfaceC4174fU instanceof J42) {
            j42 = (J42) interfaceC4174fU;
            int i2 = j42.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j42.W = i2 - Integer.MIN_VALUE;
            } else {
                j42 = new J42(this, interfaceC4174fU);
            }
        } else {
            j42 = new J42(this, interfaceC4174fU);
        }
        J42 j43 = j42;
        Object obj = j43.U;
        XU xu = XU.O;
        int i3 = j43.W;
        if (i3 == 0) {
            Gg3.i(obj);
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                m(System.currentTimeMillis());
                String strE = e(str, str2);
                l = strE != null ? new Long(((G42) PU0.d(strE, linkedHashMap)).b) : null;
            }
            if (l == null) {
                F42 f42B = b(this, str, str2);
                if (f42B == F42.R && z) {
                    String strS = C0675Gm0.S(3, 0L);
                    String strJ = j(str2);
                    if (strS != null && strJ.length() > 0 && C0675Gm0.V != null) {
                        C4133fJ2 c4133fJ2 = C4133fJ2.a;
                        i = (C4133fJ2.b(C0675Gm0.X) && AbstractC5868ln2.x(j(strS), strJ, false)) ? 1 : 0;
                    }
                    AbstractC3806e6.c("GATE asked_in_words tool=" + str3 + " match=" + i);
                }
                return f42B;
            }
            C4133fJ2 c4133fJ3 = C4133fJ2.a;
            if (!C4133fJ2.b(l.longValue())) {
                long jLongValue = l.longValue();
                j43.R = this;
                j43.S = str;
                j43.T = str2;
                j43.W = 1;
                if (Rg3.w(str3, jLongValue, j, j43, 20) == xu) {
                    return xu;
                }
            }
            k42 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = j43.T;
            str = j43.S;
            k42 = j43.R;
            Gg3.i(obj);
        }
        return b(k42, str, str2);
    }
}

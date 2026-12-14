package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class UH0 {
    public static volatile String b;
    public static volatile long c;
    public static volatile String e;
    public static volatile long f;
    public static final UH0 a = new UH0();
    public static final C8791wi d = new C8791wi();

    public static ArrayList a(long j, long j2) {
        ArrayList arrayList;
        C8791wi c8791wi = d;
        synchronized (c8791wi) {
            try {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : c8791wi) {
                    if (j2 - ((Number) ((C5911ly1) obj).P).longValue() <= j) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((C5911ly1) it.next()).O);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public static /* synthetic */ ArrayList b(int i, long j) {
        if ((i & 1) != 0) {
            j = 90000;
        }
        return a(j, System.currentTimeMillis());
    }

    public static String c(long j, long j2) {
        String str = b;
        if (str != null && j2 - c <= j) {
            return str;
        }
        return null;
    }

    public static /* synthetic */ String d(UH0 uh0, long j, int i) {
        if ((i & 1) != 0) {
            j = 12000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        uh0.getClass();
        return c(j, jCurrentTimeMillis);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008b A[LOOP:2: B:45:0x008b->B:51:0x009e, LOOP_START, PHI: r4
  0x008b: PHI (r4v2 int) = (r4v1 int), (r4v4 int) binds: [B:44:0x0089, B:51:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2 A[SYNTHETIC] */
    public static void e(String str) {
        String lowerCase;
        int i;
        char cCharAt;
        char cCharAt2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = b;
        int i2 = 0;
        if (str2 != null && (!AbstractC8011tn2.o(str2)) && !AbstractC8011tn2.u(str, str2, false) && !AbstractC8011tn2.u(str2, str, false)) {
            C8791wi c8791wi = d;
            synchronized (c8791wi) {
                c8791wi.h(new C5911ly1(str2, Long.valueOf(c)));
                while (true) {
                    C8791wi c8791wi2 = d;
                    if (c8791wi2.Q <= 3) {
                        break;
                    } else {
                        c8791wi2.o();
                    }
                }
            }
        }
        b = str;
        c = jCurrentTimeMillis;
        boolean z = AbstractC8446vQ2.b;
        if (AbstractC8446vQ2.a == 0 || AbstractC8446vQ2.b || str.length() == 0) {
            return;
        }
        List list = AbstractC8446vQ2.d;
        if ((list instanceof Collection) && list.isEmpty()) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            while (i2 < lowerCase.length()) {
                while (i2 < lowerCase.length()) {
                    i2++;
                }
                i = i2;
                while (i < lowerCase.length()) {
                    i++;
                }
                if (i > i2) {
                    if (AbstractC8446vQ2.c.contains(lowerCase.substring(i2, i))) {
                    }
                }
                i2 = i;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
            }
        }
        lowerCase = str.toLowerCase(Locale.ROOT);
        while (i2 < lowerCase.length()) {
            while (i2 < lowerCase.length() && ('a' > (cCharAt2 = lowerCase.charAt(i2)) || cCharAt2 >= '{')) {
                i2++;
            }
            i = i2;
            while (i < lowerCase.length() && 'a' <= (cCharAt = lowerCase.charAt(i)) && cCharAt < '{') {
                i++;
            }
            if (i > i2) {
                if (AbstractC8446vQ2.c.contains(lowerCase.substring(i2, i))) {
                }
            }
            i2 = i;
        }
        return;
        AbstractC8446vQ2.b = true;
    }

    public static String f(long j, long j2) {
        String str = e;
        if (str != null && j2 - f <= j) {
            return str;
        }
        return null;
    }

    public static /* synthetic */ String g(int i, long j) {
        if ((i & 1) != 0) {
            j = 12000;
        }
        return f(j, System.currentTimeMillis());
    }
}

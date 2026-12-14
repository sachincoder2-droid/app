package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y53 {
    public static final C7191qj1 a;

    static {
        C7554s53 c7554s53 = C7554s53.c;
        a = new C7191qj1(17);
    }

    public static void A(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        rf0.getClass();
        boolean z2 = list instanceof Y33;
        int i2 = 0;
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    c3528d33.l(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            c3528d33.o(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iD += C3528d33.d(((Integer) list.get(i3)).intValue());
            }
            c3528d33.q(iD);
            while (i2 < list.size()) {
                c3528d33.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        Y33 y33 = (Y33) list;
        if (!z) {
            while (i2 < y33.Q) {
                c3528d33.l(i, y33.g(i2));
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < y33.Q; i4++) {
            iD2 += C3528d33.d(y33.g(i4));
        }
        c3528d33.q(iD2);
        while (i2 < y33.Q) {
            c3528d33.m(y33.g(i2));
            i2++;
        }
    }

    public static void B(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c3528d33.r(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD += C3528d33.d(((Long) list.get(i3)).longValue());
        }
        c3528d33.q(iD);
        while (i2 < list.size()) {
            c3528d33.s(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void C(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        rf0.getClass();
        boolean z2 = list instanceof Y33;
        int i2 = 0;
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    c3528d33.h(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            c3528d33.o(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            c3528d33.q(i3);
            while (i2 < list.size()) {
                c3528d33.i(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        Y33 y33 = (Y33) list;
        if (!z) {
            while (i2 < y33.Q) {
                c3528d33.h(i, y33.g(i2));
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < y33.Q; i6++) {
            y33.g(i6);
            i5 += 4;
        }
        c3528d33.q(i5);
        while (i2 < y33.Q) {
            c3528d33.i(y33.g(i2));
            i2++;
        }
    }

    public static void D(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c3528d33.j(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        c3528d33.q(i3);
        while (i2 < list.size()) {
            c3528d33.k(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void a(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        rf0.getClass();
        boolean z2 = list instanceof Y33;
        int i2 = 0;
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    c3528d33.p(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            c3528d33.o(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iC += C3528d33.c((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            c3528d33.q(iC);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                c3528d33.q((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        Y33 y33 = (Y33) list;
        if (!z) {
            while (i2 < y33.Q) {
                int iG = y33.g(i2);
                c3528d33.p(i, (iG >> 31) ^ (iG + iG));
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < y33.Q; i4++) {
            int iG2 = y33.g(i4);
            iC2 += C3528d33.c((iG2 >> 31) ^ (iG2 + iG2));
        }
        c3528d33.q(iC2);
        while (i2 < y33.Q) {
            int iG3 = y33.g(i2);
            c3528d33.q((iG3 >> 31) ^ (iG3 + iG3));
            i2++;
        }
    }

    public static void b(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                c3528d33.r(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iD += C3528d33.d((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        c3528d33.q(iD);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            c3528d33.s((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void c(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        rf0.getClass();
        boolean z2 = list instanceof Y33;
        int i2 = 0;
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    c3528d33.p(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            c3528d33.o(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += C3528d33.c(((Integer) list.get(i3)).intValue());
            }
            c3528d33.q(iC);
            while (i2 < list.size()) {
                c3528d33.q(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        Y33 y33 = (Y33) list;
        if (!z) {
            while (i2 < y33.Q) {
                c3528d33.p(i, y33.g(i2));
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < y33.Q; i4++) {
            iC2 += C3528d33.c(y33.g(i4));
        }
        c3528d33.q(iC2);
        while (i2 < y33.Q) {
            c3528d33.q(y33.g(i2));
            i2++;
        }
    }

    public static void d(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c3528d33.r(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD += C3528d33.d(((Long) list.get(i3)).longValue());
        }
        c3528d33.q(iD);
        while (i2 < list.size()) {
            c3528d33.s(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int iD;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof Y33) {
            Y33 y33 = (Y33) list;
            iD = 0;
            while (i < size) {
                iD += C3528d33.d(y33.g(i));
                i++;
            }
        } else {
            iD = 0;
            while (i < size) {
                iD += C3528d33.d(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iD;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C3528d33.c(i << 3) + 4) * size;
    }

    public static int h(List list) {
        return list.size() * 4;
    }

    public static int i(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C3528d33.c(i << 3) + 8) * size;
    }

    public static int j(List list) {
        return list.size() * 8;
    }

    public static int k(List list) {
        int iD;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof Y33) {
            Y33 y33 = (Y33) list;
            iD = 0;
            while (i < size) {
                iD += C3528d33.d(y33.g(i));
                i++;
            }
        } else {
            iD = 0;
            while (i < size) {
                iD += C3528d33.d(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iD;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i = 0; i < size; i++) {
            iD += C3528d33.d(((Long) list.get(i)).longValue());
        }
        return iD;
    }

    public static int m(int i, Object obj, T53 t53) {
        return C3528d33.u((AbstractC7539s23) obj, t53) + C3528d33.c(i << 3);
    }

    public static int n(List list) {
        int iC;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof Y33) {
            Y33 y33 = (Y33) list;
            iC = 0;
            while (i < size) {
                int iG = y33.g(i);
                iC += C3528d33.c((iG >> 31) ^ (iG + iG));
                i++;
            }
        } else {
            iC = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iC += C3528d33.c((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
        }
        return iC;
    }

    public static int o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iD += C3528d33.d((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iD;
    }

    public static int p(List list) {
        int iC;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof Y33) {
            Y33 y33 = (Y33) list;
            iC = 0;
            while (i < size) {
                iC += C3528d33.c(y33.g(i));
                i++;
            }
        } else {
            iC = 0;
            while (i < size) {
                iC += C3528d33.c(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iC;
    }

    public static int q(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i = 0; i < size; i++) {
            iD += C3528d33.d(((Long) list.get(i)).longValue());
        }
        return iD;
    }

    public static Object r(Object obj, int i, int i2, Object obj2) {
        Object obj3 = obj2;
        if (obj2 == null) {
            W33 w33 = (W33) obj;
            B63 b63 = w33.zzc;
            obj3 = b63;
            if (b63 == B63.f) {
                B63 b63B = B63.b();
                w33.zzc = b63B;
                obj3 = b63B;
            }
        }
        ((B63) obj3).c(i << 3, Long.valueOf(i2));
        return obj3;
    }

    public static void s(Object obj, Object obj2) {
        C33 c33 = ((P33) obj2).zzb;
        if (c33.a.isEmpty()) {
            return;
        }
        C33 c33N = ((P33) obj).n();
        c33N.getClass();
        C3008b63 c3008b63 = c33.a;
        int i = c3008b63.P;
        for (int i2 = 0; i2 < i; i2++) {
            c33N.g(c3008b63.d(i2));
        }
        Iterator it = c3008b63.b().iterator();
        while (it.hasNext()) {
            c33N.g((Map.Entry) it.next());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void t(Object obj, Object obj2) {
        W33 w33 = (W33) obj;
        B63 b63 = w33.zzc;
        B63 b64 = ((W33) obj2).zzc;
        B63 b65 = B63.f;
        if (!b65.equals(b64)) {
            if (b65.equals(b63)) {
                int i = b63.a + b64.a;
                int[] iArrCopyOf = Arrays.copyOf(b63.b, i);
                System.arraycopy(b64.b, 0, iArrCopyOf, b63.a, b64.a);
                Object[] objArrCopyOf = Arrays.copyOf(b63.c, i);
                System.arraycopy(b64.c, 0, objArrCopyOf, b63.a, b64.a);
                b63 = new B63(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                b63.getClass();
                if (!b64.equals(b65)) {
                    if (!b63.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = b63.a + b64.a;
                    b63.e(i2);
                    System.arraycopy(b64.b, 0, b63.b, b63.a, b64.a);
                    System.arraycopy(b64.c, 0, b63.c, b63.a, b64.a);
                    b63.a = i2;
                }
            }
        }
        w33.zzc = b63;
    }

    public static void u(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                c3528d33.q(i << 3);
                c3528d33.e(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        c3528d33.q(i3);
        while (i2 < list.size()) {
            c3528d33.e(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void v(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c3528d33.j(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        c3528d33.q(i3);
        while (i2 < list.size()) {
            c3528d33.k(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void w(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        rf0.getClass();
        boolean z2 = list instanceof Y33;
        int i2 = 0;
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    c3528d33.l(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            c3528d33.o(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iD += C3528d33.d(((Integer) list.get(i3)).intValue());
            }
            c3528d33.q(iD);
            while (i2 < list.size()) {
                c3528d33.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        Y33 y33 = (Y33) list;
        if (!z) {
            while (i2 < y33.Q) {
                c3528d33.l(i, y33.g(i2));
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < y33.Q; i4++) {
            iD2 += C3528d33.d(y33.g(i4));
        }
        c3528d33.q(iD2);
        while (i2 < y33.Q) {
            c3528d33.m(y33.g(i2));
            i2++;
        }
    }

    public static void x(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        rf0.getClass();
        boolean z2 = list instanceof Y33;
        int i2 = 0;
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    c3528d33.h(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            c3528d33.o(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            c3528d33.q(i3);
            while (i2 < list.size()) {
                c3528d33.i(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        Y33 y33 = (Y33) list;
        if (!z) {
            while (i2 < y33.Q) {
                c3528d33.h(i, y33.g(i2));
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < y33.Q; i6++) {
            y33.g(i6);
            i5 += 4;
        }
        c3528d33.q(i5);
        while (i2 < y33.Q) {
            c3528d33.i(y33.g(i2));
            i2++;
        }
    }

    public static void y(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c3528d33.j(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        c3528d33.q(i3);
        while (i2 < list.size()) {
            c3528d33.k(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void z(int i, List list, RF0 rf0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        rf0.getClass();
        boolean z2 = list instanceof G33;
        int i2 = 0;
        C3528d33 c3528d33 = (C3528d33) rf0.P;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    c3528d33.h(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            c3528d33.o(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            c3528d33.q(i3);
            while (i2 < list.size()) {
                c3528d33.i(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        G33 g33 = (G33) list;
        if (!z) {
            while (i2 < g33.Q) {
                g33.h(i2);
                c3528d33.h(i, Float.floatToRawIntBits(g33.P[i2]));
                i2++;
            }
            return;
        }
        c3528d33.o(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g33.Q; i6++) {
            g33.h(i6);
            float f = g33.P[i6];
            i5 += 4;
        }
        c3528d33.q(i5);
        while (i2 < g33.Q) {
            g33.h(i2);
            c3528d33.i(Float.floatToRawIntBits(g33.P[i2]));
            i2++;
        }
    }
}

package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class JZ1 {
    public static final Class a;
    public static final WG2 b;
    public static final WG2 c;
    public static final WG2 d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = A(false);
        c = A(true);
        d = new WG2();
    }

    public static WG2 A(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (WG2) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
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
    public static void B(WG2 wg2, Object obj, Object obj2) {
        wg2.getClass();
        AbstractC0979Jk0 abstractC0979Jk0 = (AbstractC0979Jk0) obj;
        VG2 vg2 = abstractC0979Jk0.unknownFields;
        VG2 vg3 = ((AbstractC0979Jk0) obj2).unknownFields;
        VG2 vg4 = VG2.f;
        if (!vg4.equals(vg3)) {
            if (vg4.equals(vg2)) {
                int i = vg2.a + vg3.a;
                int[] iArrCopyOf = Arrays.copyOf(vg2.b, i);
                System.arraycopy(vg3.b, 0, iArrCopyOf, vg2.a, vg3.a);
                Object[] objArrCopyOf = Arrays.copyOf(vg2.c, i);
                System.arraycopy(vg3.c, 0, objArrCopyOf, vg2.a, vg3.a);
                vg2 = new VG2(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                vg2.getClass();
                if (!vg3.equals(vg4)) {
                    if (!vg2.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = vg2.a + vg3.a;
                    vg2.a(i2);
                    System.arraycopy(vg3.b, 0, vg2.b, vg2.a, vg3.a);
                    System.arraycopy(vg3.c, 0, vg2.c, vg2.a, vg3.a);
                    vg2.a = i2;
                }
            }
        }
        abstractC0979Jk0.unknownFields = vg2;
    }

    public static boolean C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void D(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.M(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = C5748lM.f;
            i3++;
        }
        c5748lM.c0(i3);
        while (i2 < list.size()) {
            c5748lM.K(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void E(int i, List list, C6666om0 c6666om0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6666om0.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((C5748lM) c6666om0.P).O(i, (C1745Qu) list.get(i2));
        }
    }

    public static void F(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                c5748lM.getClass();
                c5748lM.S(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = C5748lM.f;
            i3 += 8;
        }
        c5748lM.c0(i3);
        while (i2 < list.size()) {
            c5748lM.T(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void G(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.U(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int iU = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iU += C5748lM.u(((Integer) list.get(i3)).intValue());
        }
        c5748lM.c0(iU);
        while (i2 < list.size()) {
            c5748lM.V(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void H(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.Q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = C5748lM.f;
            i3 += 4;
        }
        c5748lM.c0(i3);
        while (i2 < list.size()) {
            c5748lM.R(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void I(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.S(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = C5748lM.f;
            i3 += 8;
        }
        c5748lM.c0(i3);
        while (i2 < list.size()) {
            c5748lM.T(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void J(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                c5748lM.getClass();
                c5748lM.Q(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = C5748lM.f;
            i3 += 4;
        }
        c5748lM.c0(i3);
        while (i2 < list.size()) {
            c5748lM.R(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void K(int i, List list, C6666om0 c6666om0, GZ1 gz1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6666om0.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            c6666om0.S(i, list.get(i2), gz1);
        }
    }

    public static void L(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.U(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int iU = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iU += C5748lM.u(((Integer) list.get(i3)).intValue());
        }
        c5748lM.c0(iU);
        while (i2 < list.size()) {
            c5748lM.V(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void M(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.d0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int iG = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iG += C5748lM.G(((Long) list.get(i3)).longValue());
        }
        c5748lM.c0(iG);
        while (i2 < list.size()) {
            c5748lM.e0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void N(int i, List list, C6666om0 c6666om0, GZ1 gz1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6666om0.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            c6666om0.V(i, list.get(i2), gz1);
        }
    }

    public static void O(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.Q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = C5748lM.f;
            i3 += 4;
        }
        c5748lM.c0(i3);
        while (i2 < list.size()) {
            c5748lM.R(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void P(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.S(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = C5748lM.f;
            i3 += 8;
        }
        c5748lM.c0(i3);
        while (i2 < list.size()) {
            c5748lM.T(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void Q(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                c5748lM.b0(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iE += C5748lM.E((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c5748lM.c0(iE);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            c5748lM.c0((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i2++;
        }
    }

    public static void R(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                c5748lM.d0(i, (jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int iG = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iG += C5748lM.G((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c5748lM.c0(iG);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            c5748lM.e0((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i2++;
        }
    }

    public static void S(int i, List list, C6666om0 c6666om0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6666om0.getClass();
        boolean z = list instanceof HK0;
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.Y(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        HK0 hk0 = (HK0) list;
        while (i2 < list.size()) {
            Object raw = hk0.getRaw(i2);
            if (raw instanceof String) {
                c5748lM.Y(i, (String) raw);
            } else {
                c5748lM.O(i, (C1745Qu) raw);
            }
            i2++;
        }
    }

    public static void T(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.b0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iE += C5748lM.E(((Integer) list.get(i3)).intValue());
        }
        c5748lM.c0(iE);
        while (i2 < list.size()) {
            c5748lM.c0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void U(int i, List list, C6666om0 c6666om0, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C5748lM c5748lM = (C5748lM) c6666om0.P;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c5748lM.d0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c5748lM.a0(i, 2);
        int iG = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iG += C5748lM.G(((Long) list.get(i3)).longValue());
        }
        c5748lM.c0(iG);
        while (i2 < list.size()) {
            c5748lM.e0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int a(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C5748lM.k(i) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = C5748lM.C(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iC += C5748lM.m((C1745Qu) list.get(i2));
        }
        return iC;
    }

    public static int d(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C5748lM.C(i) * size) + e(list);
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = 0;
        for (int i = 0; i < size; i++) {
            iU += C5748lM.u(((Integer) list.get(i)).intValue());
        }
        return iU;
    }

    public static int f(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C5748lM.p(i) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C5748lM.q(i) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i, List list, GZ1 gz1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iS += C5748lM.s(i, (AbstractC4580h0) list.get(i2), gz1);
        }
        return iS;
    }

    public static int k(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C5748lM.C(i) * size) + l(list);
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = 0;
        for (int i = 0; i < size; i++) {
            iU += C5748lM.u(((Integer) list.get(i)).intValue());
        }
        return iU;
    }

    public static int m(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C5748lM.C(i) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = 0;
        for (int i = 0; i < size; i++) {
            iG += C5748lM.G(((Long) list.get(i)).longValue());
        }
        return iG;
    }

    public static int o(int i, Object obj, GZ1 gz1) {
        int iC = C5748lM.C(i);
        int iB = ((AbstractC4580h0) obj).b(gz1);
        return C5748lM.E(iB) + iB + iC;
    }

    public static int p(int i, List list, GZ1 gz1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = C5748lM.C(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            int iB = ((AbstractC4580h0) list.get(i2)).b(gz1);
            iC += C5748lM.E(iB) + iB;
        }
        return iC;
    }

    public static int q(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C5748lM.C(i) * size) + r(list);
    }

    public static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = 0;
        for (int i = 0; i < size; i++) {
            int iIntValue = ((Integer) list.get(i)).intValue();
            iE += C5748lM.E((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iE;
    }

    public static int s(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C5748lM.C(i) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iG += C5748lM.G((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iG;
    }

    public static int u(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iC = C5748lM.C(i) * size;
        if (list instanceof HK0) {
            HK0 hk0 = (HK0) list;
            while (i2 < size) {
                Object raw = hk0.getRaw(i2);
                iC = (raw instanceof C1745Qu ? C5748lM.m((C1745Qu) raw) : C5748lM.B((String) raw)) + iC;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iC = (obj instanceof C1745Qu ? C5748lM.m((C1745Qu) obj) : C5748lM.B((String) obj)) + iC;
                i2++;
            }
        }
        return iC;
    }

    public static int v(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C5748lM.C(i) * size) + w(list);
    }

    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = 0;
        for (int i = 0; i < size; i++) {
            iE += C5748lM.E(((Integer) list.get(i)).intValue());
        }
        return iE;
    }

    public static int x(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C5748lM.C(i) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = 0;
        for (int i = 0; i < size; i++) {
            iG += C5748lM.G(((Long) list.get(i)).longValue());
        }
        return iG;
    }

    public static Object z(Object obj, int i, List list, Object obj2, WG2 wg2) {
        return obj2;
    }
}

package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: rh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7450rh3 {
    public static C6986pz0 a;

    public static final void a(AbstractC2807aM2 abstractC2807aM2, U70 u70, C6825pN0 c6825pN0) {
        AutoCloseable autoCloseable;
        C3075bM2 c3075bM2 = abstractC2807aM2.a;
        if (c3075bM2 != null) {
            synchronized (c3075bM2.a) {
                autoCloseable = (AutoCloseable) c3075bM2.b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        SX1 sx1 = (SX1) autoCloseable;
        if (sx1 == null || sx1.Q) {
            return;
        }
        sx1.c(u70, c6825pN0);
        d(u70, c6825pN0);
    }

    public static C5911ly1 b(int i, List list, Set set) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            int size2 = (i + i2) % list.size();
            EnumC3991en enumC3991enC = c((EnumC3991en) list.get(size2), set);
            if (enumC3991enC != null && !enumC3991enC.P) {
                return new C5911ly1(enumC3991enC, Integer.valueOf((size2 + 1) % list.size()));
            }
        }
        return null;
    }

    public static EnumC3991en c(EnumC3991en enumC3991en, Set set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (enumC3991en != null) {
            String str = enumC3991en.O;
            if (set.contains(str)) {
                return enumC3991en;
            }
            if (!linkedHashSet.add(str)) {
                return null;
            }
            String str2 = enumC3991en.Q;
            if (str2 != null) {
                EnumC3991en.S.getClass();
                enumC3991en = C7191qj1.p(str2);
            } else {
                enumC3991en = null;
            }
        }
        return null;
    }

    public static void d(U70 u70, C6825pN0 c6825pN0) {
        EnumC3344cN0 enumC3344cN0 = c6825pN0.d;
        if (enumC3344cN0 == EnumC3344cN0.P || enumC3344cN0.a(EnumC3344cN0.R)) {
            u70.f();
        } else {
            c6825pN0.a(new C9543zX(1, c6825pN0, u70));
        }
    }
}

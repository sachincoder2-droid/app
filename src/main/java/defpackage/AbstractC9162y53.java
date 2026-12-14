package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: y53, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9162y53 {
    public static final C2659Zo1 a = new C2659Zo1("NO_OWNER", 7);
    public static volatile String b = "";
    public static volatile long c;

    public static C0772Hk1 a() {
        return new C0772Hk1(false);
    }

    public static final boolean b(C4859i20 c4859i20, long j) {
        if (!c4859i20.O.a0) {
            return false;
        }
        IA0 ia0 = (IA0) S03.h(c4859i20).k0.c;
        if (!ia0.Z0().a0) {
            return false;
        }
        long j2 = ia0.Q;
        long jT = ia0.T(0L);
        float fE = C1935Sp1.e(jT);
        float f = C1935Sp1.f(jT);
        float f2 = ((int) (j2 >> 32)) + fE;
        float f3 = ((int) (j2 & 4294967295L)) + f;
        float fE2 = C1935Sp1.e(j);
        if (fE > fE2 || fE2 > f2) {
            return false;
        }
        float f4 = C1935Sp1.f(j);
        return f <= f4 && f4 <= f3;
    }

    public static boolean c(ArrayList arrayList) {
        if (arrayList.isEmpty() || ((C5836lg1) arrayList.get(0)).a <= 0) {
            return false;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((C5836lg1) arrayList.get(i)).c >= 500) {
                return false;
            }
            if (i > 0 && ((C5836lg1) arrayList.get(i)).a - ((C5836lg1) arrayList.get(i - 1)).b >= 500) {
                return false;
            }
        }
        return true;
    }
}

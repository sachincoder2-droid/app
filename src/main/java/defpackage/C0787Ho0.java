package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ho0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0787Ho0 {
    public static final C0453Ei2 a = new C0453Ei2(C8427vM.b);
    public static final C3208br2 b = new C3208br2(C2618Ze0.o0);
    public static final C3208br2 c = new C3208br2(C2618Ze0.q0);
    public static final C3208br2 d = new C3208br2(C2618Ze0.r0);
    public static final C3208br2 e = new C3208br2(C2618Ze0.t0);
    public static final C3208br2 f = new C3208br2(C2618Ze0.m0);
    public static final C3208br2 g = new C3208br2(C2618Ze0.n0);
    public static final C3208br2 h = new C3208br2(C2618Ze0.p0);
    public static final C3208br2 i = new C3208br2(C0683Go0.Q);
    public static final C3208br2 j = new C3208br2(C2618Ze0.s0);

    public static final String a(float f2, float f3, float f4) {
        return "M" + (f2 - f4) + "," + f3 + "a" + f4 + "," + f4 + " 0 1,0 " + (2 * f4) + ",0a" + f4 + "," + f4 + " 0 1,0 " + ((-2) * f4) + ",0z";
    }

    public static final void b(C6450nz0 c6450nz0, String str) {
        int i2 = ZJ2.a;
        List list = Q50.O;
        if (str != null) {
            AW2 aw2 = new AW2(13);
            ArrayList arrayList = (ArrayList) aw2.P;
            if (arrayList == null) {
                arrayList = new ArrayList();
                aw2.P = arrayList;
            } else {
                arrayList.clear();
            }
            aw2.q(str, arrayList);
            ArrayList arrayList2 = (ArrayList) aw2.P;
            if (arrayList2 != null) {
                list = arrayList2;
            }
        }
        C6450nz0.a(c6450nz0, list, null, a, 0.0f, null, 0.0f, 0.0f, 0, 0, 0.0f, 16374);
    }

    public static final void c(C6450nz0 c6450nz0, String str, float f2) {
        int i2 = ZJ2.a;
        List list = Q50.O;
        if (str != null) {
            AW2 aw2 = new AW2(13);
            ArrayList arrayList = (ArrayList) aw2.P;
            if (arrayList == null) {
                arrayList = new ArrayList();
                aw2.P = arrayList;
            } else {
                arrayList.clear();
            }
            aw2.q(str, arrayList);
            ArrayList arrayList2 = (ArrayList) aw2.P;
            if (arrayList2 != null) {
                list = arrayList2;
            }
        }
        C6450nz0.a(c6450nz0, list, null, null, 0.0f, a, 0.0f, f2, 1, 1, 0.0f, 15446);
    }
}

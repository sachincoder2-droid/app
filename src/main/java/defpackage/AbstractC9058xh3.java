package defpackage;

import androidx.compose.foundation.e;
import java.util.ArrayList;

/* JADX INFO: renamed from: xh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9058xh3 {
    public static C6986pz0 a;

    public static final C6986pz0 a() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Lightbulb", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        long j = C8427vM.b;
        C0453Ei2 c0453Ei2 = new C0453Ei2(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C1555Oy1(12.0f, 22.0f));
        arrayList.add(new C2075Ty1(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f));
        arrayList.add(new C2179Uy1(-4.0f));
        arrayList.add(new C1243Ly1(10.0f, 21.1f, 10.9f, 22.0f, 12.0f, 22.0f));
        C1140Ky1 c1140Ky1 = C1140Ky1.c;
        arrayList.add(c1140Ky1);
        C6450nz0.a(c6450nz0, arrayList, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C0453Ei2 c0453Ei3 = new C0453Ei2(j);
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(9.0f, 19.0f);
        c0724Gy1.f(6.0f);
        c0724Gy1.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0724Gy1.m(0.0f);
        c0724Gy1.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        c0724Gy1.e(9.0f);
        c0724Gy1.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        c0724Gy1.m(0.0f);
        c0724Gy1.c(8.0f, 18.55f, 8.45f, 19.0f, 9.0f, 19.0f);
        c0724Gy1.b();
        C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C0453Ei2 c0453Ei4 = new C0453Ei2(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new C1555Oy1(12.0f, 2.0f));
        arrayList2.add(new C1243Ly1(7.86f, 2.0f, 4.5f, 5.36f, 4.5f, 9.5f));
        arrayList2.add(new C2075Ty1(0.0f, 3.82f, 2.66f, 5.86f, 3.77f, 6.5f));
        arrayList2.add(new C2179Uy1(7.46f));
        arrayList2.add(new C2075Ty1(1.11f, -0.64f, 3.77f, -2.68f, 3.77f, -6.5f));
        arrayList2.add(new C1243Ly1(19.5f, 5.36f, 16.14f, 2.0f, 12.0f, 2.0f));
        arrayList2.add(c1140Ky1);
        C6450nz0.a(c6450nz0, arrayList2, "", c0453Ei4, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    public static InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1, X02 x02) {
        return AbstractC3172bi3.a(interfaceC3170bi1, new e(x02, false, null, true, false));
    }

    public static final X02 c(int i, C7639sQ c7639sQ, int i2, int i3) {
        boolean z = true;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        YJ1 yj1 = X02.i;
        if ((((i2 & 14) ^ 6) <= 4 || !c7639sQ.e(i)) && (i2 & 6) != 4) {
            z = false;
        }
        Object objQ = c7639sQ.Q();
        if (z || objQ == C6300nQ.a) {
            objQ = new Q02(i);
            c7639sQ.l0(objQ);
        }
        return (X02) AbstractC6374ng3.d(objArr, yj1, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4);
    }

    public static InterfaceC3170bi1 d(InterfaceC3170bi1 interfaceC3170bi1, X02 x02) {
        return AbstractC3172bi3.a(interfaceC3170bi1, new e(x02, false, null, true, true));
    }
}

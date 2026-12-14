package defpackage;

import androidx.compose.foundation.layout.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class E80 {
    public static final E80 a = new E80();

    static {
        a.a(N80.a, 0);
    }

    public final void a(int i, C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1, boolean z) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-1987096744);
        if ((i & 6) == 0) {
            i2 = i | (c7639sQ.h(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (((i2 | 48) & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C6986pz0 c6986pz0B = AbstractC6885pb3.a;
            if (c6986pz0B == null) {
                C6450nz0 c6450nz0 = new C6450nz0("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i3 = ZJ2.a;
                C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new C1555Oy1(7.0f, 10.0f));
                arrayList.add(new C2283Vy1(5.0f, 5.0f));
                arrayList.add(new C2283Vy1(5.0f, -5.0f));
                arrayList.add(C1140Ky1.c);
                C6450nz0.a(c6450nz0, arrayList, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c6986pz0B = c6450nz0.b();
                AbstractC6885pb3.a = c6986pz0B;
            }
            AbstractC3760dw0.a(c6986pz0B, null, Tg3.e(c2527Yh1, z ? 180.0f : 0.0f), 0L, c7639sQ, 48, 8);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(this, z, interfaceC3170bi2, i, 1);
        }
    }
}

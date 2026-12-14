package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class JX1 implements HX1 {
    public static final YJ1 d;
    public final Map a;
    public final LinkedHashMap b = new LinkedHashMap();
    public LX1 c;

    static {
        C7884tK0 c7884tK0 = C7884tK0.h0;
        C4456gX1 c4456gX1 = C4456gX1.U;
        YJ1 yj1 = AbstractC3389cY1.a;
        d = new YJ1(16, c7884tK0, c4456gX1);
    }

    public JX1(Map map) {
        this.a = map;
    }

    @Override // defpackage.HX1
    public final void e(Object obj, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1198538093);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(this) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.e0(obj);
            Object objQ = c7639sQ.Q();
            Object obj2 = C6300nQ.a;
            if (objQ == obj2) {
                LX1 lx1 = this.c;
                if (!(lx1 != null ? lx1.b(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objQ = new IX1(this, obj);
                c7639sQ.l0(objQ);
            }
            IX1 ix1 = (IX1) objQ;
            AbstractC4242fi3.a(NX1.a.a(ix1.c), jn, c7639sQ, (i2 & 112) | 8);
            UG2 ug2 = UG2.a;
            boolean zI = c7639sQ.i(this) | c7639sQ.i(obj) | c7639sQ.i(ix1);
            Object objQ2 = c7639sQ.Q();
            if (zI || objQ2 == obj2) {
                objQ2 = new C7081qK0(this, obj, ix1, 27);
                c7639sQ.l0(objQ2);
            }
            A03.a(ug2, (InterfaceC0139Bi0) objQ2, c7639sQ);
            c7639sQ.w();
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(this, obj, jn, i, 13);
        }
    }

    @Override // defpackage.HX1
    public final void f(Object obj) {
        IX1 ix1 = (IX1) this.b.get(obj);
        if (ix1 != null) {
            ix1.b = false;
        } else {
            this.a.remove(obj);
        }
    }
}

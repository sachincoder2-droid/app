package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class BK0 implements LX1, HX1 {
    public final LX1 a;
    public final C9126xy1 b;
    public final LinkedHashSet c;

    public BK0(LX1 lx1, Map map) {
        AK0 ak0 = new AK0(lx1, 0);
        C7204qm2 c7204qm2 = NX1.a;
        this.a = new MX1(map, ak0);
        this.b = T03.h(null, H53.Y);
        this.c = new LinkedHashSet();
    }

    @Override // defpackage.LX1
    public final KX1 a(String str, InterfaceC0035Ai0 interfaceC0035Ai0) {
        return this.a.a(str, interfaceC0035Ai0);
    }

    @Override // defpackage.LX1
    public final boolean b(Object obj) {
        return this.a.b(obj);
    }

    @Override // defpackage.LX1
    public final Map c() {
        HX1 hx1 = (HX1) this.b.getValue();
        if (hx1 != null) {
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                hx1.f(it.next());
            }
        }
        return this.a.c();
    }

    @Override // defpackage.LX1
    public final Object d(String str) {
        return this.a.d(str);
    }

    @Override // defpackage.HX1
    public final void e(Object obj, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-697180401);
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
            HX1 hx1 = (HX1) this.b.getValue();
            if (hx1 == null) {
                throw new IllegalArgumentException("null wrappedHolder".toString());
            }
            hx1.e(obj, jn, c7639sQ, i2 & 126);
            boolean zI = c7639sQ.i(this) | c7639sQ.i(obj);
            Object objQ = c7639sQ.Q();
            if (zI || objQ == C6300nQ.a) {
                objQ = new C1562Pa0(10, this, obj);
                c7639sQ.l0(objQ);
            }
            A03.a(obj, (InterfaceC0139Bi0) objQ, c7639sQ);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) this, obj, (Object) jn, i, 24);
        }
    }

    @Override // defpackage.HX1
    public final void f(Object obj) {
        HX1 hx1 = (HX1) this.b.getValue();
        if (hx1 == null) {
            throw new IllegalArgumentException("null wrappedHolder".toString());
        }
        hx1.f(obj);
    }
}

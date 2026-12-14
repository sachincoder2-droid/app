package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: kJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5469kJ0 implements SJ0 {
    public final DJ0 a;
    public final C5201jJ0 b;
    public final TJ0 c;

    public C5469kJ0(DJ0 dj0, C5201jJ0 c5201jJ0, C0991Jn0 c0991Jn0) {
        this.a = dj0;
        this.b = c5201jJ0;
        this.c = c0991Jn0;
    }

    @Override // defpackage.SJ0
    public final int a() {
        return this.b.c().P;
    }

    @Override // defpackage.SJ0
    public final int b(Object obj) {
        return this.c.b(obj);
    }

    @Override // defpackage.SJ0
    public final void c(int i, Object obj, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(1493551140);
        if ((i2 & 6) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= c7639sQ.i(obj) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= c7639sQ.g(this) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC6111mh3.a(obj, i, this.a.o, ZF2.m(726189336, c7639sQ, new C7550s5(this, i, 10)), c7639sQ, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1202Lo(this, i, obj, i2, 3);
        }
    }

    @Override // defpackage.SJ0
    public final Object d(int i) {
        return this.b.b(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5469kJ0)) {
            return false;
        }
        return AbstractC2894ag3.b(this.b, ((C5469kJ0) obj).b);
    }

    @Override // defpackage.SJ0
    public final Object getKey(int i) {
        Object key = this.c.getKey(i);
        return key == null ? this.b.d(i) : key;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}

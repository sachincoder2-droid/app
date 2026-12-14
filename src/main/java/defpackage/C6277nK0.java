package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: nK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6277nK0 implements SJ0 {
    public final C9224yK0 a;
    public final C6009mK0 b;
    public final GJ0 c;
    public final TJ0 d;

    public C6277nK0(C9224yK0 c9224yK0, C6009mK0 c6009mK0, GJ0 gj0, C0991Jn0 c0991Jn0) {
        this.a = c9224yK0;
        this.b = c6009mK0;
        this.c = gj0;
        this.d = c0991Jn0;
    }

    @Override // defpackage.SJ0
    public final int a() {
        return this.b.c().P;
    }

    @Override // defpackage.SJ0
    public final int b(Object obj) {
        return this.d.b(obj);
    }

    @Override // defpackage.SJ0
    public final void c(int i, Object obj, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(-462424778);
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
            AbstractC6111mh3.a(obj, i, this.a.r, ZF2.m(-824725566, c7639sQ, new C7550s5(this, i, 11)), c7639sQ, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1202Lo(this, i, obj, i2, 4);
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
        if (!(obj instanceof C6277nK0)) {
            return false;
        }
        return AbstractC2894ag3.b(this.b, ((C6277nK0) obj).b);
    }

    @Override // defpackage.SJ0
    public final Object getKey(int i) {
        Object key = this.d.getKey(i);
        return key == null ? this.b.d(i) : key;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}

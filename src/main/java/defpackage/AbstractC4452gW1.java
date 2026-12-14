package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: gW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4452gW1 extends AbstractC2902ai1 implements InterfaceC9247yQ, InterfaceC2722a30, InterfaceC7340rI0 {
    public final C1703Qj1 b0;
    public final boolean c0;
    public final float d0;
    public final InterfaceC9499zM e0;
    public final InterfaceC0035Ai0 f0;
    public TR g0;
    public float h0;
    public boolean j0;
    public long i0 = 0;
    public final C2535Yj1 k0 = new C2535Yj1();

    public AbstractC4452gW1(C1703Qj1 c1703Qj1, boolean z, float f, C7939tY c7939tY, C8207uY c8207uY) {
        this.b0 = c1703Qj1;
        this.c0 = z;
        this.d0 = f;
        this.e0 = c7939tY;
        this.f0 = c8207uY;
    }

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        AbstractC5030if3.f(E0(), null, 0, new C4184fW1(this, null), 3);
    }

    public abstract void Q0(BK1 bk1, long j, float f);

    public abstract void R0(InterfaceC2990b30 interfaceC2990b30);

    public final void S0(DK1 dk1) {
        if (dk1 instanceof BK1) {
            Q0((BK1) dk1, this.i0, this.h0);
        } else if (dk1 instanceof CK1) {
            T0(((CK1) dk1).a);
        } else if (dk1 instanceof AK1) {
            T0(((AK1) dk1).a);
        }
    }

    public abstract void T0(BK1 bk1);

    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        ji0.b();
        TR tr = this.g0;
        if (tr != null) {
            tr.j(ji0, this.h0, this.e0.a());
        }
        R0(ji0);
    }

    @Override // defpackage.InterfaceC7340rI0
    public final void t(long j) {
        this.j0 = true;
        GY gy = S03.h(this).f0;
        this.i0 = Mf3.d(j);
        float f = this.d0;
        this.h0 = Float.isNaN(f) ? XV1.a(gy, this.c0, this.i0) : gy.C(f);
        C2535Yj1 c2535Yj1 = this.k0;
        Object[] objArr = c2535Yj1.a;
        int i = c2535Yj1.b;
        for (int i2 = 0; i2 < i; i2++) {
            S0((DK1) objArr[i2]);
        }
        Arrays.fill(c2535Yj1.a, 0, c2535Yj1.b, (Object) null);
        c2535Yj1.b = 0;
    }
}

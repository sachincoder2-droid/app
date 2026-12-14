package defpackage;

import androidx.compose.ui.input.pointer.SuspendPointerInputElement;

/* JADX INFO: loaded from: classes.dex */
public final class Z22 implements InterfaceC7917tS1 {
    public final long O;
    public final InterfaceC8883x32 P;
    public final long Q;
    public YJ1 R;
    public C9066xj1 S;
    public final InterfaceC3170bi1 T;

    public Z22(long j, InterfaceC8883x32 interfaceC8883x32, long j2) {
        YJ1 yj1 = YJ1.R;
        this.O = j;
        this.P = interfaceC8883x32;
        this.Q = j2;
        this.R = yj1;
        Y22 y22 = new Y22(this, 0);
        C2724a32 c2724a32 = new C2724a32(y22, interfaceC8883x32, j);
        C6278nK1 c6278nK1 = new C6278nK1(y22, interfaceC8883x32, j);
        C3794e32 c3794e32 = new C3794e32(c6278nK1, c2724a32, null);
        C7613sJ1 c7613sJ1 = AbstractC2456Xp2.a;
        this.T = AbstractC8229uc3.d(new SuspendPointerInputElement(c6278nK1, c2724a32, null, c3794e32, 4), AbstractC5421k73.a);
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void b() {
        Y22 y22 = new Y22(this, 1);
        Y22 y23 = new Y22(this, 2);
        long j = this.O;
        C9066xj1 c9066xj1 = new C9066xj1(j, y22, y23);
        C9151y32 c9151y32 = (C9151y32) this.P;
        c9151y32.getClass();
        if (j == 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "The selectable contains an invalid id: ").toString());
        }
        C2015Tj1 c2015Tj1 = c9151y32.c;
        if (!(!c2015Tj1.b(j))) {
            throw new IllegalArgumentException(("Another selectable with the id: " + c9066xj1 + ".selectableId has already subscribed.").toString());
        }
        int iC = c2015Tj1.c(j);
        c2015Tj1.b[iC] = j;
        c2015Tj1.c[iC] = c9066xj1;
        c9151y32.b.add(c9066xj1);
        c9151y32.a = false;
        this.S = c9066xj1;
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void c() {
        C9066xj1 c9066xj1 = this.S;
        if (c9066xj1 != null) {
            ((C9151y32) this.P).d(c9066xj1);
            this.S = null;
        }
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void d() {
        C9066xj1 c9066xj1 = this.S;
        if (c9066xj1 != null) {
            ((C9151y32) this.P).d(c9066xj1);
            this.S = null;
        }
    }
}

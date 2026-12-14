package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: renamed from: uh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8252uh1 extends L {
    public final boolean W;
    public final InterfaceC0035Ai0 a0;
    public final C2505Yc b0;
    public final WU c0;
    public final C9126xy1 d0;
    public Object e0;
    public boolean f0;

    public C8252uh1(Context context, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C2505Yc c2505Yc, C3639dU c3639dU) {
        super(context);
        this.W = z;
        this.a0 = interfaceC0035Ai0;
        this.b0 = c2505Yc;
        this.c0 = c3639dU;
        this.d0 = T03.h(XO.a, H53.Y);
    }

    @Override // defpackage.L
    public final void a(int i, C7639sQ c7639sQ) {
        int i2;
        c7639sQ.d0(576708319);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            ((InterfaceC0555Fi0) this.d0.getValue()).j(c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(this, i, 15);
        }
    }

    @Override // defpackage.L
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f0;
    }

    @Override // defpackage.L, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        if (!this.W || (i = Build.VERSION.SDK_INT) < 33) {
            return;
        }
        if (this.e0 == null) {
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.a0;
            this.e0 = i >= 34 ? AbstractC8861wz0.h(AbstractC7984th1.a(interfaceC0035Ai0, this.b0, this.c0)) : AbstractC6645oh1.a(interfaceC0035Ai0);
        }
        AbstractC6645oh1.b(this, this.e0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC6645oh1.c(this, this.e0);
        }
        this.e0 = null;
    }
}

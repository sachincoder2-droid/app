package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class TZ extends L {
    public final Window W;
    public final C9126xy1 a0;
    public boolean b0;
    public boolean c0;

    public TZ(Context context, Window window) {
        super(context);
        this.W = window;
        this.a0 = T03.h(ON.a, H53.Y);
    }

    @Override // defpackage.L
    public final void a(int i, C7639sQ c7639sQ) {
        int i2;
        c7639sQ.d0(1735448596);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            ((InterfaceC0555Fi0) this.a0.getValue()).j(c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(this, i, 6);
        }
    }

    @Override // defpackage.L
    public final void f(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.f(z, i, i2, i3, i4);
        if (this.b0 || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.W.setLayout(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
    }

    @Override // defpackage.L
    public final void g(int i, int i2) {
        if (this.b0) {
            super.g(i, i2);
            return;
        }
        super.g(View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    @Override // defpackage.L
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.c0;
    }
}

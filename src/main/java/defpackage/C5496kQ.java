package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: kQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5496kQ extends L {
    public final C9126xy1 W;
    public boolean a0;

    public C5496kQ(Context context) {
        super(context, null, 0);
        this.W = T03.h(null, H53.Y);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // defpackage.L
    public final void a(int i, C7639sQ c7639sQ) {
        int i2;
        c7639sQ.d0(420213850);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.W.getValue();
            if (interfaceC0555Fi0 == null) {
                c7639sQ.b0(358373017);
            } else {
                c7639sQ.b0(150107752);
                interfaceC0555Fi0.j(c7639sQ, 0);
            }
            c7639sQ.r(false);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(this, i, 3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C5496kQ.class.getName();
    }

    @Override // defpackage.L
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.a0;
    }

    public final void setContent(InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.a0 = true;
        this.W.setValue(interfaceC0555Fi0);
        if (isAttachedToWindow()) {
            c();
        }
    }
}

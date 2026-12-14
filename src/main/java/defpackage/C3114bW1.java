package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;

/* JADX INFO: renamed from: bW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3114bW1 extends View {
    public static final int[] T = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] U = new int[0];
    public SH2 O;
    public Boolean P;
    public Long Q;
    public RunnableC1963Sw1 R;
    public InterfaceC0035Ai0 S;

    private final void setRippleState(boolean z) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.R;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.Q;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (z || jLongValue >= 5) {
            int[] iArr = z ? T : U;
            SH2 sh2 = this.O;
            if (sh2 != null) {
                sh2.setState(iArr);
            }
        } else {
            RunnableC1963Sw1 runnableC1963Sw1 = new RunnableC1963Sw1(this, 4);
            this.R = runnableC1963Sw1;
            postDelayed(runnableC1963Sw1, 50L);
        }
        this.Q = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(C3114bW1 c3114bW1) {
        SH2 sh2 = c3114bW1.O;
        if (sh2 != null) {
            sh2.setState(U);
        }
        c3114bW1.R = null;
    }

    public final void b(BK1 bk1, boolean z, long j, int i, long j2, float f, InterfaceC0035Ai0 interfaceC0035Ai0) {
        if (this.O == null || !Boolean.valueOf(z).equals(this.P)) {
            SH2 sh2 = new SH2(z);
            setBackground(sh2);
            this.O = sh2;
            this.P = Boolean.valueOf(z);
        }
        SH2 sh3 = this.O;
        this.S = interfaceC0035Ai0;
        Integer num = sh3.Q;
        if (num == null || num.intValue() != i) {
            sh3.Q = Integer.valueOf(i);
            RH2.a.a(sh3, i);
        }
        e(f, j, j2);
        if (z) {
            sh3.setHotspot(C1935Sp1.e(bk1.a), C1935Sp1.f(bk1.a));
        } else {
            sh3.setHotspot(sh3.getBounds().centerX(), sh3.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.S = null;
        RunnableC1963Sw1 runnableC1963Sw1 = this.R;
        if (runnableC1963Sw1 != null) {
            removeCallbacks(runnableC1963Sw1);
            this.R.run();
        } else {
            SH2 sh2 = this.O;
            if (sh2 != null) {
                sh2.setState(U);
            }
        }
        SH2 sh3 = this.O;
        if (sh3 == null) {
            return;
        }
        sh3.setVisible(false, false);
        unscheduleDrawable(sh3);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(float f, long j, long j2) {
        SH2 sh2 = this.O;
        if (sh2 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            f *= 2;
        }
        long jB = C8427vM.b(AbstractC9316yf3.e(f, 1.0f), j2);
        C8427vM c8427vM = sh2.P;
        if (!(c8427vM == null ? false : C8427vM.c(c8427vM.a, jB))) {
            sh2.P = new C8427vM(jB);
            sh2.setColor(ColorStateList.valueOf(Qh3.n(jB)));
        }
        Rect rect = new Rect(0, 0, AbstractC7404rY0.l(C2088Ub2.d(j)), AbstractC7404rY0.l(C2088Ub2.b(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        sh2.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.S;
        if (interfaceC0035Ai0 != null) {
            interfaceC0035Ai0.a();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}

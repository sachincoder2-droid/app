package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.getmaya.android.R;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class HJ1 extends L {
    public InterfaceC0035Ai0 W;
    public KJ1 a0;
    public String b0;
    public final View c0;
    public final UF0 d0;
    public final WindowManager e0;
    public final WindowManager.LayoutParams f0;
    public JJ1 g0;
    public EnumC8144uI0 h0;
    public final C9126xy1 i0;
    public final C9126xy1 j0;
    public C2765aC0 k0;
    public final RY l0;
    public final Rect m0;
    public final C3701dh2 n0;
    public Object o0;
    public final C9126xy1 p0;
    public boolean q0;
    public final int[] r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HJ1(InterfaceC0035Ai0 interfaceC0035Ai0, KJ1 kj1, String str, View view, GY gy, JJ1 jj1, UUID uuid) {
        super(view.getContext());
        UF0 ij1 = Build.VERSION.SDK_INT >= 29 ? new IJ1(7) : new UF0(7);
        this.W = interfaceC0035Ai0;
        this.a0 = kj1;
        this.b0 = str;
        this.c0 = view;
        this.d0 = ij1;
        this.e0 = (WindowManager) view.getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        KJ1 kj2 = this.a0;
        boolean zB = AbstractC4208fc.b(view);
        boolean z = kj2.b;
        int i = kj2.a;
        if (z && zB) {
            i |= 8192;
        } else if (z && !zB) {
            i &= -8193;
        }
        layoutParams.flags = i;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f0 = layoutParams;
        this.g0 = jj1;
        this.h0 = EnumC8144uI0.O;
        H53 h53 = H53.Y;
        this.i0 = T03.h(null, h53);
        this.j0 = T03.h(null, h53);
        this.l0 = T03.d(new QA0(this, 29));
        this.m0 = new Rect();
        this.n0 = new C3701dh2(new C2870ac(this, 2));
        setId(android.R.id.content);
        AbstractC8244uf3.d(this, AbstractC8244uf3.a(view));
        AbstractC9048xf3.i(this, AbstractC9048xf3.f(view));
        AbstractC8780wf3.c(this, AbstractC8780wf3.b(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(gy.C((float) 8));
        setOutlineProvider(new YZ(2));
        this.p0 = T03.h(PN.a, h53);
        this.r0 = new int[2];
    }

    private final InterfaceC0555Fi0 getContent() {
        return (InterfaceC0555Fi0) this.p0.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC7876tI0 getParentLayoutCoordinates() {
        return (InterfaceC7876tI0) this.j0.getValue();
    }

    private final void setContent(InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.p0.setValue(interfaceC0555Fi0);
    }

    private final void setParentLayoutCoordinates(InterfaceC7876tI0 interfaceC7876tI0) {
        this.j0.setValue(interfaceC7876tI0);
    }

    @Override // defpackage.L
    public final void a(int i, C7639sQ c7639sQ) {
        int i2;
        c7639sQ.d0(-857613600);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            getContent().j(c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(this, i, 18);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.a0.c) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.W;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.L
    public final void f(boolean z, int i, int i2, int i3, int i4) {
        super.f(z, i, i2, i3, i4);
        this.a0.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f0;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.d0.getClass();
        this.e0.updateViewLayout(this, layoutParams);
    }

    @Override // defpackage.L
    public final void g(int i, int i2) {
        this.a0.getClass();
        super.g(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.l0.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f0;
    }

    public final EnumC8144uI0 getParentLayoutDirection() {
        return this.h0;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final C3568dC0 m0getPopupContentSizebOM6tXw() {
        return (C3568dC0) this.i0.getValue();
    }

    public final JJ1 getPositionProvider() {
        return this.g0;
    }

    @Override // defpackage.L
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.q0;
    }

    public L getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.b0;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void j(AbstractC8175uQ abstractC8175uQ, InterfaceC0555Fi0 interfaceC0555Fi0) {
        setParentCompositionContext(abstractC8175uQ);
        setContent(interfaceC0555Fi0);
        this.q0 = true;
    }

    public final void k(InterfaceC0035Ai0 interfaceC0035Ai0, KJ1 kj1, String str, EnumC8144uI0 enumC8144uI0) {
        int i;
        this.W = interfaceC0035Ai0;
        this.b0 = str;
        if (!AbstractC2894ag3.b(this.a0, kj1)) {
            kj1.getClass();
            WindowManager.LayoutParams layoutParams = this.f0;
            this.a0 = kj1;
            boolean zB = AbstractC4208fc.b(this.c0);
            boolean z = kj1.b;
            int i2 = kj1.a;
            if (z && zB) {
                i2 |= 8192;
            } else if (z && !zB) {
                i2 &= -8193;
            }
            layoutParams.flags = i2;
            this.d0.getClass();
            this.e0.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = enumC8144uI0.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                throw new C6288nN();
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    public final void l() {
        InterfaceC7876tI0 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.J()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jS = parentLayoutCoordinates.S();
            long jG = parentLayoutCoordinates.g(0L);
            C2765aC0 c2765aC0A = Lf3.a(Kf3.a(Math.round(C1935Sp1.e(jG)), Math.round(C1935Sp1.f(jG))), jS);
            if (c2765aC0A.equals(this.k0)) {
                return;
            }
            this.k0 = c2765aC0A;
            n();
        }
    }

    public final void m(InterfaceC7876tI0 interfaceC7876tI0) {
        setParentLayoutCoordinates(interfaceC7876tI0);
        l();
    }

    public final void n() {
        C3568dC0 c3568dC0M0getPopupContentSizebOM6tXw;
        C2765aC0 c2765aC0 = this.k0;
        if (c2765aC0 == null || (c3568dC0M0getPopupContentSizebOM6tXw = m0getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        UF0 uf0 = this.d0;
        uf0.getClass();
        View view = this.c0;
        Rect rect = this.m0;
        view.getWindowVisibleDisplayFrame(rect);
        long jA = Mf3.a(rect.right - rect.left, rect.bottom - rect.top);
        C5498kQ1 c5498kQ1 = new C5498kQ1();
        c5498kQ1.O = 0L;
        this.n0.c(this, FI1.R, new GJ1(c5498kQ1, this, c2765aC0, jA, c3568dC0M0getPopupContentSizebOM6tXw.a));
        WindowManager.LayoutParams layoutParams = this.f0;
        long j = c5498kQ1.O;
        layoutParams.x = (int) (j >> 32);
        layoutParams.y = (int) (j & 4294967295L);
        this.a0.getClass();
        uf0.t(this, (int) (jA >> 32), (int) (jA & 4294967295L));
        this.e0.updateViewLayout(this, layoutParams);
    }

    @Override // defpackage.L, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n0.d();
        if (!this.a0.c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.o0 == null) {
            this.o0 = AbstractC5556ke.a(this.W);
        }
        AbstractC5556ke.b(this, this.o0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C3701dh2 c3701dh2 = this.n0;
        O2 o2 = c3701dh2.g;
        if (o2 != null) {
            o2.f();
        }
        c3701dh2.b();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC5556ke.c(this, this.o0);
        }
        this.o0 = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a0.d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.W;
            if (interfaceC0035Ai0 != null) {
                interfaceC0035Ai0.a();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        InterfaceC0035Ai0 interfaceC0035Ai1 = this.W;
        if (interfaceC0035Ai1 != null) {
            interfaceC0035Ai1.a();
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }

    public final void setParentLayoutDirection(EnumC8144uI0 enumC8144uI0) {
        this.h0 = enumC8144uI0;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m1setPopupContentSizefhxjrPA(C3568dC0 c3568dC0) {
        this.i0.setValue(c3568dC0);
    }

    public final void setPositionProvider(JJ1 jj1) {
        this.g0 = jj1;
    }

    public final void setTestTag(String str) {
        this.b0 = str;
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import defpackage.AbstractC4717hV2;
import defpackage.AbstractC8158uL2;
import defpackage.AbstractC8694wL2;
import defpackage.C3913eV2;
import defpackage.C4181fV2;
import defpackage.C4449gV2;
import defpackage.C5928m2;
import defpackage.C6405no;
import defpackage.C6591oV2;
import defpackage.C6732p2;
import defpackage.C7127qV2;
import defpackage.EL2;
import defpackage.InterfaceC2848aX;
import defpackage.InterfaceC2923an1;
import defpackage.InterfaceC3191bn1;
import defpackage.InterfaceC6464o2;
import defpackage.LC2;
import defpackage.RunnableC6196n2;
import defpackage.Va3;
import defpackage.YA0;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC2923an1, InterfaceC3191bn1 {
    public static final int[] p0 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public int O;
    public ContentFrameLayout P;
    public ActionBarContainer Q;
    public InterfaceC2848aX R;
    public Drawable S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public int b0;
    public final Rect c0;
    public final Rect d0;
    public final Rect e0;
    public C7127qV2 f0;
    public C7127qV2 g0;
    public C7127qV2 h0;
    public C7127qV2 i0;
    public OverScroller j0;
    public ViewPropertyAnimator k0;
    public final C5928m2 l0;
    public final RunnableC6196n2 m0;
    public final RunnableC6196n2 n0;
    public final C6405no o0;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c0 = new Rect();
        this.d0 = new Rect();
        this.e0 = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        C7127qV2 c7127qV2 = C7127qV2.b;
        this.f0 = c7127qV2;
        this.g0 = c7127qV2;
        this.h0 = c7127qV2;
        this.i0 = c7127qV2;
        this.l0 = new C5928m2(this);
        this.m0 = new RunnableC6196n2(this, 0);
        this.n0 = new RunnableC6196n2(this, 1);
        e(context);
        this.o0 = new C6405no();
    }

    public static boolean c(View view, Rect rect, boolean z) {
        boolean z2;
        C6732p2 c6732p2 = (C6732p2) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) c6732p2).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) c6732p2).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) c6732p2).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) c6732p2).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) c6732p2).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c6732p2).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) c6732p2).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) c6732p2).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // defpackage.InterfaceC2923an1
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.InterfaceC2923an1
    public final void b(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C6732p2;
    }

    public final void d() {
        removeCallbacks(this.m0);
        removeCallbacks(this.n0);
        ViewPropertyAnimator viewPropertyAnimator = this.k0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.S == null || this.T) {
            return;
        }
        if (this.Q.getVisibility() == 0) {
            translationY = (int) (this.Q.getTranslationY() + this.Q.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.S.setBounds(0, translationY, getWidth(), this.S.getIntrinsicHeight() + translationY);
        this.S.draw(canvas);
    }

    public final void e(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0);
        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.S = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.T = context.getApplicationInfo().targetSdkVersion < 19;
        this.j0 = new OverScroller(context);
    }

    @Override // defpackage.InterfaceC3191bn1
    public final void f(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        g(view, i, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.InterfaceC2923an1
    public final void g(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C6732p2(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C6732p2(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.Q;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C6405no c6405no = this.o0;
        return c6405no.b | c6405no.a;
    }

    public CharSequence getTitle() {
        j();
        return ((LC2) this.R).a.getTitle();
    }

    @Override // defpackage.InterfaceC2923an1
    public final void h(int i, int i2, int i3, int[] iArr) {
    }

    @Override // defpackage.InterfaceC2923an1
    public final boolean i(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    public final void j() {
        InterfaceC2848aX wrapper;
        if (this.P == null) {
            this.P = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.Q = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC2848aX) {
                wrapper = (InterfaceC2848aX) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.R = wrapper;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        j();
        C7127qV2 c7127qV2C = C7127qV2.c(this, windowInsets);
        C6591oV2 c6591oV2 = c7127qV2C.a;
        boolean zC = c(this.Q, new Rect(c6591oV2.k().a, c6591oV2.k().b, c6591oV2.k().c, c6591oV2.k().d), false);
        Field field = EL2.a;
        Rect rect = this.c0;
        AbstractC8694wL2.b(this, c7127qV2C, rect);
        C7127qV2 c7127qV2M = c6591oV2.m(rect.left, rect.top, rect.right, rect.bottom);
        this.f0 = c7127qV2M;
        boolean z = true;
        if (!this.g0.equals(c7127qV2M)) {
            this.g0 = this.f0;
            zC = true;
        }
        Rect rect2 = this.d0;
        if (rect2.equals(rect)) {
            z = zC;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return c6591oV2.a().a.c().a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        e(getContext());
        Field field = EL2.a;
        AbstractC8158uL2.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C6732p2 c6732p2 = (C6732p2) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c6732p2).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c6732p2).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        AbstractC4717hV2 c4181fV2;
        j();
        measureChildWithMargins(this.Q, i, 0, i2, 0);
        C6732p2 c6732p2 = (C6732p2) this.Q.getLayoutParams();
        int iMax = Math.max(0, this.Q.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c6732p2).leftMargin + ((ViewGroup.MarginLayoutParams) c6732p2).rightMargin);
        int iMax2 = Math.max(0, this.Q.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c6732p2).topMargin + ((ViewGroup.MarginLayoutParams) c6732p2).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.Q.getMeasuredState());
        Field field = EL2.a;
        boolean z = (getWindowSystemUiVisibility() & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0;
        if (z) {
            measuredHeight = this.O;
            if (this.V && this.Q.getTabContainer() != null) {
                measuredHeight += this.O;
            }
        } else {
            measuredHeight = this.Q.getVisibility() != 8 ? this.Q.getMeasuredHeight() : 0;
        }
        Rect rect = this.c0;
        Rect rect2 = this.e0;
        rect2.set(rect);
        C7127qV2 c7127qV2 = this.f0;
        this.h0 = c7127qV2;
        if (this.U || z) {
            YA0 ya0B = YA0.b(c7127qV2.a.k().a, this.h0.a.k().b + measuredHeight, this.h0.a.k().c, this.h0.a.k().d);
            C7127qV2 c7127qV3 = this.h0;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                c4181fV2 = new C4449gV2(c7127qV3);
            } else {
                c4181fV2 = i3 >= 29 ? new C4181fV2(c7127qV3) : new C3913eV2(c7127qV3);
            }
            c4181fV2.g(ya0B);
            this.h0 = c4181fV2.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.h0 = c7127qV2.a.m(0, measuredHeight, 0, 0);
        }
        c(this.P, rect2, true);
        if (!this.i0.equals(this.h0)) {
            C7127qV2 c7127qV4 = this.h0;
            this.i0 = c7127qV4;
            ContentFrameLayout contentFrameLayout = this.P;
            WindowInsets windowInsetsB = c7127qV4.b();
            if (windowInsetsB != null) {
                WindowInsets windowInsetsA = AbstractC8158uL2.a(contentFrameLayout, windowInsetsB);
                if (!windowInsetsA.equals(windowInsetsB)) {
                    C7127qV2.c(contentFrameLayout, windowInsetsA);
                }
            }
        }
        measureChildWithMargins(this.P, i, 0, i2, 0);
        C6732p2 c6732p3 = (C6732p2) this.P.getLayoutParams();
        int iMax3 = Math.max(iMax, this.P.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c6732p3).leftMargin + ((ViewGroup.MarginLayoutParams) c6732p3).rightMargin);
        int iMax4 = Math.max(iMax2, this.P.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c6732p3).topMargin + ((ViewGroup.MarginLayoutParams) c6732p3).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.P.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.W || !z) {
            return false;
        }
        this.j0.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Reader.READ_DONE);
        if (this.j0.getFinalY() > this.Q.getHeight()) {
            d();
            this.n0.run();
        } else {
            d();
            this.m0.run();
        }
        this.a0 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.b0 + i2;
        this.b0 = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.o0.a = i;
        this.b0 = getActionBarHideOffset();
        d();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.Q.getVisibility() != 0) {
            return false;
        }
        return this.W;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.W || this.a0) {
            return;
        }
        if (this.b0 <= this.Q.getHeight()) {
            d();
            postDelayed(this.m0, 600L);
        } else {
            d();
            postDelayed(this.n0, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setActionBarHideOffset(int i) {
        d();
        this.Q.setTranslationY(-Math.max(0, Math.min(i, this.Q.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC6464o2 interfaceC6464o2) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.V = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.W) {
            this.W = z;
            if (z) {
                return;
            }
            d();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        j();
        LC2 lc2 = (LC2) this.R;
        lc2.d = i != 0 ? Va3.c(lc2.a.getContext(), i) : null;
        lc2.c();
    }

    public void setLogo(int i) {
        j();
        LC2 lc2 = (LC2) this.R;
        lc2.e = i != 0 ? Va3.c(lc2.a.getContext(), i) : null;
        lc2.c();
    }

    public void setOverlayMode(boolean z) {
        this.U = z;
        this.T = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((LC2) this.R).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        LC2 lc2 = (LC2) this.R;
        if (lc2.g) {
            return;
        }
        lc2.h = charSequence;
        if ((lc2.b & 8) != 0) {
            Toolbar toolbar = lc2.a;
            toolbar.setTitle(charSequence);
            if (lc2.g) {
                EL2.e(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C6732p2(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        LC2 lc2 = (LC2) this.R;
        lc2.d = drawable;
        lc2.c();
    }
}

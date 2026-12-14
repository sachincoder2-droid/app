package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.google.crypto.tink.shaded.protobuf.Reader;
import defpackage.AbstractC2443Xm1;
import defpackage.AbstractC4681hM2;
import defpackage.AbstractC5743lK2;
import defpackage.AbstractC6011mK2;
import defpackage.AbstractC8618w40;
import defpackage.AbstractC8694wL2;
import defpackage.C2339Wm1;
import defpackage.C2651Zm1;
import defpackage.C2707a00;
import defpackage.C6279nK2;
import defpackage.C6405no;
import defpackage.EL2;
import defpackage.InterfaceC2547Ym1;
import defpackage.InterfaceC2923an1;
import defpackage.InterfaceC3191bn1;
import defpackage.LS1;
import defpackage.ML2;
import defpackage.N53;
import defpackage.TR;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC3191bn1 {
    public static final float s0 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final C2339Wm1 t0 = new C2339Wm1();
    public static final int[] u0 = {R.attr.fillViewport};
    public final float O;
    public long P;
    public final Rect Q;
    public final OverScroller R;
    public final EdgeEffect S;
    public final EdgeEffect T;
    public int U;
    public boolean V;
    public boolean W;
    public View a0;
    public boolean b0;
    public VelocityTracker c0;
    public boolean d0;
    public boolean e0;
    public final int f0;
    public final int g0;
    public final int h0;
    public int i0;
    public final int[] j0;
    public final int[] k0;
    public int l0;
    public int m0;
    public C2651Zm1 n0;
    public final C6405no o0;
    public final TR p0;
    public float q0;
    public final C2707a00 r0;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.getmaya.android.R.attr.nestedScrollViewStyle);
        this.Q = new Rect();
        this.V = true;
        this.W = false;
        this.a0 = null;
        this.b0 = false;
        this.e0 = true;
        this.i0 = -1;
        this.j0 = new int[2];
        this.k0 = new int[2];
        this.r0 = new C2707a00(getContext(), new LS1(this));
        int i = Build.VERSION.SDK_INT;
        this.S = i >= 31 ? AbstractC8618w40.a(context, attributeSet) : new EdgeEffect(context);
        this.T = i >= 31 ? AbstractC8618w40.a(context, attributeSet) : new EdgeEffect(context);
        this.O = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.R = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f0 = viewConfiguration.getScaledTouchSlop();
        this.g0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.h0 = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u0, com.getmaya.android.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.o0 = new C6405no();
        TR tr = new TR();
        tr.d = this;
        this.p0 = tr;
        setNestedScrollingEnabled(true);
        EL2.d(this, t0);
    }

    public static boolean k(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && k((View) parent, view2);
    }

    @Override // defpackage.InterfaceC2923an1
    public final void a(View view, View view2, int i, int i2) {
        C6405no c6405no = this.o0;
        if (i2 == 1) {
            c6405no.b = i;
        } else {
            c6405no.a = i;
        }
        u(2, i2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // defpackage.InterfaceC2923an1
    public final void b(View view, int i) {
        C6405no c6405no = this.o0;
        if (i == 1) {
            c6405no.b = 0;
        } else {
            c6405no.a = 0;
        }
        w(i);
    }

    public final boolean c(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !l(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            r(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.Q;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            r(d(rect), 0, 1, true);
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!l(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i;
        int scrollRange;
        int overScrollMode;
        if (this.R.isFinished()) {
            return;
        }
        this.R.computeScrollOffset();
        int currY = this.R.getCurrY();
        int i2 = currY - this.m0;
        int height = getHeight();
        EdgeEffect edgeEffect = this.T;
        EdgeEffect edgeEffect2 = this.S;
        if (i2 <= 0 || N53.b(edgeEffect2) == 0.0f) {
            if (i2 < 0 && N53.b(edgeEffect) != 0.0f) {
                float f = height;
                iRound = Math.round(N53.c(edgeEffect, (i2 * 4.0f) / f, 0.5f) * (f / 4.0f));
                if (iRound != i2) {
                    edgeEffect.finish();
                }
            }
            this.m0 = currY;
            iArr = this.k0;
            iArr[1] = 0;
            this.p0.g(0, i2, 1, iArr, null);
            i = i2 - iArr[1];
            scrollRange = getScrollRange();
            if (i != 0) {
                int scrollY = getScrollY();
                o(i, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i3 = i - scrollY2;
                iArr[1] = 0;
                this.p0.i(0, scrollY2, 0, i3, this.j0, 1, iArr);
                i = i3 - iArr[1];
            }
            if (i != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.R.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.R.getCurrVelocity());
                    }
                }
                this.R.abortAnimation();
                w(1);
            }
            if (this.R.isFinished()) {
                w(1);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(N53.c(edgeEffect2, ((-i2) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i2) {
            edgeEffect2.finish();
        }
        i2 -= iRound;
        this.m0 = currY;
        iArr = this.k0;
        iArr[1] = 0;
        this.p0.g(0, i2, 1, iArr, null);
        i = i2 - iArr[1];
        scrollRange = getScrollRange();
        if (i != 0) {
            int scrollY3 = getScrollY();
            o(i, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i4 = i - scrollY4;
            iArr[1] = 0;
            this.p0.i(0, scrollY4, 0, i4, this.j0, 1, iArr);
            i = i4 - iArr[1];
        }
        if (i != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i < 0) {
                    if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.R.getCurrVelocity());
                    }
                } else if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) this.R.getCurrVelocity());
                }
            } else if (i < 0) {
                if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) this.R.getCurrVelocity());
                }
            } else if (edgeEffect.isFinished()) {
                edgeEffect.onAbsorb((int) this.R.getCurrVelocity());
            }
            this.R.abortAnimation();
            w(1);
        }
        if (this.R.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            w(1);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    public final int d(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c9  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zJ;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        this.Q.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    zJ = false;
                } else {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        zJ = keyEvent.isAltPressed() ? j(33) : c(33);
                    } else if (keyCode != 20) {
                        if (keyCode == 62) {
                            p(keyEvent.isShiftPressed() ? 33 : 130);
                        } else if (keyCode == 92) {
                            zJ = j(33);
                        } else if (keyCode == 93) {
                            zJ = j(130);
                        } else if (keyCode == 122) {
                            p(33);
                        } else if (keyCode == 123) {
                            p(130);
                        }
                        zJ = false;
                    } else {
                        zJ = keyEvent.isAltPressed() ? j(130) : c(130);
                    }
                }
            } else if (isFocused() || keyEvent.getKeyCode() == 4) {
                zJ = false;
            } else {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) {
                    zJ = false;
                } else {
                    zJ = true;
                }
            }
        } else if (isFocused()) {
            zJ = false;
        } else {
            zJ = false;
        }
        return zJ;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.p0.e(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.p0.f(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.p0.g(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.p0.i(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.S;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (AbstractC2443Xm1.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (AbstractC2443Xm1.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.T;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (AbstractC2443Xm1.a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (AbstractC2443Xm1.a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    public final void e(int i) {
        if (getChildCount() > 0) {
            this.R.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Reader.READ_DONE, 0, 0);
            u(2, 1);
            this.m0 = getScrollY();
            postInvalidateOnAnimation();
        }
    }

    @Override // defpackage.InterfaceC3191bn1
    public final void f(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        m(i4, i5, iArr);
    }

    @Override // defpackage.InterfaceC2923an1
    public final void g(View view, int i, int i2, int i3, int i4, int i5) {
        m(i4, i5, null);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C6405no c6405no = this.o0;
        return c6405no.b | c6405no.a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.q0 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.q0 = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.q0;
    }

    @Override // defpackage.InterfaceC2923an1
    public final void h(int i, int i2, int i3, int[] iArr) {
        this.p0.g(i, i2, i3, iArr, null);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.p0.k(0) != null;
    }

    @Override // defpackage.InterfaceC2923an1
    public final boolean i(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.p0.a;
    }

    public final boolean j(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.Q;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return q(i, rect.top, rect.bottom);
    }

    public final boolean l(View view, int i, int i2) {
        Rect rect = this.Q;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i >= getScrollY() && rect.top - i <= getScrollY() + i2;
    }

    public final void m(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.p0.h(scrollY2, i - scrollY2, i2, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.i0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.U = (int) motionEvent.getY(i);
            this.i0 = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.c0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean o(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i5 = i3 + i;
        if (i2 <= 0 && i2 >= 0) {
            z = false;
        } else {
            i2 = 0;
            z = true;
        }
        if (i5 > i4) {
            z2 = true;
        } else if (i5 < 0) {
            i4 = 0;
            z2 = true;
        } else {
            i4 = i5;
            z2 = false;
        }
        if (z2 && this.p0.k(1) == null) {
            this.R.springBack(i2, i4, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i2, i4);
        return z || z2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = false;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d8  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        int i;
        int width;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        int dimensionPixelSize;
        char c;
        boolean z;
        VelocityTracker velocityTracker;
        float yVelocity;
        float f;
        long j;
        float fSqrt;
        int i2;
        int i3;
        if (motionEvent.getAction() != 8 || this.b0) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            i = 9;
            axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            axisValue = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            i = 26;
        } else {
            axisValue = 0.0f;
            i = 0;
            width = 0;
        }
        if (axisValue == 0.0f) {
            return false;
        }
        r(-((int) (getVerticalScrollFactorCompat() * axisValue)), width, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i == 0) {
            return true;
        }
        C2707a00 c2707a00 = this.r0;
        c2707a00.getClass();
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i4 = c2707a00.h;
        int[] iArr = c2707a00.j;
        if (i4 == source && c2707a00.i == deviceId && c2707a00.g == i) {
            c = 0;
            z = false;
        } else {
            c2707a00.c.getClass();
            Context context = c2707a00.a;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            int source2 = motionEvent.getSource();
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 34) {
                scaledMinimumFlingVelocity = ML2.b(viewConfiguration, deviceId2, i, source2);
            } else {
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device == null || device.getMotionRange(i, source2) == null) {
                    scaledMinimumFlingVelocity = Reader.READ_DONE;
                } else {
                    Resources resources = context.getResources();
                    int identifier = (source2 == 4194304 && i == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier == -1) {
                        scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                        scaledMinimumFlingVelocity = Reader.READ_DONE;
                    }
                }
            }
            iArr[0] = scaledMinimumFlingVelocity;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (i5 >= 34) {
                scaledMaximumFlingVelocity = ML2.a(viewConfiguration, deviceId3, i, source3);
            } else {
                InputDevice device2 = InputDevice.getDevice(deviceId3);
                int i6 = Integer.MIN_VALUE;
                if ((device2 == null || device2.getMotionRange(i, source3) == null) ? false : true) {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source3 == 4194304 && i == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier2 != -1) {
                        if (identifier2 != 0 && (dimensionPixelSize = resources2.getDimensionPixelSize(identifier2)) >= 0) {
                            i6 = dimensionPixelSize;
                        }
                        scaledMaximumFlingVelocity = i6;
                    } else {
                        scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                    }
                } else {
                    scaledMaximumFlingVelocity = i6;
                }
            }
            iArr[1] = scaledMaximumFlingVelocity;
            c2707a00.h = source;
            c2707a00.i = deviceId;
            c2707a00.g = i;
            c = 0;
            z = true;
        }
        if (iArr[c] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker2 = c2707a00.e;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                c2707a00.e = null;
            }
        } else {
            if (c2707a00.e == null) {
                c2707a00.e = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker3 = c2707a00.e;
            c2707a00.d.getClass();
            Map map = AbstractC6011mK2.a;
            velocityTracker3.addMovement(motionEvent);
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map map2 = AbstractC6011mK2.a;
                if (!map2.containsKey(velocityTracker3)) {
                    map2.put(velocityTracker3, new C6279nK2());
                }
                C6279nK2 c6279nK2 = (C6279nK2) map2.get(velocityTracker3);
                c6279nK2.getClass();
                long eventTime = motionEvent.getEventTime();
                int i7 = c6279nK2.d;
                long[] jArr = c6279nK2.b;
                if (i7 != 0 && eventTime - jArr[c6279nK2.e] > 40) {
                    c6279nK2.d = 0;
                    c6279nK2.c = 0.0f;
                }
                int i8 = (c6279nK2.e + 1) % 20;
                c6279nK2.e = i8;
                int i9 = c6279nK2.d;
                if (i9 != 20) {
                    c6279nK2.d = i9 + 1;
                }
                c6279nK2.a[i8] = motionEvent.getAxisValue(26);
                jArr[c6279nK2.e] = eventTime;
            }
            velocityTracker3.computeCurrentVelocity(1000, Float.MAX_VALUE);
            C6279nK2 c6279nK3 = (C6279nK2) AbstractC6011mK2.a.get(velocityTracker3);
            if (c6279nK3 != null) {
                int i10 = c6279nK3.d;
                if (i10 < 2) {
                    velocityTracker = velocityTracker3;
                    i2 = 1000;
                    fSqrt = 0.0f;
                } else {
                    int i11 = c6279nK3.e;
                    int i12 = ((i11 + 20) - (i10 - 1)) % 20;
                    long[] jArr2 = c6279nK3.b;
                    long j2 = jArr2[i11];
                    while (true) {
                        j = jArr2[i12];
                        if (j2 - j <= 100) {
                            break;
                        }
                        c6279nK3.d--;
                        i12 = (i12 + 1) % 20;
                    }
                    int i13 = c6279nK3.d;
                    if (i13 < 2) {
                        velocityTracker = velocityTracker3;
                        i2 = 1000;
                        fSqrt = 0.0f;
                    } else {
                        float[] fArr = c6279nK3.a;
                        if (i13 == 2) {
                            int i14 = (i12 + 1) % 20;
                            long j3 = jArr2[i14];
                            if (j == j3) {
                                velocityTracker = velocityTracker3;
                                i2 = 1000;
                                fSqrt = 0.0f;
                            } else {
                                velocityTracker = velocityTracker3;
                                i2 = 1000;
                                fSqrt = fArr[i14] / (j3 - j);
                            }
                        } else {
                            float f2 = 0.0f;
                            int i15 = 0;
                            int i16 = 0;
                            while (true) {
                                if (i15 >= c6279nK3.d - 1) {
                                    break;
                                }
                                int i17 = i15 + i12;
                                long j4 = jArr2[i17 % 20];
                                int i18 = (i17 + 1) % 20;
                                if (jArr2[i18] == j4) {
                                    i3 = 1;
                                } else {
                                    i16++;
                                    float fSqrt2 = (f2 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f2) * 2.0f));
                                    float f3 = fArr[i18] / (jArr2[i18] - j4);
                                    float fAbs = (Math.abs(f3) * (f3 - fSqrt2)) + f2;
                                    i3 = 1;
                                    if (i16 == 1) {
                                        fAbs *= 0.5f;
                                    }
                                    f2 = fAbs;
                                }
                                i15 += i3;
                                velocityTracker3 = velocityTracker3;
                            }
                            velocityTracker = velocityTracker3;
                            fSqrt = ((float) Math.sqrt(Math.abs(f2) * 2.0f)) * (f2 < 0.0f ? -1.0f : 1.0f);
                            i2 = 1000;
                        }
                    }
                }
                float f4 = fSqrt * i2;
                c6279nK3.c = f4;
                if (f4 < (-Math.abs(Float.MAX_VALUE))) {
                    c6279nK3.c = -Math.abs(Float.MAX_VALUE);
                } else if (c6279nK3.c > Math.abs(Float.MAX_VALUE)) {
                    c6279nK3.c = Math.abs(Float.MAX_VALUE);
                }
            } else {
                velocityTracker = velocityTracker3;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                yVelocity = AbstractC5743lK2.a(velocityTracker, i);
            } else {
                VelocityTracker velocityTracker4 = velocityTracker;
                if (i == 0) {
                    yVelocity = velocityTracker4.getXVelocity();
                } else if (i == 1) {
                    yVelocity = velocityTracker4.getYVelocity();
                } else {
                    C6279nK2 c6279nK4 = (C6279nK2) AbstractC6011mK2.a.get(velocityTracker4);
                    yVelocity = (c6279nK4 == null || i != 26) ? 0.0f : c6279nK4.c;
                }
            }
            LS1 ls1 = c2707a00.b;
            float f5 = yVelocity * (-((NestedScrollView) ls1.O).getVerticalScrollFactorCompat());
            float fSignum = Math.signum(f5);
            NestedScrollView nestedScrollView = (NestedScrollView) ls1.O;
            if (z || (fSignum != Math.signum(c2707a00.f) && fSignum != 0.0f)) {
                nestedScrollView.R.abortAnimation();
            }
            if (Math.abs(f5) >= iArr[0]) {
                int i19 = iArr[1];
                float fMax = Math.max(-i19, Math.min(f5, i19));
                if (fMax == 0.0f) {
                    f = 0.0f;
                } else {
                    nestedScrollView.R.abortAnimation();
                    nestedScrollView.e((int) fMax);
                    f = fMax;
                }
                c2707a00.f = f;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:70:0x0115  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int iFindPointerIndex;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.b0) {
            return true;
        }
        int i = action & 255;
        if (i == 0) {
            int y = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y < childAt.getTop() - scrollY || y >= childAt.getBottom() - scrollY || x < childAt.getLeft() || x >= childAt.getRight()) {
                    if (!v(motionEvent) && this.R.isFinished()) {
                        z = false;
                    }
                    this.b0 = z;
                    velocityTracker = this.c0;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.c0 = null;
                    }
                } else {
                    this.U = y;
                    this.i0 = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.c0;
                    if (velocityTracker3 == null) {
                        this.c0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.c0.addMovement(motionEvent);
                    this.R.computeScrollOffset();
                    if (!v(motionEvent) && this.R.isFinished()) {
                        z = false;
                    }
                    this.b0 = z;
                    u(2, 0);
                }
            } else {
                if (!v(motionEvent)) {
                    z = false;
                }
                this.b0 = z;
                velocityTracker = this.c0;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.c0 = null;
                }
            }
        } else if (i == 1) {
            this.b0 = false;
            this.i0 = -1;
            velocityTracker2 = this.c0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.c0 = null;
            }
            if (this.R.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            w(0);
        } else if (i == 2) {
            int i2 = this.i0;
            if (i2 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i2)) != -1) {
                int y2 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y2 - this.U) > this.f0 && (2 & getNestedScrollAxes()) == 0) {
                    this.b0 = true;
                    this.U = y2;
                    if (this.c0 == null) {
                        this.c0 = VelocityTracker.obtain();
                    }
                    this.c0.addMovement(motionEvent);
                    this.l0 = 0;
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
        } else if (i == 3) {
            this.b0 = false;
            this.i0 = -1;
            velocityTracker2 = this.c0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.c0 = null;
            }
            if (this.R.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            w(0);
        } else if (i == 6) {
            n(motionEvent);
        }
        return this.b0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.V = false;
        View view = this.a0;
        if (view != null && k(view, this)) {
            View view2 = this.a0;
            Rect rect = this.Q;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iD = d(rect);
            if (iD != 0) {
                scrollBy(0, iD);
            }
        }
        this.a0 = null;
        if (!this.W) {
            if (this.n0 != null) {
                scrollTo(getScrollX(), this.n0.O);
                this.n0 = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i5 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i5 != scrollY) {
                scrollTo(getScrollX(), i5);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.W = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.d0 && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        e((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.p0.f(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        this.p0.g(i, i2, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        a(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || (true ^ l(viewFindNextFocus, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2651Zm1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2651Zm1 c2651Zm1 = (C2651Zm1) parcelable;
        super.onRestoreInstanceState(c2651Zm1.getSuperState());
        this.n0 = c2651Zm1;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C2651Zm1 c2651Zm1 = new C2651Zm1(super.onSaveInstanceState());
        c2651Zm1.O = getScrollY();
        return c2651Zm1;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !l(viewFindFocus, 0, i4)) {
            return;
        }
        Rect rect = this.Q;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iD = d(rect);
        if (iD != 0) {
            if (this.e0) {
                t(0, iD, false);
            } else {
                scrollBy(0, iD);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return i(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.c0 == null) {
            this.c0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.l0 = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.l0);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.T;
            EdgeEffect edgeEffect2 = this.S;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.c0;
                velocityTracker.computeCurrentVelocity(1000, this.h0);
                int yVelocity = (int) velocityTracker.getYVelocity(this.i0);
                if (Math.abs(yVelocity) >= this.g0) {
                    if (N53.b(edgeEffect2) != 0.0f) {
                        if (s(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            e(-yVelocity);
                        }
                    } else if (N53.b(edgeEffect) != 0.0f) {
                        int i = -yVelocity;
                        if (s(edgeEffect, i)) {
                            edgeEffect.onAbsorb(i);
                        } else {
                            e(i);
                        }
                    } else {
                        int i2 = -yVelocity;
                        float f2 = i2;
                        if (!this.p0.f(0.0f, f2)) {
                            dispatchNestedFling(0.0f, f2, true);
                            e(i2);
                        }
                    }
                } else if (this.R.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.i0 = -1;
                this.b0 = false;
                VelocityTracker velocityTracker2 = this.c0;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.c0 = null;
                }
                w(0);
                this.S.onRelease();
                this.T.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.i0);
                if (iFindPointerIndex != -1) {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i3 = this.U - y;
                    float x = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i3 / getHeight();
                    if (N53.b(edgeEffect2) != 0.0f) {
                        float f3 = -N53.c(edgeEffect2, -height, x);
                        if (N53.b(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                        f = f3;
                    } else if (N53.b(edgeEffect) != 0.0f) {
                        float fC = N53.c(edgeEffect, height, 1.0f - x);
                        if (N53.b(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                        f = fC;
                    }
                    int iRound = Math.round(f * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    int i4 = i3 - iRound;
                    if (!this.b0 && Math.abs(i4) > this.f0) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.b0 = true;
                        i4 = i4 > 0 ? i4 - this.f0 : i4 + this.f0;
                    }
                    if (this.b0) {
                        int iR = r(i4, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.U = y - iR;
                        this.l0 += iR;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.b0 && getChildCount() > 0 && this.R.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.i0 = -1;
                this.b0 = false;
                VelocityTracker velocityTracker3 = this.c0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.c0 = null;
                }
                w(0);
                this.S.onRelease();
                this.T.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.U = (int) motionEvent.getY(actionIndex);
                this.i0 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                n(motionEvent);
                this.U = (int) motionEvent.getY(motionEvent.findPointerIndex(this.i0));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.b0 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.R.isFinished()) {
                this.R.abortAnimation();
                w(1);
            }
            int y2 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.U = y2;
            this.i0 = pointerId;
            u(2, 0);
        }
        VelocityTracker velocityTracker4 = this.c0;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final void p(int i) {
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.Q;
        if (z) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i2 = rect.top;
        int i3 = height + i2;
        rect.bottom = i3;
        q(i, i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean q(int i, int i2, int i3) {
        boolean z;
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z2 = i == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = focusables.get(i5);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i2 < bottom && top < i3) {
                boolean z4 = i2 < top && bottom < i3;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = (z2 && top < view.getTop()) || (!z2 && bottom > view.getBottom());
                    if (z3) {
                        if (z4 && z5) {
                            view = view2;
                        }
                    } else if (z4) {
                        view = view2;
                        z3 = true;
                    } else if (z5) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i2 < scrollY || i3 > i4) {
            r(z2 ? i2 - scrollY : i3 - i4, 0, 1, true);
            z = true;
        } else {
            z = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i);
        }
        return z;
    }

    public final int r(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        boolean z2;
        VelocityTracker velocityTracker;
        if (i3 == 1) {
            u(2, i3);
        }
        boolean zG = this.p0.g(0, i, i3, this.k0, this.j0);
        int[] iArr = this.k0;
        int[] iArr2 = this.j0;
        if (zG) {
            i4 = i - iArr[1];
            i5 = iArr2[1];
        } else {
            i4 = i;
            i5 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z3 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z;
        boolean z4 = o(i4, 0, scrollY, scrollRange) && this.p0.k(i3) == null;
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        this.p0.i(0, scrollY2, 0, i4 - scrollY2, this.j0, i3, iArr);
        int i6 = i5 + iArr2[1];
        int i7 = i4 - iArr[1];
        int i8 = scrollY + i7;
        EdgeEffect edgeEffect = this.T;
        EdgeEffect edgeEffect2 = this.S;
        if (i8 < 0) {
            if (z3) {
                N53.c(edgeEffect2, (-i7) / getHeight(), i2 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i8 > scrollRange && z3) {
            N53.c(edgeEffect, i7 / getHeight(), 1.0f - (i2 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z2 = z4;
        } else {
            postInvalidateOnAnimation();
            z2 = false;
        }
        if (z2 && i3 == 0 && (velocityTracker = this.c0) != null) {
            velocityTracker.clear();
        }
        if (i3 == 1) {
            w(i3);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i6;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.V) {
            this.a0 = view2;
        } else {
            Rect rect = this.Q;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iD = d(rect);
            if (iD != 0) {
                scrollBy(0, iD);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iD = d(rect);
        boolean z2 = iD != 0;
        if (z2) {
            if (z) {
                scrollBy(0, iD);
            } else {
                t(0, iD, false);
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.c0) != null) {
            velocityTracker.recycle();
            this.c0 = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.V = true;
        super.requestLayout();
    }

    public final boolean s(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float fB = N53.b(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.O * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d = s0;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f))) < fB;
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i < 0) {
                i = 0;
            } else if (width + i > width2) {
                i = width2 - width;
            }
            if (height >= height2 || i2 < 0) {
                i2 = 0;
            } else if (height + i2 > height2) {
                i2 = height2 - height;
            }
            if (i == getScrollX() && i2 == getScrollY()) {
                return;
            }
            super.scrollTo(i, i2);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.d0) {
            this.d0 = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        TR tr = this.p0;
        if (tr.a) {
            Field field = EL2.a;
            AbstractC8694wL2.z((View) tr.d);
        }
        tr.a = z;
    }

    public void setOnScrollChangeListener(InterfaceC2547Ym1 interfaceC2547Ym1) {
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.e0 = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return u(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        w(0);
    }

    public final void t(int i, int i2, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.P > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.R.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z) {
                u(2, 1);
            } else {
                w(1);
            }
            this.m0 = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.R.isFinished()) {
                this.R.abortAnimation();
                w(1);
            }
            scrollBy(i, i2);
        }
        this.P = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean u(int i, int i2) {
        boolean zF;
        TR tr = this.p0;
        if (!(tr.k(i2) != null)) {
            if (!tr.a) {
                return false;
            }
            View view = (View) tr.d;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z = parent instanceof InterfaceC2923an1;
                if (z) {
                    zF = ((InterfaceC2923an1) parent).i(view2, view, i, i2);
                } else if (i2 == 0) {
                    try {
                        zF = AbstractC4681hM2.f(parent, view2, view, i);
                    } catch (AbstractMethodError unused) {
                        Objects.toString(parent);
                        zF = false;
                    }
                } else {
                    zF = false;
                }
                if (zF) {
                    if (i2 == 0) {
                        tr.b = parent;
                    } else if (i2 == 1) {
                        tr.c = parent;
                    }
                    if (z) {
                        ((InterfaceC2923an1) parent).a(view2, view, i, i2);
                    } else if (i2 == 0) {
                        try {
                            AbstractC4681hM2.e(parent, view2, view, i);
                        } catch (AbstractMethodError unused2) {
                            Objects.toString(parent);
                        }
                    }
                } else {
                    if (parent instanceof View) {
                        view2 = parent;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.S;
        if (N53.b(edgeEffect) != 0.0f) {
            N53.c(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.T;
        if (N53.b(edgeEffect2) == 0.0f) {
            return z;
        }
        N53.c(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void w(int i) {
        TR tr = this.p0;
        ViewParent viewParentK = tr.k(i);
        if (viewParentK != null) {
            boolean z = viewParentK instanceof InterfaceC2923an1;
            View view = (View) tr.d;
            if (z) {
                ((InterfaceC2923an1) viewParentK).b(view, i);
            } else if (i == 0) {
                try {
                    AbstractC4681hM2.g(viewParentK, view);
                } catch (AbstractMethodError unused) {
                    Objects.toString(viewParentK);
                }
            }
            if (i == 0) {
                tr.b = null;
            } else {
                if (i != 1) {
                    return;
                }
                tr.c = null;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;

/* JADX INFO: renamed from: Uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2089Uc extends ViewGroup {
    public final HashMap O;
    public final HashMap P;

    public C2089Uc(Context context) {
        super(context);
        setClipChildren(false);
        this.O = new HashMap();
        this.P = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<AbstractC1465Oc, HI0> getHolderToLayoutNode() {
        return this.O;
    }

    public final HashMap<HI0, AbstractC1465Oc> getLayoutNodeToHolder() {
        return this.P;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (AbstractC1465Oc abstractC1465Oc : this.O.keySet()) {
            abstractC1465Oc.layout(abstractC1465Oc.getLeft(), abstractC1465Oc.getTop(), abstractC1465Oc.getRight(), abstractC1465Oc.getBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (!(View.MeasureSpec.getMode(i) == 1073741824)) {
            Cf3.c("widthMeasureSpec should be EXACTLY");
            throw null;
        }
        if (!(View.MeasureSpec.getMode(i2) == 1073741824)) {
            Cf3.c("heightMeasureSpec should be EXACTLY");
            throw null;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        for (AbstractC1465Oc abstractC1465Oc : this.O.keySet()) {
            int i4 = abstractC1465Oc.i0;
            if (i4 != Integer.MIN_VALUE && (i3 = abstractC1465Oc.j0) != Integer.MIN_VALUE) {
                abstractC1465Oc.measure(i4, i3);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            HI0 hi0 = (HI0) this.O.get(childAt);
            if (childAt.isLayoutRequested() && hi0 != null) {
                HI0.U(hi0, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}

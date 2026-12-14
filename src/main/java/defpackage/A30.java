package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.getmaya.android.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class A30 extends ListView {
    public final Rect O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public C9149y30 U;
    public boolean V;
    public final boolean W;
    public boolean a0;
    public ViewOnTouchListenerC6829pO0 b0;
    public RunnableC5804la c0;

    public A30(Context context, boolean z) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.O = new Rect();
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.W = z;
        setCacheColorHint(0);
    }

    public final int a(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i3 = 0;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = adapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = adapter.getView(i4, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i5 = layoutParams.height;
            view.measure(i, i5 > 0 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i4 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i2) {
                return i2;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0149  */
    /* JADX WARN: Code duplicated, block: B:84:0x015f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0164  */
    /* JADX WARN: Code duplicated, block: B:88:0x0168  */
    /* JADX WARN: Code duplicated, block: B:90:0x0179  */
    /* JADX WARN: Code duplicated, block: B:92:0x017d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0181  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final boolean b(MotionEvent motionEvent, int i) {
        boolean z;
        boolean zA;
        View childAt;
        View childAt2;
        ViewOnTouchListenerC6829pO0 viewOnTouchListenerC6829pO0;
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z = true;
            } else if (actionMasked != 3) {
                z = true;
            } else {
                z = false;
            }
            if (z || z2) {
                this.a0 = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.T - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z) {
                if (this.b0 == null) {
                    this.b0 = new ViewOnTouchListenerC6829pO0(this);
                }
                ViewOnTouchListenerC6829pO0 viewOnTouchListenerC6829pO1 = this.b0;
                boolean z3 = viewOnTouchListenerC6829pO1.d0;
                viewOnTouchListenerC6829pO1.d0 = true;
                viewOnTouchListenerC6829pO1.onTouch(this, motionEvent);
            } else {
                viewOnTouchListenerC6829pO0 = this.b0;
                if (viewOnTouchListenerC6829pO0 != null) {
                    if (viewOnTouchListenerC6829pO0.d0) {
                        viewOnTouchListenerC6829pO0.d();
                    }
                    viewOnTouchListenerC6829pO0.d0 = false;
                }
            }
            return z;
        }
        z = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            z = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y);
            if (iPointToPosition == -1) {
                z2 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f = x;
                float f2 = y;
                this.a0 = true;
                AbstractC8345v30.a(this, f, f2);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i2 = this.T;
                if (i2 != -1 && (childAt = getChildAt(i2 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.T = iPointToPosition;
                AbstractC8345v30.a(childAt3, f - childAt3.getLeft(), f2 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z4 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z4) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.O;
                rect.set(left, top, right, bottom);
                rect.left -= this.P;
                rect.top -= this.Q;
                rect.right += this.R;
                rect.bottom += this.S;
                if (AbstractC2677Zt.a()) {
                    zA = AbstractC8881x30.a(this);
                } else {
                    Field field = AbstractC9417z30.a;
                    if (field != null) {
                        try {
                            zA = field.getBoolean(this);
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                            zA = false;
                        }
                    } else {
                        zA = false;
                    }
                }
                if (childAt3.isEnabled() != zA) {
                    boolean z5 = !zA;
                    if (AbstractC2677Zt.a()) {
                        AbstractC8881x30.b(this, z5);
                    } else {
                        Field field2 = AbstractC9417z30.a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z5));
                            } catch (IllegalAccessException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z4) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    AbstractC4328g30.e(selector, fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    AbstractC4328g30.e(selector2, f, f2);
                }
                C9149y30 c9149y30 = this.U;
                if (c9149y30 != null) {
                    c9149y30.P = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z = true;
                z2 = false;
            }
        }
        if (z) {
            this.a0 = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.T - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.a0 = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.T - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z) {
            if (this.b0 == null) {
                this.b0 = new ViewOnTouchListenerC6829pO0(this);
            }
            ViewOnTouchListenerC6829pO0 viewOnTouchListenerC6829pO2 = this.b0;
            boolean z6 = viewOnTouchListenerC6829pO2.d0;
            viewOnTouchListenerC6829pO2.d0 = true;
            viewOnTouchListenerC6829pO2.onTouch(this, motionEvent);
        } else {
            viewOnTouchListenerC6829pO0 = this.b0;
            if (viewOnTouchListenerC6829pO0 != null) {
                if (viewOnTouchListenerC6829pO0.d0) {
                    viewOnTouchListenerC6829pO0.d();
                }
                viewOnTouchListenerC6829pO0.d0 = false;
            }
        }
        return z;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.O;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.c0 != null) {
            return;
        }
        super.drawableStateChanged();
        C9149y30 c9149y30 = this.U;
        if (c9149y30 != null) {
            c9149y30.P = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.a0 && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.W || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.W || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.W || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.W && this.V) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.c0 = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.c0 == null) {
            RunnableC5804la runnableC5804la = new RunnableC5804la(this, 3);
            this.c0 = runnableC5804la;
            post(runnableC5804la);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i < 30 || !AbstractC8613w30.d) {
                        setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                    } else {
                        try {
                            AbstractC8613w30.a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                            AbstractC8613w30.b.invoke(this, Integer.valueOf(iPointToPosition));
                            AbstractC8613w30.c.invoke(this, Integer.valueOf(iPointToPosition));
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                        } catch (InvocationTargetException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.a0 && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.T = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC5804la runnableC5804la = this.c0;
        if (runnableC5804la != null) {
            A30 a30 = (A30) runnableC5804la.P;
            a30.c0 = null;
            a30.removeCallbacks(runnableC5804la);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.V = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C9149y30 c9149y30 = null;
        if (drawable != null) {
            C9149y30 c9149y31 = new C9149y30();
            Drawable drawable2 = c9149y31.O;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c9149y31.O = drawable;
            drawable.setCallback(c9149y31);
            c9149y31.P = true;
            c9149y30 = c9149y31;
        }
        this.U = c9149y30;
        super.setSelector(c9149y30);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.P = rect.left;
        this.Q = rect.top;
        this.R = rect.right;
        this.S = rect.bottom;
    }
}

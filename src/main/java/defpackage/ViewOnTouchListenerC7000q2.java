package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: renamed from: q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC7000q2 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float O;
    public final int P;
    public final int Q;
    public final View R;
    public RunnableC5840lh0 S;
    public RunnableC5840lh0 T;
    public boolean U;
    public int V;
    public final int[] W;
    public final /* synthetic */ int X;
    public final /* synthetic */ View Y;

    public ViewOnTouchListenerC7000q2(View view) {
        this.W = new int[2];
        this.R = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.O = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.P = tapTimeout;
        this.Q = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        RunnableC5840lh0 runnableC5840lh0 = this.T;
        View view = this.R;
        if (runnableC5840lh0 != null) {
            view.removeCallbacks(runnableC5840lh0);
        }
        RunnableC5840lh0 runnableC5840lh1 = this.S;
        if (runnableC5840lh1 != null) {
            view.removeCallbacks(runnableC5840lh1);
        }
    }

    public final AbstractC6099mf1 b() {
        C7535s2 c7535s2;
        switch (this.X) {
            case 0:
                AbstractC7267r2 abstractC7267r2 = ((ActionMenuItemView) this.Y).d0;
                if (abstractC7267r2 == null || (c7535s2 = ((C7803t2) abstractC7267r2).a.g0) == null) {
                    return null;
                }
                return c7535s2.a();
            default:
                C7535s2 c7535s3 = ((C8071u2) this.Y).R.f0;
                if (c7535s3 == null) {
                    return null;
                }
                return c7535s3.a();
        }
    }

    public final boolean c() {
        AbstractC6099mf1 abstractC6099mf1B;
        switch (this.X) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.Y;
                InterfaceC3690df1 interfaceC3690df1 = actionMenuItemView.b0;
                return interfaceC3690df1 != null && interfaceC3690df1.a(actionMenuItemView.V) && (abstractC6099mf1B = b()) != null && abstractC6099mf1B.k();
            default:
                ((C8071u2) this.Y).R.k();
                return true;
        }
    }

    public boolean d() {
        switch (this.X) {
            case 1:
                C8339v2 c8339v2 = ((C8071u2) this.Y).R;
                if (c8339v2.h0 != null) {
                    return false;
                }
                c8339v2.f();
                return true;
            default:
                return e();
        }
    }

    public final boolean e() {
        AbstractC6099mf1 abstractC6099mf1B = b();
        if (abstractC6099mf1B == null || !abstractC6099mf1B.k()) {
            return true;
        }
        abstractC6099mf1B.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        A30 a30;
        boolean z2 = this.U;
        View view2 = this.R;
        if (z2) {
            AbstractC6099mf1 abstractC6099mf1B = b();
            if (abstractC6099mf1B != null && abstractC6099mf1B.k() && (a30 = (A30) abstractC6099mf1B.f()) != null && a30.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.W;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                a30.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = a30.b(motionEventObtainNoHistory, this.V);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z3) {
                    z = true;
                } else if (d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.V = motionEvent.getPointerId(0);
                    if (this.S == null) {
                        this.S = new RunnableC5840lh0(this, 0);
                    }
                    view2.postDelayed(this.S, this.P);
                    if (this.T == null) {
                        this.T = new RunnableC5840lh0(this, 1);
                    }
                    view2.postDelayed(this.T, this.Q);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.V);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.O;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.U = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.U = false;
        this.V = -1;
        RunnableC5840lh0 runnableC5840lh0 = this.S;
        if (runnableC5840lh0 != null) {
            this.R.removeCallbacks(runnableC5840lh0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC7000q2(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.X = 0;
        this.Y = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC7000q2(C8071u2 c8071u2, View view) {
        this(view);
        this.X = 1;
        this.Y = c8071u2;
    }
}

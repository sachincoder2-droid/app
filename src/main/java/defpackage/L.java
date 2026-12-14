package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.getmaya.android.R;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class L extends ViewGroup {
    public WeakReference O;
    public IBinder P;
    public LW2 Q;
    public AbstractC8175uQ R;
    public C0761Hh2 S;
    public boolean T;
    public boolean U;
    public boolean V;

    public /* synthetic */ L(Context context) {
        this(context, null, 0);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(AbstractC8175uQ abstractC8175uQ) {
        if (this.R != abstractC8175uQ) {
            this.R = abstractC8175uQ;
            if (abstractC8175uQ != null) {
                this.O = null;
            }
            LW2 lw2 = this.Q;
            if (lw2 != null) {
                lw2.a();
                this.Q = null;
                if (isAttachedToWindow()) {
                    e();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.P != iBinder) {
            this.P = iBinder;
            this.O = null;
        }
    }

    public abstract void a(int i, C7639sQ c7639sQ);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void b() {
        if (this.U) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.R == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.".toString());
        }
        e();
    }

    public final void d() {
        LW2 lw2 = this.Q;
        if (lw2 != null) {
            lw2.a();
        }
        this.Q = null;
        requestLayout();
    }

    public final void e() {
        if (this.Q == null) {
            try {
                this.U = true;
                this.Q = OW2.a(this, h(), new JN(new K(this, 0), true, -656146368));
            } finally {
                this.U = false;
            }
        }
    }

    public void f(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void g(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    public final boolean getHasComposition() {
        return this.Q != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.T;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [uQ] */
    /* JADX WARN: Type inference failed for: r0v1, types: [uQ] */
    /* JADX WARN: Type inference failed for: r0v17, types: [HO1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [uQ] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v44 */
    public final AbstractC8175uQ h() {
        PU pu;
        C0322Dc c0322Dc;
        AbstractC8175uQ abstractC8175uQ;
        ?? B = this.R;
        if (B == 0) {
            B = FV2.b(this);
            if (B == 0) {
                ViewParent parent = getParent();
                B = B;
                while (B == 0 && (parent instanceof View)) {
                    AbstractC8175uQ abstractC8175uQB = FV2.b((View) parent);
                    parent = parent.getParent();
                    B = abstractC8175uQB;
                }
            }
            if (B != 0) {
                ?? r2 = (!(B instanceof HO1) || ((CO1) ((HO1) B).r.getValue()).compareTo(CO1.P) > 0) ? B : 0;
                if (r2 != 0) {
                    this.O = new WeakReference(r2);
                }
            } else {
                B = 0;
            }
            if (B == 0) {
                WeakReference weakReference = this.O;
                if (weakReference == null || (abstractC8175uQ = (AbstractC8175uQ) weakReference.get()) == null) {
                    B = 0;
                } else {
                    boolean z = abstractC8175uQ instanceof HO1;
                    B = abstractC8175uQ;
                    if (z) {
                        int iCompareTo = ((CO1) ((HO1) abstractC8175uQ).r.getValue()).compareTo(CO1.P);
                        B = abstractC8175uQ;
                        if (iCompareTo <= 0) {
                            B = 0;
                        }
                    }
                }
                if (B == 0) {
                    if (!isAttachedToWindow()) {
                        Cf3.d("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                        throw null;
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    AbstractC8175uQ abstractC8175uQB2 = FV2.b(view);
                    if (abstractC8175uQB2 == null) {
                        ((C8734wV2) AbstractC9270yV2.a.get()).getClass();
                        PU pu2 = O50.O;
                        C3208br2 c3208br2 = C0114Bc.Z;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            pu = (PU) C0114Bc.Z.getValue();
                        } else {
                            pu = (PU) C0114Bc.a0.get();
                            if (pu == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread".toString());
                            }
                        }
                        PU puH = pu.H(pu2);
                        InterfaceC6114mi1 interfaceC6114mi1 = (InterfaceC6114mi1) puH.N(C8289uq0.i0);
                        if (interfaceC6114mi1 != null) {
                            c0322Dc = new C0322Dc(interfaceC6114mi1);
                            C2881ae0 c2881ae0 = (C2881ae0) c0322Dc.Q;
                            synchronized (c2881ae0.b) {
                                c2881ae0.a = false;
                            }
                        } else {
                            c0322Dc = null;
                        }
                        C5766lQ1 c5766lQ1 = new C5766lQ1();
                        PU c7989ti1 = (InterfaceC7721si1) puH.N(C1799Rh1.Y);
                        if (c7989ti1 == null) {
                            c7989ti1 = new C7989ti1();
                            c5766lQ1.O = c7989ti1;
                        }
                        if (c0322Dc != null) {
                            pu2 = c0322Dc;
                        }
                        PU puH2 = puH.H(pu2).H(c7989ti1);
                        HO1 ho1 = new HO1(puH2);
                        synchronized (ho1.b) {
                            ho1.q = true;
                        }
                        C3639dU c3639dUD = AbstractC8746wY2.d(puH2);
                        InterfaceC6289nN0 interfaceC6289nN0A = AbstractC8244uf3.a(view);
                        C6825pN0 c6825pN0F = interfaceC6289nN0A != null ? interfaceC6289nN0A.f() : null;
                        if (c6825pN0F == null) {
                            Cf3.e("ViewTreeLifecycleOwner not found from " + view);
                            throw null;
                        }
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC9538zV2(view, ho1));
                        c6825pN0F.a(new DV2(c3639dUD, c0322Dc, ho1, c5766lQ1, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, ho1);
                        C7737sm0 c7737sm0 = C7737sm0.O;
                        Handler handler = view.getHandler();
                        int i = AbstractC7214qp0.a;
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC7679sa(AbstractC5030if3.f(c7737sm0, new C6946pp0(handler, "windowRecomposer cleanup", false).S, 0, new C9002xV2(ho1, view, null), 2), 4));
                        B = ho1;
                    } else {
                        if (!(abstractC8175uQB2 instanceof HO1)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer".toString());
                        }
                        B = (HO1) abstractC8175uQB2;
                    }
                    ?? r1 = ((CO1) B.r.getValue()).compareTo(CO1.P) > 0 ? B : 0;
                    if (r1 != 0) {
                        this.O = new WeakReference(r1);
                    }
                }
            }
        }
        return B;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.V || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        e();
        g(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i);
    }

    public final void setParentCompositionContext(AbstractC8175uQ abstractC8175uQ) {
        setParentContext(abstractC8175uQ);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.T = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C6608oa) ((InterfaceC1443Nw1) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.V = true;
    }

    public final void setViewCompositionStrategy(IL2 il2) {
        C0761Hh2 c0761Hh2 = this.S;
        if (c0761Hh2 != null) {
            c0761Hh2.a();
        }
        ((AbstractC6101mf3) il2).getClass();
        ViewOnAttachStateChangeListenerC7679sa viewOnAttachStateChangeListenerC7679sa = new ViewOnAttachStateChangeListenerC7679sa(this, 3);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC7679sa);
        C2485Xx c2485Xx = new C2485Xx();
        Ac3.f(this).a.add(c2485Xx);
        this.S = new C0761Hh2(this, viewOnAttachStateChangeListenerC7679sa, c2485Xx, 13);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public L(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC7679sa viewOnAttachStateChangeListenerC7679sa = new ViewOnAttachStateChangeListenerC7679sa(this, 3);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC7679sa);
        C2485Xx c2485Xx = new C2485Xx();
        Ac3.f(this).a.add(c2485Xx);
        this.S = new C0761Hh2(this, viewOnAttachStateChangeListenerC7679sa, c2485Xx, 13);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        b();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        b();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        b();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i, layoutParams);
    }
}

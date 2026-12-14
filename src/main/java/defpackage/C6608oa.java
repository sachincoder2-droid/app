package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.input.key.a;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: renamed from: oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6608oa extends ViewGroup implements InterfaceC1443Nw1, JW1, PJ1, InterfaceC9007xX {
    public static Class n1;
    public static Method o1;
    public long A0;
    public final int[] B0;
    public final float[] C0;
    public final float[] D0;
    public final float[] E0;
    public long F0;
    public boolean G0;
    public long H0;
    public boolean I0;
    public final C9126xy1 J0;
    public final RY K0;
    public InterfaceC0139Bi0 L0;
    public final W9 M0;
    public final X9 N0;
    public long O;
    public final Y9 O0;
    public final boolean P;
    public final C9186yA2 P0;
    public final JI0 Q;
    public final C8382vA2 Q0;
    public final C9126xy1 R;
    public final AtomicReference R0;
    public final b S;
    public final C7671sY S0;
    public PU T;
    public final C8770wd3 T0;
    public final ViewOnDragListenerC4323g20 U;
    public final C9126xy1 U0;
    public final TU2 V;
    public int V0;
    public final C5164jA W;
    public final C9126xy1 W0;
    public final C3046bF1 X0;
    public final VA0 Y0;
    public final C3705di1 Z0;
    public final HI0 a0;
    public final C9029xc a1;
    public final C6608oa b0;
    public MotionEvent b1;
    public final C7280r42 c0;
    public long c1;
    public final C0106Ba d0;
    public final AW2 d1;
    public ViewOnAttachStateChangeListenerC1457Oa e0;
    public final C8266uk1 e1;
    public final K9 f0;
    public final RunnableC5804la f1;
    public final C6345nb g0;
    public final Z9 g1;
    public final C1921Sm h0;
    public boolean h1;
    public final ArrayList i0;
    public final C5536ka i1;
    public ArrayList j0;
    public final InterfaceC2681Zu j1;
    public boolean k0;
    public boolean k1;
    public boolean l0;
    public final M02 l1;
    public final C8257ui1 m0;
    public final C5002ia m1;
    public final TR n0;
    public InterfaceC0139Bi0 o0;
    public final N9 p0;
    public boolean q0;
    public final U9 r0;
    public final C2587Yw1 s0;
    public boolean t0;
    public C2089Uc u0;
    public W20 v0;
    public C5772lS w0;
    public boolean x0;
    public final C2507Yc1 y0;
    public final C0634Gc z0;

    /* JADX WARN: Type inference failed for: r3v14, types: [W9] */
    /* JADX WARN: Type inference failed for: r3v15, types: [X9] */
    /* JADX WARN: Type inference failed for: r3v16, types: [Y9] */
    public C6608oa(Context context, PU pu) {
        EnumC8144uI0 enumC8144uI0;
        super(context);
        this.O = 9205357640488583168L;
        this.P = true;
        this.Q = new JI0();
        IY iyA = X93.a(context);
        C0675Gm0 c0675Gm0 = C0675Gm0.b0;
        this.R = T03.h(iyA, c0675Gm0);
        T50 t50 = new T50();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(t50);
        this.S = new b(new C3663da(1, this, C6608oa.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 0), new C3930ea(2, 0, C6608oa.class, this, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z"), new C3663da(1, this, C6608oa.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0, 1), new C3395ca(0, this, C6608oa.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 1), new C3395ca(0, this, C6608oa.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0, 2), new C4198fa(0, 0, C6608oa.class, this, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;"));
        ViewOnDragListenerC4323g20 viewOnDragListenerC4323g20 = new ViewOnDragListenerC4323g20();
        this.T = pu;
        this.U = viewOnDragListenerC4323g20;
        this.V = new TU2();
        InterfaceC3170bi1 interfaceC3170bi1A = a.a(C2527Yh1.b, new C4734ha(this, 0));
        InterfaceC3170bi1 interfaceC3170bi1A2 = androidx.compose.ui.input.rotary.a.a();
        this.W = new C5164jA();
        HI0 hi0 = new HI0(3, 0, false);
        hi0.a0(KW1.c);
        hi0.X(getDensity());
        hi0.b0(emptySemanticsElement.k(interfaceC3170bi1A2).k(interfaceC3170bi1A).k(((b) getFocusOwner()).i).k(viewOnDragListenerC4323g20.c));
        this.a0 = hi0;
        this.b0 = this;
        this.c0 = new C7280r42(getRoot(), t50);
        C0106Ba c0106Ba = new C0106Ba(this);
        this.d0 = c0106Ba;
        this.e0 = new ViewOnAttachStateChangeListenerC1457Oa(this, new C3395ca(0, this, AbstractC0834Ia.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 0));
        K9 k9 = new K9();
        this.f0 = k9;
        this.g0 = new C6345nb(this);
        this.h0 = new C1921Sm();
        this.i0 = new ArrayList();
        this.m0 = new C8257ui1();
        HI0 root = getRoot();
        TR tr = new TR();
        tr.b = root;
        tr.c = new C7398rW2((IA0) root.k0.c);
        tr.d = new RF0(6);
        tr.e = new C2250Vq0();
        this.n0 = tr;
        this.o0 = G1.m0;
        this.p0 = new N9(this, getAutofillTree());
        this.r0 = new U9(context);
        this.s0 = new C2587Yw1(new C4734ha(this, 1));
        this.y0 = new C2507Yc1(getRoot());
        this.z0 = new C0634Gc(ViewConfiguration.get(context));
        this.A0 = Kf3.a(Reader.READ_DONE, Reader.READ_DONE);
        this.B0 = new int[]{0, 0};
        float[] fArrA = C7672sY0.a();
        this.C0 = fArrA;
        this.D0 = C7672sY0.a();
        this.E0 = C7672sY0.a();
        this.F0 = -1L;
        this.H0 = 9187343241974906880L;
        this.I0 = true;
        H53 h53 = H53.Y;
        this.J0 = T03.h(null, h53);
        this.K0 = T03.d(new C5536ka(this, 1));
        this.M0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: W9
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.O.G();
            }
        };
        this.N0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: X9
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.G();
            }
        };
        this.O0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: Y9
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z) {
                VA0 va0 = this.O.Y0;
                int i = z ? 1 : 2;
                va0.getClass();
                va0.a.setValue(new TA0(i));
            }
        };
        C9186yA2 c9186yA2 = new C9186yA2(getView(), this);
        this.P0 = c9186yA2;
        this.Q0 = new C8382vA2(c9186yA2);
        this.R0 = new AtomicReference(null);
        this.S0 = new C7671sY(getTextInputService());
        this.T0 = new C8770wd3(18);
        this.U0 = T03.h(AbstractC2755a93.b(context), c0675Gm0);
        Configuration configuration = context.getResources().getConfiguration();
        int i = Build.VERSION.SDK_INT;
        this.V0 = i >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        EnumC8144uI0 enumC8144uI1 = EnumC8144uI0.O;
        if (layoutDirection != 0) {
            enumC8144uI0 = layoutDirection != 1 ? null : EnumC8144uI0.P;
        } else {
            enumC8144uI0 = enumC8144uI1;
        }
        this.W0 = T03.h(enumC8144uI0 != null ? enumC8144uI0 : enumC8144uI1, h53);
        this.X0 = new C3046bF1(this);
        this.Y0 = new VA0(isInTouchMode() ? 1 : 2);
        this.Z0 = new C3705di1(this);
        this.a1 = new C9029xc(this);
        this.d1 = new AW2(19);
        this.e1 = new C8266uk1(new InterfaceC0035Ai0[16]);
        int i2 = 0;
        this.f1 = new RunnableC5804la(this, i2);
        this.g1 = new Z9(this, i2);
        this.i1 = new C5536ka(this, i2);
        this.j1 = i < 29 ? new RA0(fArrA) : new C2953av();
        addOnAttachStateChangeListener(this.e0);
        setWillNotDraw(false);
        setFocusable(true);
        C0730Ha.a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        EL2.d(this, c0106Ba);
        setOnDragListener(viewOnDragListenerC4323g20);
        getRoot().b(this);
        if (i >= 29) {
            C0314Da.a.a(this);
        }
        this.l1 = i >= 31 ? new M02() : null;
        this.m1 = new C5002ia(this);
    }

    public static final void a(C6608oa c6608oa, int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iE;
        C0106Ba c0106Ba = c6608oa.d0;
        if (AbstractC2894ag3.b(str, c0106Ba.E)) {
            int iE2 = c0106Ba.C.e(i);
            if (iE2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE2);
                return;
            }
            return;
        }
        if (!AbstractC2894ag3.b(str, c0106Ba.F) || (iE = c0106Ba.D.e(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iE);
    }

    public static final boolean d(C6608oa c6608oa, C6366nf0 c6366nf0, C6298nP1 c6298nP1) {
        Integer numH;
        if (c6608oa.isFocused() || c6608oa.hasFocus()) {
            return true;
        }
        return super.requestFocus((c6366nf0 == null || (numH = I83.h(c6366nf0.a)) == null) ? 130 : numH.intValue(), c6298nP1 != null ? Lf3.g(c6298nP1) : null);
    }

    public static void e(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof C6608oa) {
                ((C6608oa) childAt).s();
            } else if (childAt instanceof ViewGroup) {
                e((ViewGroup) childAt);
            }
        }
    }

    public static long f(int i) {
        long j;
        long j2;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                j = ((long) 0) << 32;
                size = Reader.READ_DONE;
            } else {
                if (mode != 1073741824) {
                    throw new IllegalStateException();
                }
                j2 = size;
                j = j2 << 32;
            }
            return j | j2;
        }
        j = ((long) 0) << 32;
        j2 = size;
        return j | j2;
    }

    @OY
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2860aa get_viewTreeOwners() {
        return (C2860aa) this.J0.getValue();
    }

    public static View h(View view, int i) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (AbstractC2894ag3.b(declaredMethod.invoke(view, null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewH = h(viewGroup.getChildAt(i2), i);
                    if (viewH != null) {
                        return viewH;
                    }
                }
            }
        }
        return null;
    }

    public static void j(HI0 hi0) {
        hi0.z();
        C8266uk1 c8266uk1V = hi0.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                j((HI0) objArr[i2]);
                i2++;
            } while (i2 < i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    public static boolean l(MotionEvent motionEvent) {
        boolean z;
        float x = motionEvent.getX();
        if (Float.isInfinite(x) || Float.isNaN(x)) {
            z = true;
        } else {
            float y = motionEvent.getY();
            if (Float.isInfinite(y) || Float.isNaN(y)) {
                z = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
        }
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                float x2 = motionEvent.getX(i);
                if (Float.isInfinite(x2) || Float.isNaN(x2)) {
                    z = true;
                } else {
                    float y2 = motionEvent.getY(i);
                    if (Float.isInfinite(y2) || Float.isNaN(y2) || (Build.VERSION.SDK_INT >= 29 && !C8793wi1.a.a(motionEvent, i))) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private void setDensity(GY gy) {
        this.R.setValue(gy);
    }

    private void setFontFamilyResolver(InterfaceC7175qg0 interfaceC7175qg0) {
        this.U0.setValue(interfaceC7175qg0);
    }

    private void setLayoutDirection(EnumC8144uI0 enumC8144uI0) {
        this.W0.setValue(enumC8144uI0);
    }

    private final void set_viewTreeOwners(C2860aa c2860aa) {
        this.J0.setValue(c2860aa);
    }

    public final void A(InterfaceC1339Mw1 interfaceC1339Mw1) {
        AW2 aw2;
        Reference referencePoll;
        C8266uk1 c8266uk1;
        if (this.v0 != null) {
            YZ yz = SL2.g0;
        }
        do {
            aw2 = this.d1;
            referencePoll = ((ReferenceQueue) aw2.Q).poll();
            c8266uk1 = (C8266uk1) aw2.P;
            if (referencePoll != null) {
                c8266uk1.n(referencePoll);
            }
        } while (referencePoll != null);
        c8266uk1.c(new WeakReference(interfaceC1339Mw1, (ReferenceQueue) aw2.Q));
    }

    public final void B(HI0 hi0) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (hi0 != null) {
            while (hi0 != null && hi0.l0.r.Y == 1) {
                if (!this.x0) {
                    HI0 hi0S = hi0.s();
                    if (hi0S == null) {
                        break;
                    }
                    long j = ((IA0) hi0S.k0.c).R;
                    if (C5772lS.g(j) && C5772lS.f(j)) {
                        break;
                    }
                }
                hi0 = hi0.s();
            }
            if (hi0 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long C(long j) {
        z();
        float fE = C1935Sp1.e(j) - C1935Sp1.e(this.H0);
        float f = C1935Sp1.f(j) - C1935Sp1.f(this.H0);
        return C7672sY0.b(R73.a(fE, f), this.E0);
    }

    public final int D(MotionEvent motionEvent) {
        Object obj;
        int iN = 0;
        if (this.k1) {
            this.k1 = false;
            int metaState = motionEvent.getMetaState();
            this.V.getClass();
            TU2.b.setValue(new EJ1(metaState));
        }
        C8257ui1 c8257ui1 = this.m0;
        YJ1 yj1A = c8257ui1.a(motionEvent, this);
        TR tr = this.n0;
        if (yj1A != null) {
            List list = (List) yj1A.P;
            int size = list.size() - 1;
            if (size < 0) {
                obj = null;
                break;
            }
            while (true) {
                int i = size - 1;
                obj = list.get(size);
                if (((BJ1) obj).e) {
                    break;
                }
                if (i < 0) {
                    obj = null;
                    break;
                }
                size = i;
            }
            BJ1 bj1 = (BJ1) obj;
            if (bj1 != null) {
                this.O = bj1.d;
            }
            iN = tr.n(yj1A, this, m(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (iN & 1) == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                c8257ui1.c.delete(pointerId);
                c8257ui1.b.delete(pointerId);
            }
        } else {
            tr.o();
        }
        return iN;
    }

    public final void E(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || i4 < actionIndex) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            long jO = o(R73.a(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = C1935Sp1.e(jO);
            pointerCoords.y = C1935Sp1.f(jO);
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        this.n0.n(this.m0.a(motionEventObtain, this), this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void F(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C6340na c6340na;
        if (interfaceC4174fU instanceof C6340na) {
            c6340na = (C6340na) interfaceC4174fU;
            int i = c6340na.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6340na.T = i - Integer.MIN_VALUE;
            } else {
                c6340na = new C6340na(this, interfaceC4174fU);
            }
        } else {
            c6340na = new C6340na(this, interfaceC4174fU);
        }
        Object obj = c6340na.R;
        XU xu = XU.O;
        int i2 = c6340na.T;
        if (i2 == 0) {
            Gg3.i(obj);
            AtomicReference atomicReference = this.R0;
            C4734ha c4734ha = new C4734ha(this, 2);
            c6340na.T = 1;
            if (AbstractC8746wY2.h(new C8357v52(c4734ha, atomicReference, interfaceC0555Fi0, null), c6340na) == xu) {
                return;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }

    public final void G() {
        int[] iArr = this.B0;
        getLocationOnScreen(iArr);
        long j = this.A0;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        boolean z = false;
        int i3 = iArr[0];
        if (i != i3 || i2 != iArr[1]) {
            this.A0 = Kf3.a(i3, iArr[1]);
            if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
                getRoot().l0.r.F0();
                z = true;
            }
        }
        this.y0.a(z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        N9 n9 = this.p0;
        if (n9 != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                C1609Pm c1609Pm = C1609Pm.a;
                if (c1609Pm.d(autofillValue)) {
                    c1609Pm.i(autofillValue).toString();
                    AbstractC9355yo2.m(n9.b.a.get(Integer.valueOf(iKeyAt)));
                } else {
                    if (c1609Pm.b(autofillValue)) {
                        throw new C3108bV("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (c1609Pm.c(autofillValue)) {
                        throw new C3108bV("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (c1609Pm.e(autofillValue)) {
                        throw new C3108bV("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.h(i, this.O, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.d0.h(i, this.O, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (!isAttachedToWindow()) {
            j(getRoot());
        }
        p(true);
        synchronized (AbstractC0757Hg2.b) {
            C5319jk1 c5319jk1 = ((C8273um0) AbstractC0757Hg2.i.get()).h;
            z = c5319jk1 != null && c5319jk1.h();
        }
        if (z) {
            AbstractC0757Hg2.a();
        }
        this.k0 = true;
        C5164jA c5164jA = this.W;
        Q9 q9 = c5164jA.a;
        Canvas canvas2 = q9.a;
        q9.a = canvas;
        getRoot().j(q9, null);
        c5164jA.a.a = canvas2;
        if (true ^ this.i0.isEmpty()) {
            int size = this.i0.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC1339Mw1) this.i0.get(i)).k();
            }
        }
        if (SL2.k0) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.i0.clear();
        this.k0 = false;
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            this.i0.addAll(arrayList);
            arrayList.clear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:155:0x021c  */
    /* JADX WARN: Code duplicated, block: B:159:0x0226  */
    /* JADX WARN: Code duplicated, block: B:160:0x0231  */
    /* JADX WARN: Code duplicated, block: B:163:0x0235  */
    /* JADX WARN: Code duplicated, block: B:184:0x0272  */
    /* JADX WARN: Code duplicated, block: B:186:0x0279  */
    /* JADX WARN: Code duplicated, block: B:188:0x0283  */
    /* JADX WARN: Code duplicated, block: B:189:0x028e  */
    /* JADX WARN: Code duplicated, block: B:192:0x0293 A[LOOP:13: B:185:0x0277->B:192:0x0293, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:247:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        NW1 nw1;
        AbstractC2902ai1 abstractC2902ai1B;
        C8266uk1 c8266uk1;
        AbstractC2902ai1 abstractC2902ai1B2;
        C8266uk1 c8266uk2;
        int size;
        int i;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        boolean zBooleanValue;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        boolean zBooleanValue2;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        boolean zBooleanValue3;
        int size2;
        C8711wQ c8711wQ;
        AbstractC2902ai1 abstractC2902ai1B3;
        C8711wQ c8711wQ2;
        if (this.h1) {
            Z9 z9 = this.g1;
            removeCallbacks(z9);
            if (motionEvent.getActionMasked() == 8) {
                this.h1 = false;
            } else {
                z9.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (l(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.isFromSource(4194304)) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            float f = -motionEvent.getAxisValue(26);
            getContext();
            float fB = KL2.b(viewConfiguration) * f;
            getContext();
            OW1 ow1 = new OW1(fB, KL2.a(viewConfiguration) * f, motionEvent.getDeviceId(), motionEvent.getEventTime());
            b bVar = (b) getFocusOwner();
            if (!(!bVar.g.a())) {
                throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.".toString());
            }
            C0751Hf0 c0751Hf0H = W83.h(bVar.f);
            if (c0751Hf0H != null) {
                AbstractC2902ai1 abstractC2902ai1 = c0751Hf0H.O;
                if (!abstractC2902ai1.a0) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                HI0 hi0H = S03.h(c0751Hf0H);
                loop0: while (true) {
                    if (hi0H == null) {
                        abstractC2902ai1B3 = null;
                        break;
                    }
                    if ((((AbstractC2902ai1) hi0H.k0.f).R & 16384) != 0) {
                        while (abstractC2902ai1 != null) {
                            if ((abstractC2902ai1.Q & 16384) != 0) {
                                C8266uk1 c8266uk3 = null;
                                abstractC2902ai1B3 = abstractC2902ai1;
                                while (abstractC2902ai1B3 != null) {
                                    if (abstractC2902ai1B3 instanceof NW1) {
                                        break loop0;
                                    }
                                    if ((abstractC2902ai1B3.Q & 16384) != 0 && (abstractC2902ai1B3 instanceof AbstractC5260jY)) {
                                        int i2 = 0;
                                        for (AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) abstractC2902ai1B3).c0; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.T) {
                                            if ((abstractC2902ai2.Q & 16384) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    abstractC2902ai1B3 = abstractC2902ai2;
                                                } else {
                                                    if (c8266uk3 == null) {
                                                        c8266uk3 = new C8266uk1(new AbstractC2902ai1[16]);
                                                    }
                                                    if (abstractC2902ai1B3 != null) {
                                                        c8266uk3.c(abstractC2902ai1B3);
                                                        abstractC2902ai1B3 = null;
                                                    }
                                                    c8266uk3.c(abstractC2902ai2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    abstractC2902ai1B3 = S03.b(c8266uk3);
                                }
                            }
                            abstractC2902ai1 = abstractC2902ai1.S;
                        }
                    }
                    hi0H = hi0H.s();
                    abstractC2902ai1 = (hi0H == null || (c8711wQ2 = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ2.e;
                }
                nw1 = (NW1) abstractC2902ai1B3;
            } else {
                nw1 = null;
            }
            if (nw1 == null) {
                return false;
            }
            NW1 nw2 = nw1;
            AbstractC2902ai1 abstractC2902ai3 = nw2.O;
            if (!abstractC2902ai3.a0) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            AbstractC2902ai1 abstractC2902ai4 = abstractC2902ai3.S;
            HI0 hi0H2 = S03.h(nw1);
            ArrayList arrayList = null;
            while (hi0H2 != null) {
                if ((((AbstractC2902ai1) hi0H2.k0.f).R & 16384) != 0) {
                    while (abstractC2902ai4 != null) {
                        if ((abstractC2902ai4.Q & 16384) != 0) {
                            AbstractC2902ai1 abstractC2902ai1B4 = abstractC2902ai4;
                            C8266uk1 c8266uk4 = null;
                            while (abstractC2902ai1B4 != null) {
                                if (abstractC2902ai1B4 instanceof NW1) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC2902ai1B4);
                                } else if ((abstractC2902ai1B4.Q & 16384) != 0 && (abstractC2902ai1B4 instanceof AbstractC5260jY)) {
                                    int i3 = 0;
                                    for (AbstractC2902ai1 abstractC2902ai5 = ((AbstractC5260jY) abstractC2902ai1B4).c0; abstractC2902ai5 != null; abstractC2902ai5 = abstractC2902ai5.T) {
                                        if ((abstractC2902ai5.Q & 16384) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                abstractC2902ai1B4 = abstractC2902ai5;
                                            } else {
                                                if (c8266uk4 == null) {
                                                    c8266uk4 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (abstractC2902ai1B4 != null) {
                                                    c8266uk4.c(abstractC2902ai1B4);
                                                    abstractC2902ai1B4 = null;
                                                }
                                                c8266uk4.c(abstractC2902ai5);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                abstractC2902ai1B4 = S03.b(c8266uk4);
                            }
                        }
                        abstractC2902ai4 = abstractC2902ai4.S;
                    }
                }
                hi0H2 = hi0H2.s();
                abstractC2902ai4 = (hi0H2 == null || (c8711wQ = hi0H2.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
            }
            if (arrayList != null && (size2 = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i4 = size2 - 1;
                    InterfaceC0139Bi0 interfaceC0139Bi3 = ((NW1) arrayList.get(size2)).c0;
                    if (!(interfaceC0139Bi3 != null ? ((Boolean) interfaceC0139Bi3.k(ow1)).booleanValue() : false)) {
                        if (i4 < 0) {
                            break;
                        }
                        size2 = i4;
                    }
                }
                abstractC2902ai1B = nw2.O;
                c8266uk1 = null;
                while (abstractC2902ai1B != null) {
                    if (abstractC2902ai1B instanceof NW1) {
                        interfaceC0139Bi2 = ((NW1) abstractC2902ai1B).c0;
                        if (interfaceC0139Bi2 != null) {
                            zBooleanValue3 = ((Boolean) interfaceC0139Bi2.k(ow1)).booleanValue();
                        } else {
                            zBooleanValue3 = false;
                        }
                        if (zBooleanValue3) {
                        }
                    } else if ((abstractC2902ai1B.Q & 16384) == 0) {
                    }
                    abstractC2902ai1B = S03.b(c8266uk1);
                }
                abstractC2902ai1B2 = nw2.O;
                c8266uk2 = null;
                while (abstractC2902ai1B2 != null) {
                    if (abstractC2902ai1B2 instanceof NW1) {
                        interfaceC0139Bi1 = ((NW1) abstractC2902ai1B2).b0;
                        if (interfaceC0139Bi1 != null) {
                            zBooleanValue2 = ((Boolean) interfaceC0139Bi1.k(ow1)).booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        if (zBooleanValue2) {
                        }
                    } else if ((abstractC2902ai1B2.Q & 16384) == 0) {
                    }
                    abstractC2902ai1B2 = S03.b(c8266uk2);
                }
                if (arrayList != null) {
                    return false;
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    interfaceC0139Bi0 = ((NW1) arrayList.get(i)).b0;
                    if (interfaceC0139Bi0 != null) {
                        zBooleanValue = ((Boolean) interfaceC0139Bi0.k(ow1)).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                    }
                }
                return false;
            }
            abstractC2902ai1B = nw2.O;
            c8266uk1 = null;
            while (abstractC2902ai1B != null) {
                if (abstractC2902ai1B instanceof NW1) {
                    interfaceC0139Bi2 = ((NW1) abstractC2902ai1B).c0;
                    if (interfaceC0139Bi2 != null) {
                        zBooleanValue3 = ((Boolean) interfaceC0139Bi2.k(ow1)).booleanValue();
                    } else {
                        zBooleanValue3 = false;
                    }
                    if (zBooleanValue3) {
                    }
                } else if ((abstractC2902ai1B.Q & 16384) == 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                    int i5 = 0;
                    for (AbstractC2902ai1 abstractC2902ai6 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai6 != null; abstractC2902ai6 = abstractC2902ai6.T) {
                        if ((abstractC2902ai6.Q & 16384) != 0) {
                            i5++;
                            if (i5 == 1) {
                                abstractC2902ai1B = abstractC2902ai6;
                            } else {
                                if (c8266uk1 == null) {
                                    c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                }
                                if (abstractC2902ai1B != null) {
                                    c8266uk1.c(abstractC2902ai1B);
                                    abstractC2902ai1B = null;
                                }
                                c8266uk1.c(abstractC2902ai6);
                            }
                        }
                    }
                    if (i5 == 1) {
                    }
                }
                abstractC2902ai1B = S03.b(c8266uk1);
            }
            abstractC2902ai1B2 = nw2.O;
            c8266uk2 = null;
            while (abstractC2902ai1B2 != null) {
                if (abstractC2902ai1B2 instanceof NW1) {
                    interfaceC0139Bi1 = ((NW1) abstractC2902ai1B2).b0;
                    if (interfaceC0139Bi1 != null) {
                        zBooleanValue2 = ((Boolean) interfaceC0139Bi1.k(ow1)).booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    if (zBooleanValue2) {
                    }
                } else if ((abstractC2902ai1B2.Q & 16384) == 0 && (abstractC2902ai1B2 instanceof AbstractC5260jY)) {
                    int i6 = 0;
                    for (AbstractC2902ai1 abstractC2902ai7 = ((AbstractC5260jY) abstractC2902ai1B2).c0; abstractC2902ai7 != null; abstractC2902ai7 = abstractC2902ai7.T) {
                        if ((abstractC2902ai7.Q & 16384) != 0) {
                            i6++;
                            if (i6 == 1) {
                                abstractC2902ai1B2 = abstractC2902ai7;
                            } else {
                                if (c8266uk2 == null) {
                                    c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                }
                                if (abstractC2902ai1B2 != null) {
                                    c8266uk2.c(abstractC2902ai1B2);
                                    abstractC2902ai1B2 = null;
                                }
                                c8266uk2.c(abstractC2902ai7);
                            }
                        }
                    }
                    if (i6 == 1) {
                    }
                }
                abstractC2902ai1B2 = S03.b(c8266uk2);
            }
            if (arrayList != null) {
                return false;
            }
            size = arrayList.size();
            while (i < size) {
                interfaceC0139Bi0 = ((NW1) arrayList.get(i)).b0;
                if (interfaceC0139Bi0 != null) {
                    zBooleanValue = ((Boolean) interfaceC0139Bi0.k(ow1)).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                }
            }
            return false;
        }
        if ((i(motionEvent) & 1) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int iZ;
        C8711wQ c8711wQ;
        boolean z;
        boolean z2 = this.h1;
        Z9 z9 = this.g1;
        if (z2) {
            removeCallbacks(z9);
            z9.run();
        }
        if (l(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        C0106Ba c0106Ba = this.d0;
        AccessibilityManager accessibilityManager = c0106Ba.g;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            C6608oa c6608oa = c0106Ba.d;
            if (action == 7 || action == 9) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                c6608oa.p(true);
                C2250Vq0 c2250Vq0 = new C2250Vq0();
                HI0 root = c6608oa.getRoot();
                long jA = R73.a(x, y);
                C8711wQ c8711wQ2 = root.k0;
                AbstractC0472En1 abstractC0472En1 = (AbstractC0472En1) c8711wQ2.d;
                QU1 qu1 = AbstractC0472En1.u0;
                ((AbstractC0472En1) c8711wQ2.d).d1(AbstractC0472En1.y0, abstractC0472En1.W0(jA, true), c2250Vq0, true, true);
                AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) AbstractC6552oM.S(c2250Vq0);
                HI0 hi0H = abstractC2902ai1 != null ? S03.h(abstractC2902ai1) : null;
                if (hi0H == null || (c8711wQ = hi0H.k0) == null || !c8711wQ.f(8)) {
                    iZ = Integer.MIN_VALUE;
                } else {
                    C6477o42 c6477o42C = Nh3.c(hi0H, false);
                    AbstractC0472En1 abstractC0472En1C = c6477o42C.c();
                    if (abstractC0472En1C != null ? abstractC0472En1C.g1() : false) {
                        z = false;
                    } else if (c6477o42C.d.O.containsKey(C7548s42.m)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && c6608oa.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(hi0H) == null) {
                        iZ = c0106Ba.z(hi0H.P);
                    } else {
                        iZ = Integer.MIN_VALUE;
                    }
                }
                c6608oa.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                int i = c0106Ba.e;
                if (i != iZ) {
                    c0106Ba.e = iZ;
                    C0106Ba.D(c0106Ba, iZ, 128, null, 12);
                    C0106Ba.D(c0106Ba, i, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, null, 12);
                }
            } else if (action == 10) {
                int i2 = c0106Ba.e;
                if (i2 == Integer.MIN_VALUE) {
                    c6608oa.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                } else if (i2 != Integer.MIN_VALUE) {
                    c0106Ba.e = Integer.MIN_VALUE;
                    C0106Ba.D(c0106Ba, Integer.MIN_VALUE, 128, null, 12);
                    C0106Ba.D(c0106Ba, i2, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, null, 12);
                }
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && m(motionEvent)) {
                if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent2 = this.b1;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.b1 = MotionEvent.obtainNoHistory(motionEvent);
                this.h1 = true;
                postDelayed(z9, 8L);
                return false;
            }
        } else if (!n(motionEvent)) {
            return false;
        }
        return (i(motionEvent) & 1) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((b) getFocusOwner()).b(keyEvent, new D1(1, this, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.V.getClass();
        TU2.b.setValue(new EJ1(metaState));
        return ((b) getFocusOwner()).b(keyEvent, C2618Ze0.R) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C8711wQ c8711wQ;
        if (isFocused()) {
            b bVar = (b) getFocusOwner();
            if (!(!bVar.g.a())) {
                throw new IllegalStateException("Dispatching intercepted soft keyboard event while focus system is invalidated.".toString());
            }
            C0751Hf0 c0751Hf0H = W83.h(bVar.f);
            if (c0751Hf0H != null) {
                AbstractC2902ai1 abstractC2902ai1 = c0751Hf0H.O;
                if (!abstractC2902ai1.a0) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                HI0 hi0H = S03.h(c0751Hf0H);
                while (hi0H != null) {
                    if ((((AbstractC2902ai1) hi0H.k0.f).R & 131072) != 0) {
                        while (abstractC2902ai1 != null) {
                            if ((abstractC2902ai1.Q & 131072) != 0) {
                                AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai1;
                                C8266uk1 c8266uk1 = null;
                                while (abstractC2902ai1B != null) {
                                    if ((abstractC2902ai1B.Q & 131072) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                        int i = 0;
                                        for (AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.T) {
                                            if ((abstractC2902ai2.Q & 131072) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    abstractC2902ai1B = abstractC2902ai2;
                                                } else {
                                                    if (c8266uk1 == null) {
                                                        c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                                    }
                                                    if (abstractC2902ai1B != null) {
                                                        c8266uk1.c(abstractC2902ai1B);
                                                        abstractC2902ai1B = null;
                                                    }
                                                    c8266uk1.c(abstractC2902ai2);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    abstractC2902ai1B = S03.b(c8266uk1);
                                }
                            }
                            abstractC2902ai1 = abstractC2902ai1.S;
                        }
                    }
                    hi0H = hi0H.s();
                    abstractC2902ai1 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            C0210Ca.a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.h1) {
            Z9 z9 = this.g1;
            removeCallbacks(z9);
            MotionEvent motionEvent2 = this.b1;
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.h1 = false;
            } else {
                z9.run();
            }
        }
        if (l(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !n(motionEvent)) {
            return false;
        }
        int i = i(motionEvent);
        if ((i & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (i & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        View viewH = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
                if (objInvoke instanceof View) {
                    viewH = (View) objInvoke;
                }
            } else {
                viewH = h(this, i);
            }
        } catch (NoSuchMethodException unused) {
        }
        return viewH;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        if (view != null) {
            C6298nP1 c6298nP1C = I83.c(view);
            C6366nf0 c6366nf0I = I83.i(i);
            if (AbstractC2894ag3.b(((b) getFocusOwner()).c(c6366nf0I != null ? c6366nf0I.a : 6, c6298nP1C, G1.n0), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i);
    }

    public final InterfaceC1339Mw1 g(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0035Ai0 interfaceC0035Ai0, C1091Km0 c1091Km0) {
        Reference referencePoll;
        C8266uk1 c8266uk1;
        Object obj;
        if (c1091Km0 != null) {
            return new C1298Mm0(c1091Km0, null, this, interfaceC0555Fi0, interfaceC0035Ai0);
        }
        do {
            AW2 aw2 = this.d1;
            referencePoll = ((ReferenceQueue) aw2.Q).poll();
            c8266uk1 = (C8266uk1) aw2.P;
            if (referencePoll != null) {
                c8266uk1.n(referencePoll);
            }
        } while (referencePoll != null);
        do {
            if (!c8266uk1.m()) {
                obj = null;
                break;
            }
            obj = ((Reference) c8266uk1.o(c8266uk1.Q - 1)).get();
        } while (obj == null);
        InterfaceC1339Mw1 interfaceC1339Mw1 = (InterfaceC1339Mw1) obj;
        if (interfaceC1339Mw1 != null) {
            interfaceC1339Mw1.f(interfaceC0555Fi0, interfaceC0035Ai0);
            return interfaceC1339Mw1;
        }
        if (isHardwareAccelerated() && Build.VERSION.SDK_INT != 28) {
            return new C1298Mm0(getGraphicsContext().b(), getGraphicsContext(), this, interfaceC0555Fi0, interfaceC0035Ai0);
        }
        if (isHardwareAccelerated() && this.I0) {
            try {
                return new SS1(this, interfaceC0555Fi0, interfaceC0035Ai0);
            } catch (Throwable unused) {
                this.I0 = false;
            }
        }
        if (this.v0 == null) {
            if (!SL2.j0) {
                AbstractC6369nf3.j(new View(getContext()));
            }
            W20 w20 = SL2.k0 ? new W20(getContext()) : new UL2(getContext());
            this.v0 = w20;
            addView(w20, -1);
        }
        return new SL2(this, this.v0, interfaceC0555Fi0, interfaceC0035Ai0);
    }

    public final C2089Uc getAndroidViewsHandler$ui_release() {
        if (this.u0 == null) {
            C2089Uc c2089Uc = new C2089Uc(getContext());
            this.u0 = c2089Uc;
            addView(c2089Uc, -1);
            requestLayout();
        }
        return this.u0;
    }

    public InterfaceC1401Nm getAutofill() {
        return this.p0;
    }

    public C1921Sm getAutofillTree() {
        return this.h0;
    }

    public final InterfaceC0139Bi0 getConfigurationChangeObserver() {
        return this.o0;
    }

    public final ViewOnAttachStateChangeListenerC1457Oa getContentCaptureManager$ui_release() {
        return this.e0;
    }

    public PU getCoroutineContext() {
        return this.T;
    }

    public GY getDensity() {
        return (GY) this.R.getValue();
    }

    public InterfaceC4055f20 getDragAndDropManager() {
        return this.U;
    }

    public InterfaceC9045xf0 getFocusOwner() {
        return this.S;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        UG2 ug2;
        C6298nP1 c6298nP1T = t();
        if (c6298nP1T != null) {
            rect.left = Math.round(c6298nP1T.a);
            rect.top = Math.round(c6298nP1T.b);
            rect.right = Math.round(c6298nP1T.c);
            rect.bottom = Math.round(c6298nP1T.d);
            ug2 = UG2.a;
        } else {
            ug2 = null;
        }
        if (ug2 == null) {
            super.getFocusedRect(rect);
        }
    }

    public InterfaceC7175qg0 getFontFamilyResolver() {
        return (InterfaceC7175qg0) this.U0.getValue();
    }

    public InterfaceC6907pg0 getFontLoader() {
        return this.T0;
    }

    public InterfaceC0987Jm0 getGraphicsContext() {
        return this.g0;
    }

    public InterfaceC2142Up0 getHapticFeedBack() {
        return this.X0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.y0.b.o();
    }

    public UA0 getInputModeManager() {
        return this.Y0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.F0;
    }

    @Override // android.view.View, android.view.ViewParent
    public EnumC8144uI0 getLayoutDirection() {
        return (EnumC8144uI0) this.W0.getValue();
    }

    public long getMeasureIteration() {
        C2507Yc1 c2507Yc1 = this.y0;
        if (c2507Yc1.c) {
            return c2507Yc1.g;
        }
        Cf3.c("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public C3705di1 getModifierLocalManager() {
        return this.Z0;
    }

    public AbstractC4112fE1 getPlacementScope() {
        int i = AbstractC4648hE1.b;
        return new GR0(this, 1);
    }

    public InterfaceC8953xJ1 getPointerIconService() {
        return this.m1;
    }

    public HI0 getRoot() {
        return this.a0;
    }

    public JW1 getRootForTest() {
        return this.b0;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        M02 m02;
        if (Build.VERSION.SDK_INT < 31 || (m02 = this.l1) == null) {
            return false;
        }
        return ((Boolean) m02.a.getValue()).booleanValue();
    }

    public C7280r42 getSemanticsOwner() {
        return this.c0;
    }

    public JI0 getSharedDrawScope() {
        return this.Q;
    }

    public boolean getShowLayoutBounds() {
        return this.t0;
    }

    public C2587Yw1 getSnapshotObserver() {
        return this.s0;
    }

    public InterfaceC0141Bi2 getSoftwareKeyboardController() {
        return this.S0;
    }

    public C8382vA2 getTextInputService() {
        return this.Q0;
    }

    public InterfaceC2763aB2 getTextToolbar() {
        return this.a1;
    }

    public View getView() {
        return this;
    }

    public JL2 getViewConfiguration() {
        return this.z0;
    }

    public final C2860aa getViewTreeOwners() {
        return (C2860aa) this.K0.getValue();
    }

    public SU2 getWindowInfo() {
        return this.V;
    }

    public final int i(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.D0;
        removeCallbacks(this.f1);
        try {
            this.F0 = AnimationUtils.currentAnimationTimeMillis();
            this.j1.c(this, fArr);
            AbstractC6374ng3.c(fArr, this.E0);
            long jB = C7672sY0.b(R73.a(motionEvent.getX(), motionEvent.getY()), fArr);
            this.H0 = R73.a(motionEvent.getRawX() - C1935Sp1.e(jB), motionEvent.getRawY() - C1935Sp1.f(jB));
            boolean z = true;
            this.G0 = true;
            p(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.b1;
                boolean z2 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                TR tr = this.n0;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            tr.o();
                        } else if (motionEvent2.getActionMasked() != 10 && z2) {
                            E(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                boolean z3 = motionEvent.getToolType(0) == 3;
                if (!z2 && z3 && actionMasked2 != 3 && actionMasked2 != 9 && m(motionEvent)) {
                    E(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.b1;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.b1;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    C8257ui1 c8257ui1 = this.m0;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            c8257ui1.c.delete(pointerId);
                            c8257ui1.b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.b1;
                        float x = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.b1;
                        boolean z4 = (x == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.b1;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z = false;
                        }
                        if (z4 || z) {
                            if (pointerId >= 0) {
                                c8257ui1.c.delete(pointerId);
                                c8257ui1.b.delete(pointerId);
                            }
                            ((C0282Cs) ((C7398rW2) tr.c).Q).a.h();
                        }
                    }
                }
                this.b1 = MotionEvent.obtainNoHistory(motionEvent);
                int iD = D(motionEvent);
                Trace.endSection();
                this.G0 = false;
                return iD;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.G0 = false;
            throw th2;
        }
    }

    public final void k(HI0 hi0) {
        int i = 0;
        this.y0.p(hi0, false);
        C8266uk1 c8266uk1V = hi0.v();
        int i2 = c8266uk1V.Q;
        if (i2 > 0) {
            Object[] objArr = c8266uk1V.O;
            do {
                k((HI0) objArr[i]);
                i++;
            } while (i < i2);
        }
    }

    public final boolean m(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean n(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.b1) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final long o(long j) {
        z();
        long jB = C7672sY0.b(j, this.D0);
        return R73.a(C1935Sp1.e(this.H0) + C1935Sp1.e(jB), C1935Sp1.f(this.H0) + C1935Sp1.f(jB));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC6289nN0 interfaceC6289nN0;
        C6825pN0 c6825pN0F;
        InterfaceC6289nN0 interfaceC6289nN1;
        InterfaceC6289nN0 interfaceC6289nN2;
        super.onAttachedToWindow();
        this.V.a.setValue(Boolean.valueOf(hasWindowFocus()));
        k(getRoot());
        j(getRoot());
        getSnapshotObserver().a.d();
        N9 n9 = this.p0;
        if (n9 != null) {
            C1713Qm.a.a(n9);
        }
        InterfaceC6289nN0 interfaceC6289nN0A = AbstractC8244uf3.a(this);
        YX1 yx1B = AbstractC8780wf3.b(this);
        C2860aa viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (interfaceC6289nN0A != null && yx1B != null && (interfaceC6289nN0A != (interfaceC6289nN2 = viewTreeOwners.a) || yx1B != interfaceC6289nN2))) {
            if (interfaceC6289nN0A == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (yx1B == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (interfaceC6289nN0 = viewTreeOwners.a) != null && (c6825pN0F = interfaceC6289nN0.f()) != null) {
                c6825pN0F.f(this);
            }
            interfaceC6289nN0A.f().a(this);
            C2860aa c2860aa = new C2860aa(interfaceC6289nN0A, yx1B);
            set_viewTreeOwners(c2860aa);
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.L0;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(c2860aa);
            }
            this.L0 = null;
        }
        int i = isInTouchMode() ? 1 : 2;
        VA0 va0 = this.Y0;
        va0.getClass();
        va0.a.setValue(new TA0(i));
        C2860aa viewTreeOwners2 = getViewTreeOwners();
        C6825pN0 c6825pN0F2 = (viewTreeOwners2 == null || (interfaceC6289nN1 = viewTreeOwners2.a) == null) ? null : interfaceC6289nN1.f();
        if (c6825pN0F2 == null) {
            Cf3.e("No lifecycle owner exists");
            throw null;
        }
        c6825pN0F2.a(this);
        c6825pN0F2.a(this.e0);
        getViewTreeObserver().addOnGlobalLayoutListener(this.M0);
        getViewTreeObserver().addOnScrollChangedListener(this.N0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.O0);
        if (Build.VERSION.SDK_INT >= 31) {
            C0522Fa.a.b(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        C8089u52 c8089u52 = (C8089u52) this.R0.get();
        C2189Vb c2189Vb = (C2189Vb) (c8089u52 != null ? c8089u52.b : null);
        if (c2189Vb == null) {
            return this.P0.d;
        }
        C8089u52 c8089u53 = (C8089u52) c2189Vb.R.get();
        SA0 sa0 = (SA0) (c8089u53 != null ? c8089u53.b : null);
        return sa0 != null && (sa0.e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(X93.a(getContext()));
        int i = Build.VERSION.SDK_INT;
        if ((i >= 31 ? configuration.fontWeightAdjustment : 0) != this.V0) {
            this.V0 = i >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(AbstractC2755a93.b(getContext()));
        }
        this.o0.k(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        C8089u52 c8089u52 = (C8089u52) this.R0.get();
        InputConnection c6143mp1 = null;
        C2189Vb c2189Vb = (C2189Vb) (c8089u52 != null ? c8089u52.b : null);
        if (c2189Vb != null) {
            C8089u52 c8089u53 = (C8089u52) c2189Vb.R.get();
            SA0 sa0 = (SA0) (c8089u53 != null ? c8089u53.b : null);
            if (sa0 != null) {
                synchronized (sa0.c) {
                    if (!sa0.e) {
                        InputConnection inputConnectionF = sa0.a.f(editorInfo);
                        C2650Zm0 c2650Zm0 = new C2650Zm0(sa0, 8);
                        c6143mp1 = Build.VERSION.SDK_INT >= 34 ? new C6143mp1(inputConnectionF, c2650Zm0) : new InputConnectionC5875lp1(inputConnectionF, c2650Zm0);
                        sa0.d.c(new WeakReference(c6143mp1));
                    }
                }
            }
            return c6143mp1;
        }
        C9186yA2 c9186yA2 = this.P0;
        if (!c9186yA2.d) {
            return null;
        }
        C8593vz0 c8593vz0 = c9186yA2.h;
        C6775pA2 c6775pA2 = c9186yA2.g;
        int i = c8593vz0.e;
        boolean zA = C8325uz0.a(i, 1);
        boolean z = c8593vz0.a;
        int i2 = 0;
        if (zA) {
            if (z) {
                i2 = 6;
            }
        } else if (C8325uz0.a(i, 0)) {
            i2 = 1;
        } else if (C8325uz0.a(i, 2)) {
            i2 = 2;
        } else if (C8325uz0.a(i, 6)) {
            i2 = 5;
        } else if (C8325uz0.a(i, 5)) {
            i2 = 7;
        } else if (C8325uz0.a(i, 3)) {
            i2 = 3;
        } else if (C8325uz0.a(i, 4)) {
            i2 = 4;
        } else {
            if (!C8325uz0.a(i, 7)) {
                throw new IllegalStateException("invalid ImeAction".toString());
            }
            i2 = 6;
        }
        editorInfo.imeOptions = i2;
        int i3 = c8593vz0.d;
        if (AG0.a(i3, 1)) {
            editorInfo.inputType = 1;
        } else if (AG0.a(i3, 2)) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (AG0.a(i3, 3)) {
            editorInfo.inputType = 2;
        } else if (AG0.a(i3, 4)) {
            editorInfo.inputType = 3;
        } else if (AG0.a(i3, 5)) {
            editorInfo.inputType = 17;
        } else if (AG0.a(i3, 6)) {
            editorInfo.inputType = 33;
        } else if (AG0.a(i3, 7)) {
            editorInfo.inputType = 129;
        } else if (AG0.a(i3, 8)) {
            editorInfo.inputType = 18;
        } else {
            if (!AG0.a(i3, 9)) {
                throw new IllegalStateException("Invalid Keyboard Type".toString());
            }
            editorInfo.inputType = 8194;
        }
        if (!z) {
            int i4 = editorInfo.inputType;
            if ((i4 & 1) == 1) {
                editorInfo.inputType = i4 | 131072;
                if (C8325uz0.a(c8593vz0.e, 1)) {
                    editorInfo.imeOptions |= 1073741824;
                }
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int i5 = c8593vz0.b;
            if (C9208yG0.a(i5, 1)) {
                editorInfo.inputType |= 4096;
            } else if (C9208yG0.a(i5, 2)) {
                editorInfo.inputType |= 8192;
            } else if (C9208yG0.a(i5, 3)) {
                editorInfo.inputType |= 16384;
            }
            if (c8593vz0.c) {
                editorInfo.inputType |= 32768;
            }
        }
        long j = c6775pA2.b;
        int i6 = SA2.c;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        X53.c(editorInfo, c6775pA2.a.O);
        editorInfo.imeOptions |= 33554432;
        if (C6748p50.c()) {
            C6748p50.a().i(editorInfo);
        }
        ZO1 zo1 = new ZO1(c9186yA2.g, new C1563Pa1(c9186yA2, 12), c9186yA2.h.c);
        c9186yA2.i.add(new WeakReference(zo1));
        return zo1;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        ViewOnAttachStateChangeListenerC1457Oa viewOnAttachStateChangeListenerC1457Oa = this.e0;
        viewOnAttachStateChangeListenerC1457Oa.getClass();
        C1249Ma.a.b(viewOnAttachStateChangeListenerC1457Oa, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        InterfaceC6289nN0 interfaceC6289nN0;
        super.onDetachedFromWindow();
        C3701dh2 c3701dh2 = getSnapshotObserver().a;
        O2 o2 = c3701dh2.g;
        if (o2 != null) {
            o2.f();
        }
        c3701dh2.b();
        C2860aa viewTreeOwners = getViewTreeOwners();
        C6825pN0 c6825pN0F = (viewTreeOwners == null || (interfaceC6289nN0 = viewTreeOwners.a) == null) ? null : interfaceC6289nN0.f();
        if (c6825pN0F == null) {
            Cf3.e("No lifecycle owner exists");
            throw null;
        }
        c6825pN0F.f(this.e0);
        c6825pN0F.f(this);
        N9 n9 = this.p0;
        if (n9 != null) {
            C1713Qm.a.b(n9);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.M0);
        getViewTreeObserver().removeOnScrollChangedListener(this.N0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.O0);
        if (Build.VERSION.SDK_INT >= 31) {
            C0522Fa.a.a(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        b bVar = (b) getFocusOwner();
        C7416rb c7416rb = bVar.h;
        boolean z2 = c7416rb.P;
        C0751Hf0 c0751Hf0 = bVar.f;
        if (z2) {
            N83.a(c0751Hf0, true, true);
            return;
        }
        try {
            c7416rb.P = true;
            N83.a(c0751Hf0, true, true);
        } finally {
            C7416rb.f(c7416rb);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.y0.j(this.i1);
        this.w0 = null;
        G();
        if (this.u0 != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        C2507Yc1 c2507Yc1 = this.y0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                k(getRoot());
            }
            long jF = f(i);
            int i3 = (int) (jF >>> 32);
            int i4 = (int) (jF & 4294967295L);
            long jF2 = f(i2);
            int i5 = (int) (4294967295L & jF2);
            int iMin = Math.min((int) (jF2 >>> 32), 262142);
            int iMin2 = Reader.READ_DONE;
            int iMin3 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
            int iC = AbstractC5848li3.c(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            if (i4 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iC, i4);
            }
            long jA = AbstractC5848li3.a(Math.min(iC, i3), iMin2, iMin, iMin3);
            C5772lS c5772lS = this.w0;
            if (c5772lS == null) {
                this.w0 = new C5772lS(jA);
                this.x0 = false;
            } else if (!C5772lS.c(c5772lS.a, jA)) {
                this.x0 = true;
            }
            c2507Yc1.q(jA);
            c2507Yc1.l();
            setMeasuredDimension(getRoot().l0.r.O, getRoot().l0.r.P);
            if (this.u0 != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().l0.r.O, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().l0.r.P, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        N9 n9;
        if (viewStructure == null || (n9 = this.p0) == null) {
            return;
        }
        C1505Om c1505Om = C1505Om.a;
        C1921Sm c1921Sm = n9.b;
        int iA = c1505Om.a(viewStructure, c1921Sm.a.size());
        for (Map.Entry entry : c1921Sm.a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            AbstractC9355yo2.m(entry.getValue());
            ViewStructure viewStructureB = c1505Om.b(viewStructure, iA);
            if (viewStructureB != null) {
                C1609Pm c1609Pm = C1609Pm.a;
                c1609Pm.g(viewStructureB, c1609Pm.a(viewStructure), iIntValue);
                c1505Om.d(viewStructureB, iIntValue, n9.a.getContext().getPackageName(), null, null);
                c1609Pm.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // defpackage.InterfaceC9007xX
    public final void onResume(InterfaceC6289nN0 interfaceC6289nN0) {
        setShowLayoutBounds(H53.e());
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        EnumC8144uI0 enumC8144uI0;
        if (this.P) {
            EnumC8144uI0 enumC8144uI1 = EnumC8144uI0.O;
            if (i != 0) {
                enumC8144uI0 = i != 1 ? null : EnumC8144uI0.P;
            } else {
                enumC8144uI0 = enumC8144uI1;
            }
            if (enumC8144uI0 != null) {
                enumC8144uI1 = enumC8144uI0;
            }
            setLayoutDirection(enumC8144uI1);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        M02 m02;
        if (Build.VERSION.SDK_INT < 31 || (m02 = this.l1) == null) {
            return;
        }
        m02.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        ViewOnAttachStateChangeListenerC1457Oa viewOnAttachStateChangeListenerC1457Oa = this.e0;
        viewOnAttachStateChangeListenerC1457Oa.getClass();
        C1249Ma.a.c(viewOnAttachStateChangeListenerC1457Oa, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zE;
        this.V.a.setValue(Boolean.valueOf(z));
        this.k1 = true;
        super.onWindowFocusChanged(z);
        if (!z || getShowLayoutBounds() == (zE = H53.e())) {
            return;
        }
        setShowLayoutBounds(zE);
        j(getRoot());
    }

    public final void p(boolean z) {
        C5536ka c5536ka;
        C2507Yc1 c2507Yc1 = this.y0;
        if (c2507Yc1.b.o() || ((C8266uk1) c2507Yc1.e.P).m()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    c5536ka = this.i1;
                } finally {
                    Trace.endSection();
                }
            } else {
                c5536ka = null;
            }
            if (c2507Yc1.j(c5536ka)) {
                requestLayout();
            }
            c2507Yc1.a(false);
            if (this.l0) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.l0 = false;
            }
        }
    }

    public final void q(HI0 hi0, long j) {
        C2507Yc1 c2507Yc1 = this.y0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            c2507Yc1.k(hi0, j);
            if (!c2507Yc1.b.o()) {
                c2507Yc1.a(false);
                if (this.l0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.l0 = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void r(InterfaceC1339Mw1 interfaceC1339Mw1, boolean z) {
        ArrayList arrayList = this.i0;
        if (!z) {
            if (this.k0) {
                return;
            }
            arrayList.remove(interfaceC1339Mw1);
            ArrayList arrayList2 = this.j0;
            if (arrayList2 != null) {
                arrayList2.remove(interfaceC1339Mw1);
                return;
            }
            return;
        }
        if (!this.k0) {
            arrayList.add(interfaceC1339Mw1);
            return;
        }
        ArrayList arrayList3 = this.j0;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.j0 = arrayList3;
        }
        arrayList3.add(interfaceC1339Mw1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int iOrdinal = ((b) getFocusOwner()).f.R0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return super.requestFocus(i, rect);
        }
        if (iOrdinal != 3) {
            throw new C6288nN();
        }
        C6366nf0 c6366nf0I = I83.i(i);
        int i2 = c6366nf0I != null ? c6366nf0I.a : 7;
        Boolean boolC = ((b) getFocusOwner()).c(i2, rect != null ? Lf3.i(rect) : null, new C5268ja(i2, 0));
        if (boolC != null) {
            return boolC.booleanValue();
        }
        return false;
    }

    public final void s() {
        if (this.q0) {
            C3701dh2 c3701dh2 = getSnapshotObserver().a;
            synchronized (c3701dh2.f) {
                try {
                    C8266uk1 c8266uk1 = c3701dh2.f;
                    int i = c8266uk1.Q;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        C3433ch2 c3433ch2 = (C3433ch2) c8266uk1.O[i3];
                        c3433ch2.e();
                        if (!(c3433ch2.f.e != 0)) {
                            i2++;
                        } else if (i2 > 0) {
                            Object[] objArr = c8266uk1.O;
                            objArr[i3 - i2] = objArr[i3];
                        }
                    }
                    int i4 = i - i2;
                    Arrays.fill(c8266uk1.O, i4, i, (Object) null);
                    c8266uk1.Q = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.q0 = false;
        }
        C2089Uc c2089Uc = this.u0;
        if (c2089Uc != null) {
            e(c2089Uc);
        }
        while (this.e1.m()) {
            int i5 = this.e1.Q;
            for (int i6 = 0; i6 < i5; i6++) {
                Object[] objArr2 = this.e1.O;
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objArr2[i6];
                objArr2[i6] = null;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
            }
            this.e1.p(0, i5);
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.d0.h = j;
    }

    public final void setConfigurationChangeObserver(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.o0 = interfaceC0139Bi0;
    }

    public final void setContentCaptureManager$ui_release(ViewOnAttachStateChangeListenerC1457Oa viewOnAttachStateChangeListenerC1457Oa) {
        this.e0 = viewOnAttachStateChangeListenerC1457Oa;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r7v10, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void setCoroutineContext(PU pu) {
        int i;
        int i2;
        this.T = pu;
        AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) getRoot().k0.f;
        if (abstractC2902ai1 instanceof C3738dq2) {
            ((C3738dq2) abstractC2902ai1).S0();
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.O;
        if (!abstractC2902ai2.a0) {
            Cf3.d("visitSubtree called on an unattached node");
            throw null;
        }
        AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai2.T;
        HI0 hi0H = S03.h(abstractC2902ai1);
        int[] iArrCopyOf = new int[16];
        C8266uk1[] c8266uk1Arr = new C8266uk1[16];
        int i3 = 0;
        while (hi0H != null) {
            if (abstractC2902ai3 == null) {
                abstractC2902ai3 = (AbstractC2902ai1) hi0H.k0.f;
            }
            if ((abstractC2902ai3.R & 16) != 0) {
                while (abstractC2902ai3 != null) {
                    if ((abstractC2902ai3.Q & 16) != 0) {
                        ?? B = abstractC2902ai3;
                        ?? c8266uk1 = 0;
                        while (B != 0) {
                            if (B instanceof CJ1) {
                                CJ1 cj1 = (CJ1) B;
                                if (cj1 instanceof C3738dq2) {
                                    ((C3738dq2) cj1).S0();
                                }
                            } else if ((B.Q & 16) != 0 && (B instanceof AbstractC5260jY)) {
                                AbstractC2902ai1 abstractC2902ai4 = ((AbstractC5260jY) B).c0;
                                int i4 = 0;
                                B = B;
                                c8266uk1 = c8266uk1;
                                while (abstractC2902ai4 != null) {
                                    if ((abstractC2902ai4.Q & 16) != 0) {
                                        i4++;
                                        c8266uk1 = c8266uk1;
                                        if (i4 == 1) {
                                            B = abstractC2902ai4;
                                        } else {
                                            if (c8266uk1 == 0) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (B != 0) {
                                                c8266uk1.c(B);
                                                B = 0;
                                            }
                                            c8266uk1.c(abstractC2902ai4);
                                        }
                                    }
                                    abstractC2902ai4 = abstractC2902ai4.T;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                }
                                if (i4 == 1) {
                                }
                            }
                            B = S03.b(c8266uk1);
                        }
                    }
                    abstractC2902ai3 = abstractC2902ai3.T;
                }
            }
            C8266uk1 c8266uk1V = hi0H.v();
            if (!c8266uk1V.l()) {
                if (i3 >= iArrCopyOf.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                    c8266uk1Arr = (C8266uk1[]) Arrays.copyOf(c8266uk1Arr, c8266uk1Arr.length * 2);
                }
                iArrCopyOf[i3] = c8266uk1V.Q - 1;
                c8266uk1Arr[i3] = c8266uk1V;
                i3++;
            }
            if (i3 <= 0 || (i2 = iArrCopyOf[(i = i3 - 1)]) < 0) {
                hi0H = null;
            } else {
                if (i3 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()".toString());
                }
                C8266uk1 c8266uk2 = c8266uk1Arr[i];
                if (i2 > 0) {
                    iArrCopyOf[i] = i2 - 1;
                } else if (i2 == 0) {
                    c8266uk1Arr[i] = null;
                    i3--;
                }
                hi0H = (HI0) c8266uk2.O[i2];
            }
            abstractC2902ai3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.F0 = j;
    }

    public final void setOnViewTreeOwnersAvailable(InterfaceC0139Bi0 interfaceC0139Bi0) {
        C2860aa viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            interfaceC0139Bi0.k(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.L0 = interfaceC0139Bi0;
    }

    public void setShowLayoutBounds(boolean z) {
        this.t0 = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final C6298nP1 t() {
        if (isFocused()) {
            C0751Hf0 c0751Hf0H = W83.h(((b) getFocusOwner()).f);
            if (c0751Hf0H != null) {
                return W83.i(c0751Hf0H);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return I83.c(viewFindFocus);
        }
        return null;
    }

    public final void u(HI0 hi0) {
        C0106Ba c0106Ba = this.d0;
        c0106Ba.y = true;
        if (c0106Ba.t()) {
            c0106Ba.v(hi0);
        }
        ViewOnAttachStateChangeListenerC1457Oa viewOnAttachStateChangeListenerC1457Oa = this.e0;
        viewOnAttachStateChangeListenerC1457Oa.V = true;
        if (viewOnAttachStateChangeListenerC1457Oa.c() && viewOnAttachStateChangeListenerC1457Oa.W.add(hi0)) {
            viewOnAttachStateChangeListenerC1457Oa.X.s(UG2.a);
        }
    }

    public final void v(HI0 hi0, boolean z, boolean z2, boolean z3) {
        HI0 hi0S;
        HI0 hi0S2;
        MI0 mi0;
        II0 ii0;
        C2507Yc1 c2507Yc1 = this.y0;
        if (!z) {
            if (c2507Yc1.p(hi0, z2) && z3) {
                B(hi0);
                return;
            }
            return;
        }
        c2507Yc1.getClass();
        if (hi0.Q == null) {
            Cf3.d("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        OI0 oi0 = hi0.l0;
        int iC = AbstractC0094Ax.C(oi0.c);
        if (iC != 0) {
            if (iC == 1) {
                return;
            }
            if (iC != 2 && iC != 3) {
                if (iC != 4) {
                    throw new C6288nN();
                }
                if (!oi0.g || z2) {
                    oi0.g = true;
                    oi0.d = true;
                    if (hi0.u0) {
                        return;
                    }
                    boolean zB = AbstractC2894ag3.b(hi0.G(), Boolean.TRUE);
                    C7131qW2 c7131qW2 = c2507Yc1.b;
                    if ((zB || (oi0.g && (hi0.q() == 1 || !((mi0 = oi0.s) == null || (ii0 = mi0.f0) == null || !ii0.f())))) && ((hi0S = hi0.s()) == null || !hi0S.l0.g)) {
                        c7131qW2.b(hi0, true);
                    } else if ((hi0.F() || C2507Yc1.h(hi0)) && ((hi0S2 = hi0.s()) == null || !hi0S2.l0.d)) {
                        c7131qW2.b(hi0, false);
                    }
                    if (c2507Yc1.d || !z3) {
                        return;
                    }
                    B(hi0);
                    return;
                }
                return;
            }
        }
        c2507Yc1.h.c(new C2403Xc1(hi0, true, z2));
    }

    public final void x(HI0 hi0, boolean z, boolean z2) {
        C2507Yc1 c2507Yc1 = this.y0;
        if (!z) {
            c2507Yc1.getClass();
            int iC = AbstractC0094Ax.C(hi0.l0.c);
            if (iC == 0 || iC == 1 || iC == 2 || iC == 3) {
                return;
            }
            if (iC != 4) {
                throw new C6288nN();
            }
            OI0 oi0 = hi0.l0;
            if (!z2 && hi0.F() == oi0.r.h0 && (oi0.d || oi0.e)) {
                return;
            }
            oi0.e = true;
            oi0.f = true;
            if (!hi0.u0 && oi0.r.h0) {
                HI0 hi0S = hi0.s();
                if ((hi0S == null || !hi0S.l0.e) && (hi0S == null || !hi0S.l0.d)) {
                    c2507Yc1.b.b(hi0, false);
                }
                if (c2507Yc1.d) {
                    return;
                }
                B(null);
                return;
            }
            return;
        }
        c2507Yc1.getClass();
        int iC2 = AbstractC0094Ax.C(hi0.l0.c);
        if (iC2 != 0) {
            if (iC2 == 1) {
                return;
            }
            if (iC2 != 2) {
                if (iC2 == 3) {
                    return;
                }
                if (iC2 != 4) {
                    throw new C6288nN();
                }
            }
        }
        OI0 oi1 = hi0.l0;
        if ((oi1.g || oi1.h) && !z2) {
            return;
        }
        oi1.h = true;
        oi1.i = true;
        oi1.e = true;
        oi1.f = true;
        if (hi0.u0) {
            return;
        }
        HI0 hi0S2 = hi0.s();
        boolean zB = AbstractC2894ag3.b(hi0.G(), Boolean.TRUE);
        C7131qW2 c7131qW2 = c2507Yc1.b;
        if (zB && ((hi0S2 == null || !hi0S2.l0.g) && (hi0S2 == null || !hi0S2.l0.h))) {
            c7131qW2.b(hi0, true);
        } else if (hi0.F() && ((hi0S2 == null || !hi0S2.l0.e) && (hi0S2 == null || !hi0S2.l0.d))) {
            c7131qW2.b(hi0, false);
        }
        if (c2507Yc1.d) {
            return;
        }
        B(null);
    }

    public final void y() {
        C0106Ba c0106Ba = this.d0;
        c0106Ba.y = true;
        if (c0106Ba.t() && !c0106Ba.J) {
            c0106Ba.J = true;
            c0106Ba.l.post(c0106Ba.K);
        }
        ViewOnAttachStateChangeListenerC1457Oa viewOnAttachStateChangeListenerC1457Oa = this.e0;
        viewOnAttachStateChangeListenerC1457Oa.V = true;
        if (!viewOnAttachStateChangeListenerC1457Oa.c() || viewOnAttachStateChangeListenerC1457Oa.d0) {
            return;
        }
        viewOnAttachStateChangeListenerC1457Oa.d0 = true;
        viewOnAttachStateChangeListenerC1457Oa.Y.post(viewOnAttachStateChangeListenerC1457Oa.e0);
    }

    public final void z() {
        if (this.G0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.F0) {
            this.F0 = jCurrentAnimationTimeMillis;
            InterfaceC2681Zu interfaceC2681Zu = this.j1;
            float[] fArr = this.D0;
            interfaceC2681Zu.c(this, fArr);
            AbstractC6374ng3.c(fArr, this.E0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.B0;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.H0 = R73.a(f - iArr[0], f2 - iArr[1]);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    /* JADX INFO: renamed from: getAccessibilityManager, reason: merged with bridge method [inline-methods] */
    public K9 m5getAccessibilityManager() {
        return this.f0;
    }

    /* JADX INFO: renamed from: getClipboardManager, reason: merged with bridge method [inline-methods] */
    public U9 m6getClipboardManager() {
        return this.r0;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}

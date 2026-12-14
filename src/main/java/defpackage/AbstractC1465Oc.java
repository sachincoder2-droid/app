package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.input.nestedscroll.a;
import com.getmaya.android.R;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: Oc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1465Oc extends ViewGroup implements InterfaceC3191bn1, InterfaceC2820aQ, InterfaceC2483Xw1 {
    public final C1923Sm1 O;
    public final View P;
    public final InterfaceC1443Nw1 Q;
    public InterfaceC0035Ai0 R;
    public boolean S;
    public InterfaceC0035Ai0 T;
    public InterfaceC0035Ai0 U;
    public InterfaceC3170bi1 V;
    public InterfaceC0139Bi0 W;
    public GY a0;
    public InterfaceC0139Bi0 b0;
    public InterfaceC6289nN0 c0;
    public YX1 d0;
    public final C1361Nc e0;
    public final C1361Nc f0;
    public InterfaceC0139Bi0 g0;
    public final int[] h0;
    public int i0;
    public int j0;
    public final C6405no k0;
    public boolean l0;
    public final HI0 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1465Oc(Context context, AbstractC8175uQ abstractC8175uQ, int i, C1923Sm1 c1923Sm1, View view, InterfaceC1443Nw1 interfaceC1443Nw1) {
        super(context);
        int i2 = 2;
        int i3 = 1;
        int i4 = 0;
        this.O = c1923Sm1;
        this.P = view;
        this.Q = interfaceC1443Nw1;
        if (abstractC8175uQ != null) {
            LinkedHashMap linkedHashMap = FV2.a;
            setTag(R.id.androidx_compose_ui_view_composition_context, abstractC8175uQ);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        this.R = C7792t.o0;
        this.T = C7792t.n0;
        this.U = C7792t.m0;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        this.V = c2527Yh1;
        this.a0 = Y03.a();
        OL2 ol2 = (OL2) this;
        this.e0 = new C1361Nc(ol2, i3);
        this.f0 = new C1361Nc(ol2, i4);
        this.h0 = new int[2];
        this.i0 = Integer.MIN_VALUE;
        this.j0 = Integer.MIN_VALUE;
        this.k0 = new C6405no();
        HI0 hi0 = new HI0(3, 0, false);
        hi0.X = this;
        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(a.a(c2527Yh1, RB0.c, c1923Sm1), true, C3673dc.T);
        DJ1 dj1 = new DJ1();
        dj1.b = new C0946Jc(ol2, i3);
        OT1 ot1 = new OT1();
        OT1 ot2 = dj1.c;
        if (ot2 != null) {
            ot2.O = null;
        }
        dj1.c = ot1;
        ot1.O = dj1;
        setOnRequestDisallowInterceptTouchEvent$ui_release(ot1);
        InterfaceC3170bi1 interfaceC3170bi1D = androidx.compose.ui.layout.a.d(androidx.compose.ui.draw.a.a(interfaceC3170bi1B.k(dj1), new A1(ol2, hi0, ol2, i2)), new C0842Ic(ol2, hi0, i2));
        hi0.b0(this.V.k(interfaceC3170bi1D));
        this.W = new C1(11, hi0, interfaceC3170bi1D);
        hi0.X(this.a0);
        this.b0 = new I(hi0, 8);
        hi0.r0 = new C0842Ic(ol2, hi0, i4);
        hi0.s0 = new C0946Jc(ol2, i4);
        hi0.a0(new C1050Kc(ol2, hi0));
        this.m0 = hi0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2587Yw1 getSnapshotObserver() {
        if (isAttachedToWindow()) {
            return ((C6608oa) this.Q).getSnapshotObserver();
        }
        Cf3.d("Expected AndroidViewHolder to be attached when observing reads.");
        throw null;
    }

    public static final int k(AbstractC1465Oc abstractC1465Oc, int i, int i2, int i3) {
        abstractC1465Oc.getClass();
        if (i3 >= 0 || i == i2) {
            return View.MeasureSpec.makeMeasureSpec(AbstractC9316yf3.i(i3, i, i2), 1073741824);
        }
        if (i3 != -2 || i2 == Integer.MAX_VALUE) {
            return (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
    }

    @Override // defpackage.InterfaceC2483Xw1
    public final boolean D() {
        return isAttachedToWindow();
    }

    @Override // defpackage.InterfaceC2923an1
    public final void a(View view, View view2, int i, int i2) {
        C6405no c6405no = this.k0;
        if (i2 == 1) {
            c6405no.b = i;
        } else {
            c6405no.a = i;
        }
    }

    @Override // defpackage.InterfaceC2923an1
    public final void b(View view, int i) {
        C6405no c6405no = this.k0;
        if (i == 1) {
            c6405no.b = 0;
        } else {
            c6405no.a = 0;
        }
    }

    @Override // defpackage.InterfaceC2820aQ
    public final void c() {
        View view = this.P;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.T.a();
        }
    }

    @Override // defpackage.InterfaceC2820aQ
    public final void d() {
        this.U.a();
    }

    @Override // defpackage.InterfaceC2820aQ
    public final void e() {
        this.T.a();
        removeAllViewsInLayout();
    }

    @Override // defpackage.InterfaceC3191bn1
    public final void f(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.P.isNestedScrollingEnabled()) {
            float f = i;
            float f2 = -1;
            long jA = R73.a(f * f2, i2 * f2);
            long jA2 = R73.a(i3 * f2, i4 * f2);
            int i6 = i5 == 0 ? 1 : 2;
            C2235Vm1 c2235Vm1 = this.O.a;
            C2235Vm1 c2235Vm2 = null;
            if (c2235Vm1 != null && c2235Vm1.a0) {
                c2235Vm2 = (C2235Vm1) Wb3.b(c2235Vm1);
            }
            C2235Vm1 c2235Vm3 = c2235Vm2;
            long jS = c2235Vm3 != null ? c2235Vm3.S(i6, jA, jA2) : 0L;
            iArr[0] = AbstractC5957m73.a(C1935Sp1.e(jS));
            iArr[1] = AbstractC5957m73.a(C1935Sp1.f(jS));
        }
    }

    @Override // defpackage.InterfaceC2923an1
    public final void g(View view, int i, int i2, int i3, int i4, int i5) {
        if (this.P.isNestedScrollingEnabled()) {
            float f = i;
            float f2 = -1;
            long jA = R73.a(f * f2, i2 * f2);
            long jA2 = R73.a(i3 * f2, i4 * f2);
            int i6 = i5 == 0 ? 1 : 2;
            C2235Vm1 c2235Vm1 = this.O.a;
            C2235Vm1 c2235Vm2 = null;
            if (c2235Vm1 != null && c2235Vm1.a0) {
                c2235Vm2 = (C2235Vm1) Wb3.b(c2235Vm1);
            }
            C2235Vm1 c2235Vm3 = c2235Vm2;
            if (c2235Vm3 != null) {
                c2235Vm3.S(i6, jA, jA2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.h0;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final GY getDensity() {
        return this.a0;
    }

    public final View getInteropView() {
        return this.P;
    }

    public final HI0 getLayoutNode() {
        return this.m0;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final InterfaceC6289nN0 getLifecycleOwner() {
        return this.c0;
    }

    public final InterfaceC3170bi1 getModifier() {
        return this.V;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C6405no c6405no = this.k0;
        return c6405no.b | c6405no.a;
    }

    public final InterfaceC0139Bi0 getOnDensityChanged$ui_release() {
        return this.b0;
    }

    public final InterfaceC0139Bi0 getOnModifierChanged$ui_release() {
        return this.W;
    }

    public final InterfaceC0139Bi0 getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.g0;
    }

    public final InterfaceC0035Ai0 getRelease() {
        return this.U;
    }

    public final InterfaceC0035Ai0 getReset() {
        return this.T;
    }

    public final YX1 getSavedStateRegistryOwner() {
        return this.d0;
    }

    public final InterfaceC0035Ai0 getUpdate() {
        return this.R;
    }

    public final View getView() {
        return this.P;
    }

    @Override // defpackage.InterfaceC2923an1
    public final void h(int i, int i2, int i3, int[] iArr) {
        if (this.P.isNestedScrollingEnabled()) {
            float f = -1;
            long jA = R73.a(i * f, i2 * f);
            int i4 = i3 == 0 ? 1 : 2;
            C2235Vm1 c2235Vm1 = this.O.a;
            C2235Vm1 c2235Vm2 = null;
            if (c2235Vm1 != null && c2235Vm1.a0) {
                c2235Vm2 = (C2235Vm1) Wb3.b(c2235Vm1);
            }
            long jS0 = c2235Vm2 != null ? c2235Vm2.s0(i4, jA) : 0L;
            iArr[0] = AbstractC5957m73.a(C1935Sp1.e(jS0));
            iArr[1] = AbstractC5957m73.a(C1935Sp1.f(jS0));
        }
    }

    @Override // defpackage.InterfaceC2923an1
    public final boolean i(View view, View view2, int i, int i2) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.l0) {
            this.m0.y();
            return null;
        }
        this.P.postOnAnimation(new RunnableC6072ma(1, this.f0));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.P.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e0.a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.l0) {
            this.m0.y();
        } else {
            this.P.postOnAnimation(new RunnableC6072ma(1, this.f0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0075 A[Catch: all -> 0x0095, LOOP:1: B:12:0x0035->B:22:0x0075, LOOP_END, TryCatch #0 {all -> 0x0095, blocks: (B:4:0x000e, B:6:0x0016, B:23:0x007a, B:27:0x0084, B:29:0x0087, B:34:0x0097, B:31:0x008c, B:9:0x0029, B:12:0x0035, B:14:0x004a, B:16:0x0056, B:18:0x0060, B:19:0x006d, B:22:0x0075, B:35:0x009b), top: B:40:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:47:0x007a A[EDGE_INSN: B:47:0x007a->B:23:0x007a BREAK  A[LOOP:1: B:12:0x0035->B:22:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        C3701dh2 c3701dh2 = getSnapshotObserver().a;
        synchronized (c3701dh2.f) {
            try {
                C8266uk1 c8266uk1 = c3701dh2.f;
                int i2 = c8266uk1.Q;
                int i3 = 0;
                int i4 = 0;
                while (i3 < i2) {
                    C3433ch2 c3433ch2 = (C3433ch2) c8266uk1.O[i3];
                    C2431Xj1 c2431Xj1 = (C2431Xj1) c3433ch2.f.g(this);
                    if (c2431Xj1 == null) {
                        i = i3;
                    } else {
                        Object[] objArr = c2431Xj1.b;
                        int[] iArr = c2431Xj1.c;
                        long[] jArr = c2431Xj1.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j = jArr[i5];
                                i = i3;
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8;
                                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        if ((j & 255) < 128) {
                                            int i9 = (i5 << 3) + i8;
                                            Object obj = objArr[i9];
                                            int i10 = iArr[i9];
                                            c3433ch2.d(this, obj);
                                            i6 = 8;
                                        }
                                        j >>= i6;
                                    }
                                    if (i7 != i6) {
                                        break;
                                    }
                                    if (i5 != length) {
                                        break;
                                    }
                                    i5++;
                                    i3 = i;
                                } else if (i5 != length) {
                                    break;
                                    break;
                                } else {
                                    i5++;
                                    i3 = i;
                                }
                            }
                        } else {
                            i = i3;
                        }
                    }
                    if (!(c3433ch2.f.e != 0)) {
                        i4++;
                    } else if (i4 > 0) {
                        Object[] objArr2 = c8266uk1.O;
                        objArr2[i - i4] = objArr2[i];
                    }
                    i3 = i + 1;
                }
                int i11 = i2 - i4;
                Arrays.fill(c8266uk1.O, i11, i2, (Object) null);
                c8266uk1.Q = i11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.P.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.P;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.i0 = i;
        this.j0 = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.P.isNestedScrollingEnabled()) {
            return false;
        }
        AbstractC5030if3.f(this.O.c(), null, 0, new C1154Lc(z, this, AbstractC4495gf3.a(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.P.isNestedScrollingEnabled()) {
            return false;
        }
        AbstractC5030if3.f(this.O.c(), null, 0, new C1257Mc(this, AbstractC4495gf3.a(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.g0;
        if (interfaceC0139Bi0 != null) {
            interfaceC0139Bi0.k(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(GY gy) {
        if (gy != this.a0) {
            this.a0 = gy;
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.b0;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(gy);
            }
        }
    }

    public final void setLifecycleOwner(InterfaceC6289nN0 interfaceC6289nN0) {
        if (interfaceC6289nN0 != this.c0) {
            this.c0 = interfaceC6289nN0;
            AbstractC8244uf3.d(this, interfaceC6289nN0);
        }
    }

    public final void setModifier(InterfaceC3170bi1 interfaceC3170bi1) {
        if (interfaceC3170bi1 != this.V) {
            this.V = interfaceC3170bi1;
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.W;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(interfaceC3170bi1);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b0 = interfaceC0139Bi0;
    }

    public final void setOnModifierChanged$ui_release(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.W = interfaceC0139Bi0;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.g0 = interfaceC0139Bi0;
    }

    public final void setRelease(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.U = interfaceC0035Ai0;
    }

    public final void setReset(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.T = interfaceC0035Ai0;
    }

    public final void setSavedStateRegistryOwner(YX1 yx1) {
        if (yx1 != this.d0) {
            this.d0 = yx1;
            AbstractC8780wf3.c(this, yx1);
        }
    }

    public final void setUpdate(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.R = interfaceC0035Ai0;
        this.S = true;
        this.e0.a();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}

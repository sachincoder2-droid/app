package defpackage;

import android.R;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public class RF0 implements QF0, InterfaceC7062qF1, InterfaceC1906Si0, InterfaceC9329yi1, E92, InterfaceC4673hK2, ES1, InterfaceC3215bt1, InterfaceC2467Xs1, InterfaceC1004Jq1, V43, InterfaceC2241Vo {
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ RF0(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    private final void D(Throwable th) {
    }

    public void A(long j) {
        ((HashMap) this.P).remove(Long.valueOf(j));
    }

    @Override // defpackage.QF0
    public int B(KeyEvent keyEvent) {
        C7596sF0 c7596sF0 = new C7596sF0(keyEvent);
        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.P;
        if (!((Boolean) interfaceC0139Bi0.k(c7596sF0)).booleanValue() || !keyEvent.isShiftPressed()) {
            if (((Boolean) interfaceC0139Bi0.k(new C7596sF0(keyEvent))).booleanValue()) {
                long jG = AbstractC7864tF0.g(keyEvent);
                if (!(C3580dF0.a(jG, OU0.b) ? true : C3580dF0.a(jG, OU0.q))) {
                    if (!C3580dF0.a(jG, OU0.d)) {
                        if (!C3580dF0.a(jG, OU0.f)) {
                            if (C3580dF0.a(jG, OU0.a)) {
                                return 26;
                            }
                            if (!C3580dF0.a(jG, OU0.e)) {
                                return C3580dF0.a(jG, OU0.g) ? 46 : 0;
                            }
                        }
                        return 19;
                    }
                    return 18;
                }
                return 17;
            }
            if (keyEvent.isCtrlPressed()) {
                return 0;
            }
            if (keyEvent.isShiftPressed()) {
                long jA = Fg3.a(keyEvent.getKeyCode());
                if (C3580dF0.a(jA, OU0.i)) {
                    return 27;
                }
                if (C3580dF0.a(jA, OU0.j)) {
                    return 28;
                }
                if (C3580dF0.a(jA, OU0.k)) {
                    return 29;
                }
                if (C3580dF0.a(jA, OU0.l)) {
                    return 30;
                }
                if (C3580dF0.a(jA, OU0.m)) {
                    return 31;
                }
                if (C3580dF0.a(jA, OU0.n)) {
                    return 32;
                }
                if (C3580dF0.a(jA, OU0.o)) {
                    return 39;
                }
                if (C3580dF0.a(jA, OU0.p)) {
                    return 40;
                }
                if (!C3580dF0.a(jA, OU0.q)) {
                    return 0;
                }
            } else {
                long jA2 = Fg3.a(keyEvent.getKeyCode());
                if (C3580dF0.a(jA2, OU0.i)) {
                    return 1;
                }
                if (C3580dF0.a(jA2, OU0.j)) {
                    return 2;
                }
                if (C3580dF0.a(jA2, OU0.k)) {
                    return 11;
                }
                if (C3580dF0.a(jA2, OU0.l)) {
                    return 12;
                }
                if (C3580dF0.a(jA2, OU0.m)) {
                    return 13;
                }
                if (C3580dF0.a(jA2, OU0.n)) {
                    return 14;
                }
                if (C3580dF0.a(jA2, OU0.o)) {
                    return 7;
                }
                if (C3580dF0.a(jA2, OU0.p)) {
                    return 8;
                }
                if (C3580dF0.a(jA2, OU0.r)) {
                    return 44;
                }
                if (C3580dF0.a(jA2, OU0.s)) {
                    return 20;
                }
                if (C3580dF0.a(jA2, OU0.t)) {
                    return 21;
                }
                if (!C3580dF0.a(jA2, OU0.u)) {
                    if (!C3580dF0.a(jA2, OU0.v)) {
                        if (!C3580dF0.a(jA2, OU0.w)) {
                            return C3580dF0.a(jA2, OU0.x) ? 45 : 0;
                        }
                        return 17;
                    }
                    return 19;
                }
            }
            return 18;
        }
        if (!C3580dF0.a(Fg3.a(keyEvent.getKeyCode()), OU0.g)) {
            return 0;
        }
        return 47;
    }

    public void C() {
        View view = (View) this.P;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public C7416rb E(YJ1 yj1, PJ1 pj1) {
        Object obj;
        boolean z;
        long j;
        long j2;
        List list = (List) yj1.P;
        C9252yR0 c9252yR0 = new C9252yR0(list.size());
        int size = list.size();
        int i = 0;
        while (i < size) {
            BJ1 bj1 = (BJ1) list.get(i);
            long j3 = bj1.a;
            C9252yR0 c9252yR1 = (C9252yR0) this.P;
            int iP = AbstractC6190n03.p(c9252yR1.P, c9252yR1.R, j3);
            if (iP < 0 || (obj = c9252yR1.Q[iP]) == Y43.a) {
                obj = null;
            }
            AJ1 aj1 = (AJ1) obj;
            if (aj1 == null) {
                j2 = bj1.b;
                j = bj1.d;
                z = false;
            } else {
                long jC = ((C6608oa) pj1).C(aj1.b);
                long j4 = aj1.a;
                z = aj1.c;
                j = jC;
                j2 = j4;
            }
            long j5 = bj1.k;
            ArrayList arrayList = (ArrayList) bj1.i;
            long j6 = bj1.a;
            c9252yR0.c(j6, new C9489zJ1(j6, bj1.b, bj1.d, bj1.e, bj1.f, j2, j, z, bj1.g, arrayList, bj1.j, j5));
            long j7 = bj1.a;
            boolean z2 = bj1.e;
            if (z2) {
                c9252yR1.c(j7, new AJ1(bj1.b, bj1.c, z2));
            } else {
                c9252yR1.d(j7);
            }
            i++;
            list = list;
        }
        return new C7416rb(c9252yR0, yj1);
    }

    public boolean F(Object obj, Object obj2) {
        C4249fk1 c4249fk1 = (C4249fk1) this.P;
        Object objE = c4249fk1.e(obj);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof C5319jk1)) {
            if (!objE.equals(obj2)) {
                return false;
            }
            c4249fk1.g(obj);
            return true;
        }
        C5319jk1 c5319jk1 = (C5319jk1) objE;
        boolean zJ = c5319jk1.j(obj2);
        if (zJ && c5319jk1.g()) {
            c4249fk1.g(obj);
        }
        return zJ;
    }

    public void G(Object obj) {
        boolean zG;
        C4249fk1 c4249fk1 = (C4249fk1) this.P;
        long[] jArr = c4249fk1.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = c4249fk1.b[i4];
                        Object obj3 = c4249fk1.c[i4];
                        if (obj3 instanceof C5319jk1) {
                            C5319jk1 c5319jk1 = (C5319jk1) obj3;
                            c5319jk1.j(obj);
                            zG = c5319jk1.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            c4249fk1.h(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public void H() {
        View viewFindViewById;
        View view = (View) this.P;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new RunnableC1963Sw1(viewFindViewById, 7));
    }

    public void I(C6775pA2 c6775pA2, long j, boolean z, S22 s22) {
        ((C4901iA2) this.P).r(SA2.b(C4901iA2.c((C4901iA2) this.P, c6775pA2, j, z, false, s22, false)) ? EnumC6410np0.Q : EnumC6410np0.P);
    }

    public void J(int i, int i2) {
        ((C3528d33) this.P).p(i, (i2 >> 31) ^ (i2 + i2));
    }

    public void K(int i, long j) {
        ((C3528d33) this.P).r(i, (j >> 63) ^ (j + j));
    }

    public void L(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((C3528d33) this.P).n(i, (String) list.get(i2));
        }
    }

    public void M(int i, int i2) {
        ((C3528d33) this.P).p(i, i2);
    }

    public void N(int i, long j) {
        ((C3528d33) this.P).r(i, j);
    }

    public void O(int i, boolean z) {
        C3528d33 c3528d33 = (C3528d33) this.P;
        c3528d33.q(i << 3);
        c3528d33.e(z ? (byte) 1 : (byte) 0);
    }

    public void P(int i, X23 x23) {
        ((C3528d33) this.P).g(i, x23);
    }

    public void Q(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((C3528d33) this.P).g(i, (X23) list.get(i2));
        }
    }

    public void R(int i, double d) {
        ((C3528d33) this.P).j(i, Double.doubleToRawLongBits(d));
    }

    public void S(int i, int i2) {
        ((C3528d33) this.P).l(i, i2);
    }

    public void T(int i, int i2) {
        ((C3528d33) this.P).h(i, i2);
    }

    public void U(int i, long j) {
        ((C3528d33) this.P).j(i, j);
    }

    public void V(float f, int i) {
        ((C3528d33) this.P).h(i, Float.floatToRawIntBits(f));
    }

    public void W(int i, Object obj, T53 t53) {
        C3528d33 c3528d33 = (C3528d33) this.P;
        c3528d33.o(i, 3);
        t53.c((AbstractC7539s23) obj, c3528d33.a);
        c3528d33.o(i, 4);
    }

    public void X(int i, int i2) {
        ((C3528d33) this.P).l(i, i2);
    }

    public void Y(int i, long j) {
        ((C3528d33) this.P).r(i, j);
    }

    public void Z(int i, Object obj, T53 t53) {
        AbstractC7539s23 abstractC7539s23 = (AbstractC7539s23) obj;
        C3528d33 c3528d33 = (C3528d33) this.P;
        c3528d33.q((i << 3) | 2);
        c3528d33.q(abstractC7539s23.b(t53));
        t53.c(abstractC7539s23, c3528d33.a);
    }

    @Override // defpackage.InterfaceC4673hK2, defpackage.InterfaceC4137fK2
    public boolean a() {
        ((C6956pr2) this.P).getClass();
        return false;
    }

    public void a0(int i, Object obj) {
        boolean z = obj instanceof X23;
        C3528d33 c3528d33 = (C3528d33) this.P;
        if (z) {
            c3528d33.q(11);
            c3528d33.p(2, i);
            c3528d33.g(3, (X23) obj);
            c3528d33.q(12);
            return;
        }
        c3528d33.q(11);
        c3528d33.p(2, i);
        c3528d33.q(26);
        W33 w33 = (W33) ((AbstractC7539s23) obj);
        c3528d33.q(w33.c());
        w33.l(c3528d33);
        c3528d33.q(12);
    }

    @Override // defpackage.InterfaceC4137fK2
    public long b(AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return ((C6956pr2) this.P).b(abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
    }

    public void b0(int i, int i2) {
        ((C3528d33) this.P).h(i, i2);
    }

    @Override // defpackage.InterfaceC9329yi1
    public void c() {
    }

    public void c0(int i, long j) {
        ((C3528d33) this.P).j(i, j);
    }

    @Override // defpackage.InterfaceC9329yi1
    public boolean d(long j, S22 s22) {
        C3875eM0 c3875eM0;
        C4901iA2 c4901iA2 = (C4901iA2) this.P;
        if (!c4901iA2.j() || c4901iA2.l().a.O.length() == 0 || (c3875eM0 = c4901iA2.d) == null || c3875eM0.d() == null) {
            return false;
        }
        C0335Df0 c0335Df0 = c4901iA2.j;
        if (c0335Df0 != null) {
            c0335Df0.b();
        }
        c4901iA2.m = j;
        c4901iA2.r = -1;
        c4901iA2.h(true);
        I(c4901iA2.l(), c4901iA2.m, true, s22);
        return true;
    }

    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        switch (this.O) {
            case 8:
                VO1 vo1 = (VO1) this.P;
                vo1.h(vo1.O);
                break;
            case TYPE_UINT32_VALUE:
                C0377Dp2 c0377Dp2 = (C0377Dp2) obj;
                c0377Dp2.getClass();
                KX kx = (KX) ((C2231Vl1) this.P).P;
                if (!kx.e.get()) {
                    kx.b(new M7(24, kx, c0377Dp2), new Z9(c0377Dp2, 20));
                } else {
                    c0377Dp2.close();
                }
                break;
            case TYPE_ENUM_VALUE:
                break;
            case TYPE_SINT64_VALUE:
                break;
            default:
                ((CountDownLatch) this.P).countDown();
                break;
        }
    }

    @Override // defpackage.InterfaceC7062qF1
    public InputConnection f(EditorInfo editorInfo) {
        return new JQ1(((InterfaceC7062qF1) this.P).f(editorInfo), false);
    }

    @Override // defpackage.InterfaceC1004Jq1
    public void g() {
        ((CountDownLatch) this.P).countDown();
    }

    @Override // defpackage.InterfaceC2241Vo
    public int h() {
        return ((Yi3) this.P).O;
    }

    @Override // defpackage.InterfaceC2241Vo
    public Rect i() {
        Point[] pointArr = ((Yi3) this.P).S;
        if (pointArr == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : pointArr) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // defpackage.InterfaceC2241Vo
    public String k() {
        return ((Yi3) this.P).Q;
    }

    @Override // defpackage.InterfaceC2241Vo
    public int l() {
        return ((Yi3) this.P).T;
    }

    @Override // defpackage.InterfaceC2241Vo
    public Point[] m() {
        return ((Yi3) this.P).S;
    }

    @Override // defpackage.E92
    public AbstractC2959aw1 n(long j, EnumC8144uI0 enumC8144uI0, GY gy) {
        return new C2479Xv1((InterfaceC0620Fy1) this.P);
    }

    @Override // defpackage.InterfaceC9329yi1
    public boolean o(long j, S22 s22) {
        C3875eM0 c3875eM0;
        C4901iA2 c4901iA2 = (C4901iA2) this.P;
        if (!c4901iA2.j() || c4901iA2.l().a.O.length() == 0 || (c3875eM0 = c4901iA2.d) == null || c3875eM0.d() == null) {
            return false;
        }
        I(c4901iA2.l(), j, false, s22);
        return true;
    }

    @Override // defpackage.InterfaceC1906Si0
    public void p(Throwable th) {
        C2668Zq2 c2668Zq2;
        switch (this.O) {
            case 8:
                VO1 vo1 = (VO1) this.P;
                Re3.f("In-progress recording shouldn't be null", vo1.n != null);
                if (vo1.n.Y) {
                    return;
                }
                Objects.toString(th);
                vo1.h(vo1.y == null ? 8 : 6);
                return;
            case TYPE_UINT32_VALUE:
                return;
            case TYPE_ENUM_VALUE:
                C2668Zq2 c2668Zq3 = (C2668Zq2) this.P;
                c2668Zq3.m();
                C4561gv1 c4561gv1 = c2668Zq3.b;
                Iterator it = c4561gv1.m().iterator();
                while (it.hasNext() && (c2668Zq2 = (C2668Zq2) it.next()) != c2668Zq3) {
                    c2668Zq2.m();
                }
                synchronized (c4561gv1.b) {
                    ((LinkedHashSet) c4561gv1.e).remove(c2668Zq3);
                    break;
                }
                return;
            default:
                ((C5207jK2) this.P).i();
                return;
        }
    }

    @Override // defpackage.V43
    public C8626w53 q(Class cls) {
        for (int i = 0; i < 2; i++) {
            V43 v43 = ((V43[]) this.P)[i];
            if (v43.w(cls)) {
                return v43.q(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed r(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return ((C6956pr2) this.P).r(j, abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed t(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return ((C6956pr2) this.P).t(j, abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed u(AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return ((C6956pr2) this.P).u(abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
    }

    @Override // defpackage.ES1
    public void v(Object obj, Object obj2) {
        BinderC4733hZ2 binderC4733hZ2 = new BinderC4733hZ2((C2272Vv2) obj2, 1);
        UY2 uy2 = (UY2) ((C5803lZ2) obj).q();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(uy2.c);
        IY2.d(parcelObtain, binderC4733hZ2);
        IY2.c(parcelObtain, (C9039xe) this.P);
        parcelObtain.writeStrongBinder(null);
        uy2.a(parcelObtain, 2);
    }

    @Override // defpackage.V43
    public boolean w(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((V43[]) this.P)[i].w(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC2467Xs1
    public void x(Exception exc) {
        ((CountDownLatch) this.P).countDown();
    }

    public void y(Object obj, Object obj2) {
        C4249fk1 c4249fk1 = (C4249fk1) this.P;
        int iD = c4249fk1.d(obj);
        boolean z = iD < 0;
        Object obj3 = z ? null : c4249fk1.c[iD];
        if (obj3 != null) {
            if (obj3 instanceof C5319jk1) {
                ((C5319jk1) obj3).a(obj2);
            } else if (obj3 != obj2) {
                C5319jk1 c5319jk1 = new C5319jk1();
                c5319jk1.a(obj3);
                c5319jk1.a(obj2);
                obj2 = c5319jk1;
            }
            obj2 = obj3;
        }
        if (!z) {
            c4249fk1.c[iD] = obj2;
            return;
        }
        int i = ~iD;
        c4249fk1.b[i] = obj;
        c4249fk1.c[i] = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0179  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:153:0x020b  */
    public void z(byte[] bArr) {
        C6372ng1 c6372ng1;
        C6372ng1 c6372ng2;
        int i;
        int i2;
        int i3;
        long j;
        boolean z;
        String str;
        boolean z2 = (C9238yN2.F() && C9238yN2.y() && !AbstractC2894ag3.b(C9238yN2.J(), "everyone")) ? false : true;
        C6104mg1 c6104mg1 = z2 ? null : C9238yN2.x;
        if (c6104mg1 != null) {
            C9238yN2 c9238yN2 = C9238yN2.a;
            c6372ng1 = new C6372ng1(c6104mg1.a, c6104mg1.c ? C9238yN2.q(C9238yN2.J()).equals("boss") ? c6104mg1.b.equals("boss") : true ? 1 : 2 : 3, c6104mg1.d, c6104mg1.e, c6104mg1.f, c6104mg1.g, c6104mg1.h, c6104mg1.i);
        } else {
            c6372ng1 = null;
        }
        C6908pg1 c6908pg1 = (C6908pg1) this.P;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC0139Bi0 interfaceC0139Bi0 = c6908pg1.a;
        if (z2) {
            if (c6908pg1.g > 0) {
                c6908pg1.b(jCurrentTimeMillis, "inert", null);
            }
            c6908pg1.e = 0L;
            while (!c6908pg1.c.isEmpty()) {
                c6908pg1.e();
            }
            interfaceC0139Bi0.k(bArr);
            return;
        }
        C8791wi c8791wi = c6908pg1.c;
        if (c6372ng1 != null) {
            long j2 = c6908pg1.f;
            long j3 = c6372ng1.a;
            if (j3 != j2) {
                c6908pg1.f = j3;
                if (c6372ng1.b == 2 && c6372ng1.c && c6372ng1.h) {
                    float f = c6372ng1.e;
                    if (f > 0.0f && f < 1.0f && jCurrentTimeMillis - j3 <= 4000) {
                        c6908pg1.b.k(AbstractC2951au1.f((long) (f * 1000.0f), "GUARD gate hold short-stranger speech_ms=", " -> undecided"));
                    }
                }
                if (c6908pg1.g > 0) {
                    int i4 = c6372ng1.b;
                    if (i4 == 2 && c6372ng1.c && c6372ng1.h) {
                        float f2 = c6372ng1.e;
                        if (f2 > 0.0f && f2 < 1.0f) {
                            i4 = 3;
                        }
                    }
                    int iC = AbstractC0094Ax.C(i4);
                    if (iC != 0) {
                        if (iC == 1) {
                            c6908pg1.d(3);
                            c6908pg1.b(jCurrentTimeMillis, "other", c6372ng1);
                        } else if (iC == 2) {
                            c6908pg1.b(jCurrentTimeMillis, "unsure", c6372ng1);
                        }
                        c6372ng2 = c6372ng1;
                    } else {
                        long j4 = c6372ng1.f;
                        boolean z3 = j4 > 0;
                        long j5 = j4 - 250;
                        long j6 = c6372ng1.d;
                        long j7 = j6 > 0 ? j6 + 250 : Long.MAX_VALUE;
                        while (true) {
                            if (!(!c8791wi.isEmpty())) {
                                c6372ng2 = c6372ng1;
                                break;
                            }
                            C5568kg1 c5568kg1 = (C5568kg1) c8791wi.first();
                            if (c5568kg1.c != 3) {
                                c6908pg1.e();
                            } else {
                                c6372ng2 = c6372ng1;
                                if (z3) {
                                    long j8 = c5568kg1.a;
                                    if (j8 <= j5) {
                                        c6908pg1.a();
                                    } else if (j8 - c5568kg1.a() >= j7 && !c6372ng2.g) {
                                        break;
                                    } else {
                                        c6908pg1.e();
                                    }
                                } else {
                                    c6908pg1.a();
                                }
                                c6372ng1 = c6372ng2;
                            }
                        }
                        if (c8791wi.isEmpty()) {
                            if (z3) {
                                str = "owner";
                            } else {
                                str = "owner_untied";
                            }
                            c6908pg1.b(jCurrentTimeMillis, str, c6372ng2);
                        } else {
                            Iterator it = c8791wi.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    if (z3) {
                                        str = "owner";
                                    } else {
                                        str = "owner_untied";
                                    }
                                    c6908pg1.b(jCurrentTimeMillis, str, c6372ng2);
                                } else if (((C5568kg1) it.next()).c == 3) {
                                    c6908pg1.f(jCurrentTimeMillis, "owner_part", c6372ng2);
                                    c6908pg1.g = jCurrentTimeMillis;
                                }
                            }
                        }
                    }
                } else {
                    c6372ng2 = c6372ng1;
                }
            } else {
                c6372ng2 = c6372ng1;
            }
        } else {
            c6372ng2 = c6372ng1;
        }
        long j9 = c6908pg1.g;
        if (j9 > 0 && jCurrentTimeMillis - j9 >= 5000) {
            c6908pg1.b(jCurrentTimeMillis, "bound", null);
        }
        if (c6372ng2 != null) {
            i = c6372ng2.b;
            if (i == 2 && c6372ng2.c && c6372ng2.h) {
                float f3 = c6372ng2.e;
                if (f3 > 0.0f && f3 < 1.0f) {
                    i = 3;
                }
            }
        } else {
            i = 3;
        }
        boolean z4 = (i == 3 || c6372ng2 == null || jCurrentTimeMillis - c6372ng2.a > 4000) ? false : true;
        if (z4) {
            c6908pg1.e = 0L;
        } else if (c6908pg1.e == 0) {
            c6908pg1.e = jCurrentTimeMillis;
        }
        if (z4 && i == 1) {
            i2 = 2;
            i3 = 1;
        } else if (z4) {
            i2 = 2;
            i3 = 2;
        } else if (jCurrentTimeMillis - c6908pg1.e >= 2000) {
            i2 = 2;
            i3 = 1;
        } else {
            i2 = 2;
            i3 = 3;
        }
        if (i3 != i2 || c6908pg1.g > 0) {
            j = 0;
        } else {
            c6908pg1.g = jCurrentTimeMillis;
            c6908pg1.d(3);
            Iterator it2 = c8791wi.iterator();
            long jA = 0;
            while (it2.hasNext()) {
                jA += ((C5568kg1) it2.next()).a();
            }
            c6908pg1.h = jA;
            j = 0;
            c6908pg1.i = 0L;
            c6908pg1.j = 0L;
        }
        if (c6908pg1.g <= j) {
            if (AbstractC6640og1.a[AbstractC0094Ax.C(i3)] != 1) {
                c6908pg1.c(bArr, jCurrentTimeMillis, 2);
                return;
            }
            for (boolean z5 = true; c6908pg1.c.isEmpty() ^ z5; z5 = true) {
                c6908pg1.e();
            }
            interfaceC0139Bi0.k(bArr);
            return;
        }
        int iC2 = AbstractC0094Ax.C(i3);
        if (iC2 != 0) {
            z = true;
            if (iC2 == 1) {
                c6908pg1.d(3);
                c6908pg1.c(bArr, jCurrentTimeMillis, 3);
            } else if (iC2 == 2) {
                c6908pg1.c(bArr, jCurrentTimeMillis, 2);
            }
        } else {
            z = true;
            c6908pg1.d(1);
            c6908pg1.c(bArr, jCurrentTimeMillis, 1);
        }
        while (true) {
            C8791wi c8791wi2 = c6908pg1.c;
            if (!(c8791wi2.isEmpty() ^ z) || ((C5568kg1) c8791wi2.first()).c != z) {
                return;
            } else {
                c6908pg1.e();
            }
        }
    }

    public /* synthetic */ RF0(C3929eZ2 c3929eZ2, C9039xe c9039xe) {
        this.O = 20;
        this.P = c9039xe;
    }

    public RF0(C3528d33 c3528d33) {
        this.O = 22;
        Charset charset = AbstractC5674l43.a;
        this.P = c3528d33;
        c3528d33.a = this;
    }

    public RF0(C2862aa1 c2862aa1) {
        this.O = 4;
        this.P = new C6908pg1(c2862aa1, new C8840wu(1, 9));
        new C8791wi();
    }

    public RF0(int i) {
        this.O = i;
        switch (i) {
            case 1:
                this.P = new C8266uk1(new HJ0[16]);
                break;
            case 3:
                this.P = new HashMap();
                break;
            case 6:
                this.P = new C9252yR0((Object) null);
                break;
            case 9:
                this.P = new LinkedHashSet();
                break;
            case 10:
                this.P = BY1.d();
                break;
            case 21:
                this.P = new CountDownLatch(1);
                break;
            default:
                this.P = SF0.V;
                break;
        }
    }

    public RF0(float f, float f2, AbstractC0430Ed abstractC0430Ed) {
        InterfaceC0534Fd c1563Pa1;
        this.O = 17;
        if (abstractC0430Ed != null) {
            c1563Pa1 = new C0724Gy1(f, f2, abstractC0430Ed);
        } else {
            c1563Pa1 = new C1563Pa1(f, f2);
        }
        this.P = new C6956pr2(c1563Pa1);
    }
}

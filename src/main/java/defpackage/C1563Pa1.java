package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.view.View;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: Pa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1563Pa1 implements InterfaceC6324nW, GK1, LL1, InterfaceC1906Si0, InterfaceC9143y2, InterfaceC0534Fd, ES1, InterfaceC3215bt1, InterfaceC6944po2, InterfaceC2241Vo {
    public final /* synthetic */ int O;
    public Object P;

    public /* synthetic */ C1563Pa1(int i, boolean z) {
        this.O = i;
    }

    public String A(String str) {
        return ((C3816e8) this.P).a("sayWrap", new C5911ly1("text", str));
    }

    public void B(X23 x23) {
        if (!x23.j()) {
            if (!(x23 instanceof Q53)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(x23.getClass())));
            }
            Q53 q53 = (Q53) x23;
            B(q53.R);
            B(q53.S);
            return;
        }
        int iBinarySearch = Arrays.binarySearch(Q53.V, x23.g());
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        ArrayDeque arrayDeque = (ArrayDeque) this.P;
        int iV = Q53.v(iBinarySearch + 1);
        if (arrayDeque.isEmpty() || ((X23) arrayDeque.peek()).g() >= iV) {
            arrayDeque.push(x23);
            return;
        }
        int iV2 = Q53.v(iBinarySearch);
        X23 q54 = (X23) arrayDeque.pop();
        while (!arrayDeque.isEmpty() && ((X23) arrayDeque.peek()).g() < iV2) {
            q54 = new Q53((X23) arrayDeque.pop(), q54);
        }
        Q53 q55 = new Q53(q54, x23);
        while (!arrayDeque.isEmpty()) {
            int iBinarySearch2 = Arrays.binarySearch(Q53.V, q55.Q);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((X23) arrayDeque.peek()).g() >= Q53.v(iBinarySearch2 + 1)) {
                break;
            } else {
                q55 = new Q53((X23) arrayDeque.pop(), q55);
            }
        }
        arrayDeque.push(q55);
    }

    @Override // defpackage.GK1
    public void a(C1105Kp2 c1105Kp2) {
        XK1 c1520Op2;
        boolean zG = AbstractC3672db3.g();
        WK1 wk1 = (WK1) this.P;
        if (!zG) {
            AbstractC4986iW.i(wk1.getContext()).execute(new RunnableC6485o60(23, this, c1105Kp2));
            return;
        }
        InterfaceC1657Py interfaceC1657Py = c1105Kp2.e;
        wk1.V = interfaceC1657Py.h();
        c1105Kp2.c(AbstractC4986iW.i(wk1.getContext()), new C8379vA(this, interfaceC1657Py, c1105Kp2, 6));
        XK1 xk1 = wk1.P;
        SK1 sk1 = wk1.O;
        if (!(xk1 instanceof C1520Op2) || WK1.b(c1105Kp2, sk1)) {
            boolean zB = WK1.b(c1105Kp2, wk1.O);
            C6809pJ0 c6809pJ0 = wk1.Q;
            if (zB) {
                C5171jB2 c5171jB2 = new C5171jB2(wk1, c6809pJ0);
                c5171jB2.i = false;
                c5171jB2.k = new AtomicReference();
                c1520Op2 = c5171jB2;
            } else {
                c1520Op2 = new C1520Op2(wk1, c6809pJ0);
            }
            wk1.P = c1520Op2;
        }
        OK1 ok1 = new OK1(interfaceC1657Py.h(), wk1.S, wk1.P);
        wk1.T.set(ok1);
        interfaceC1657Py.j().b(AbstractC4986iW.i(wk1.getContext()), ok1);
        wk1.P.e(c1105Kp2, new C8379vA(this, ok1, interfaceC1657Py, 7));
    }

    @Override // defpackage.LL1
    public void b(int i, Serializable serializable) {
        if (i == 6 || i == 7 || i == 8) {
        }
        ((ProfileInstallReceiver) this.P).setResultCode(i);
    }

    @Override // defpackage.InterfaceC6324nW
    public Object c(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        return ((InterfaceC6324nW) this.P).c(new ZJ1(interfaceC0555Fi0, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC6324nW
    public InterfaceC9308ye0 d() {
        return ((InterfaceC6324nW) this.P).d();
    }

    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        switch (this.O) {
            case 10:
                ((Runnable) this.P).run();
                break;
            default:
                ((C2272Vv2) ((RF0) this.P).P).a.m();
                break;
        }
    }

    public boolean f(C9006xW2 c9006xW2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : (List) this.P) {
            AbstractC3631dS abstractC3631dS = (AbstractC3631dS) obj;
            if (abstractC3631dS.b(c9006xW2) && abstractC3631dS.c(abstractC3631dS.a.a())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Ki3 ki3W = Ki3.w();
            int i = UV2.a;
            AbstractC6552oM.Q(arrayList, null, null, null, C5779lT2.h0, 31);
            ki3W.getClass();
        }
        return arrayList.isEmpty();
    }

    public void g() {
        ((C3937eb1) this.P).K = true;
        ((C3937eb1) this.P).g0.Y();
        GM2 gm2 = ((C3937eb1) this.P).X;
        if (gm2 == null) {
            gm2 = null;
        }
        gm2.j();
        ((C3937eb1) this.P).H = new StringBuilder();
    }

    @Override // defpackage.InterfaceC0534Fd
    public InterfaceC7165qe0 get(int i) {
        return (C7700se0) this.P;
    }

    @Override // defpackage.InterfaceC2241Vo
    public int h() {
        return ((C9326yh3) this.P).O;
    }

    @Override // defpackage.InterfaceC2241Vo
    public Rect i() {
        C9326yh3 c9326yh3 = (C9326yh3) this.P;
        if (c9326yh3.S == null) {
            return null;
        }
        int i = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = c9326yh3.S;
            if (i >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i++;
        }
    }

    public AbstractC2807aM2 j(C7335rH c7335rH) {
        String str;
        Class cls = c7335rH.a;
        String canonicalName = null;
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            HashMap map = C7335rH.c;
            if (zIsArray) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) map.get(componentType.getName())) != null) {
                    canonicalName = str.concat("Array");
                }
                if (canonicalName == null) {
                    canonicalName = "kotlin.Array";
                }
            } else {
                canonicalName = (String) map.get(cls.getName());
                if (canonicalName == null) {
                    canonicalName = cls.getCanonicalName();
                }
            }
        }
        if (canonicalName != null) {
            return ((C2231Vl1) this.P).n(c7335rH, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels".toString());
    }

    @Override // defpackage.InterfaceC2241Vo
    public String k() {
        return ((C9326yh3) this.P).P;
    }

    @Override // defpackage.InterfaceC2241Vo
    public int l() {
        return ((C9326yh3) this.P).R;
    }

    @Override // defpackage.InterfaceC2241Vo
    public Point[] m() {
        return ((C9326yh3) this.P).S;
    }

    public C5911ly1 n(String str) {
        int i = 0;
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(str).toString(), new char[]{' ', '\n', '\t'}, 0, 6);
        if (!listD0.isEmpty()) {
            Iterator it = listD0.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() > 0 && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        C3816e8 c3816e8 = (C3816e8) this.P;
        return i <= 1 ? new C5911ly1(c3816e8.a("sayRepeat", new C5911ly1("text", str)), A(str)) : new C5911ly1(A(str), c3816e8.a("sayRepeat", new C5911ly1("text", str)));
    }

    public void o(byte[] bArr) {
        ((C0808Ht1) this.P).a.c(bArr);
    }

    @Override // defpackage.InterfaceC1906Si0
    public void p(Throwable th) {
    }

    public void q() {
        ((C0808Ht1) this.P).a.k();
    }

    public void r() {
        ((C0808Ht1) this.P).a.a();
    }

    public void s(String str) {
        ((C0808Ht1) this.P).a.f(str);
    }

    @Override // defpackage.InterfaceC6944po2
    public C8795wi3 t(Object obj) {
        ((Y63) this.P).getClass();
        return W83.k((List) obj);
    }

    public void u(String str, String str2, JSONObject jSONObject) {
        ((C0808Ht1) this.P).a.b(str, str2, jSONObject);
    }

    @Override // defpackage.ES1
    public void v(Object obj, Object obj2) {
        BinderC4733hZ2 binderC4733hZ2 = new BinderC4733hZ2((C2272Vv2) obj2, 0);
        UY2 uy2 = (UY2) ((C5803lZ2) obj).q();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(uy2.c);
        IY2.d(parcelObtain, binderC4733hZ2);
        IY2.c(parcelObtain, (C9039xe) this.P);
        uy2.a(parcelObtain, 1);
    }

    public void w(List list) {
        ((C0808Ht1) this.P).a.l(list);
    }

    public void x() {
        ((C0808Ht1) this.P).a.m();
    }

    public void y(String str) {
        ((C0808Ht1) this.P).a.q(str);
    }

    public void z(String str) {
        C3937eb1 c3937eb1 = (C3937eb1) this.P;
        GM2 gm2 = c3937eb1.X;
        if (gm2 == null) {
            gm2 = null;
        }
        Set set = PH0.a;
        gm2.i(PH0.a(str, c3937eb1.P));
    }

    public /* synthetic */ C1563Pa1(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    public /* synthetic */ C1563Pa1(C3929eZ2 c3929eZ2, C9039xe c9039xe) {
        this.O = 20;
        this.P = c9039xe;
    }

    public /* synthetic */ C1563Pa1(Y63 y63, int i, int i2) {
        this.O = 23;
        this.P = y63;
    }

    public C1563Pa1(View view) {
        this.O = 9;
        if (Build.VERSION.SDK_INT >= 30) {
            C0349Di2 c0349Di2 = new C0349Di2(view, 11);
            c0349Di2.Q = view;
            this.P = c0349Di2;
            return;
        }
        this.P = new RF0(view, 11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1563Pa1(C4145fM2 c4145fM2, InterfaceC3610dM2 interfaceC3610dM2, int i) {
        this(c4145fM2, interfaceC3610dM2, C7391rV.P);
        this.O = 17;
    }

    public C1563Pa1(C4145fM2 c4145fM2, InterfaceC3610dM2 interfaceC3610dM2, P63 p63) {
        this.O = 17;
        this.P = new C2231Vl1(c4145fM2, interfaceC3610dM2, p63, 16);
    }

    public C1563Pa1(int i) {
        this.O = i;
        switch (i) {
            case 22:
                this.P = new C8795wi3();
                break;
            case 23:
            default:
                this.P = (U80) DZ.a.d(U80.class);
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.P = new ArrayDeque();
                break;
        }
    }

    public C1563Pa1(TD2 td2) {
        this.O = 18;
        C9624zp c9624zp = new C9624zp(td2.a, 0);
        C9624zp c9624zp2 = new C9624zp(td2.b, 1);
        C9624zp c9624zp3 = new C9624zp(td2.d, 4);
        AbstractC4434gS abstractC4434gS = td2.c;
        this.P = AbstractC6820pM.i(c9624zp, c9624zp2, c9624zp3, new C9624zp(abstractC4434gS, 2), new C9624zp(abstractC4434gS, 3), new C5331jn1(abstractC4434gS), new C5064in1(abstractC4434gS));
    }

    public C1563Pa1(float f, float f2) {
        this.O = 15;
        this.P = new C7700se0(f, f2, 0.01f);
    }
}

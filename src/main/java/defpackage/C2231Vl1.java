package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Size;
import android.util.TypedValue;
import android.view.Surface;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Vl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2231Vl1 implements InterfaceC1906Si0, InterfaceC4075f60, KX1, InterfaceC1108Kq1, InterfaceC4343g60 {
    public final /* synthetic */ int O;
    public Object P;
    public Object Q;
    public Object R;

    public static C2231Vl1 r(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new C2231Vl1(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public static void t(C2231Vl1 c2231Vl1, String str, String str2, int i, Integer num, String str3, N12 n12, List list, String str4, GB2 gb2, int i2, int i3) {
        Integer num2 = (i3 & 8) != 0 ? null : num;
        String str5 = (i3 & 16) != 0 ? null : str3;
        int i4 = i3 & 64;
        Q50 q50 = Q50.O;
        List list2 = i4 != 0 ? q50 : list;
        String str6 = (i3 & 128) != 0 ? null : str4;
        GB2 gb3 = (i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : gb2;
        int i5 = (i3 & 512) != 0 ? 1 : i2;
        ((HashMap) c2231Vl1.Q).put(str, str2);
        ((HashMap) c2231Vl1.R).put(str, n12);
        ((ArrayList) c2231Vl1.P).add(new H52(str, 1, i, num2, q50, str5, str2, n12, list2, str6, gb3, i5, null, null, 0, 28672));
    }

    public static void y(C2231Vl1 c2231Vl1, String str, String str2, int i, Integer num, List list, N12 n12, List list2, String str3, GB2 gb2, GA0 ga0, int i2) {
        Integer num2 = (i2 & 8) != 0 ? null : num;
        int i3 = i2 & 16;
        Q50 q50 = Q50.O;
        List list3 = i3 != 0 ? q50 : list;
        N12 n13 = (i2 & 32) != 0 ? null : n12;
        List list4 = (i2 & 64) != 0 ? q50 : list2;
        String str4 = (i2 & 128) != 0 ? null : str3;
        GB2 gb3 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : gb2;
        GA0 ga1 = (i2 & 1024) != 0 ? null : ga0;
        String str5 = (String) ((HashMap) c2231Vl1.Q).get(str2);
        if (str5 != null) {
            ((ArrayList) c2231Vl1.P).add(new H52(str, 2, i, num2, list3, str2, str5, n13 == null ? (N12) PU0.d(str2, (HashMap) c2231Vl1.R) : n13, list4, str4, gb3, 1, ga1, null, 0, 24576));
            return;
        }
        throw new IllegalStateException(("setting " + str + " is on page " + str2 + ", which is not defined above it").toString());
    }

    public C0481Ep2 A(C9612zm c9612zm) {
        C8555vp2 c8555vp2;
        int i = 0;
        AbstractC3672db3.d();
        this.R = new C0481Ep2();
        Iterator it = c9612zm.b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c8555vp2 = c9612zm.a;
            if (!zHasNext) {
                break;
            }
            C0050Am c0050Am = (C0050Am) it.next();
            C0481Ep2 c0481Ep2 = (C0481Ep2) this.R;
            Rect rect = c0050Am.d;
            Matrix matrix = new Matrix(c8555vp2.b);
            RectF rectF = new RectF(rect);
            RectF rectF2 = CE2.a;
            float f = 0;
            Size size = c0050Am.e;
            RectF rectF3 = new RectF(f, f, size.getWidth(), size.getHeight());
            int i2 = c0050Am.f;
            boolean z = c0050Am.g;
            matrix.postConcat(CE2.a(rectF, rectF3, i2, z));
            Re3.c(CE2.d(CE2.f(new Size(rect.width(), rect.height()), i2), false, size));
            C5410k52 c5410k52A = c8555vp2.g.a();
            c5410k52A.O = size;
            c0481Ep2.put(c0050Am, new C8555vp2(c0050Am.b, c0050Am.c, c5410k52A.e(), matrix, false, new Rect(0, 0, size.getWidth(), size.getHeight()), c8555vp2.i - i2, -1, c8555vp2.e != z));
        }
        C0481Ep2 c0481Ep3 = (C0481Ep2) this.R;
        C1105Kp2 c1105Kp2C = c8555vp2.c((InterfaceC1657Py) this.Q);
        c1105Kp2C.c(AbstractC3162bg3.g(), new C8019tp2(c0481Ep3, 2));
        KX kx = (KX) this.P;
        if (kx.e.get()) {
            c1105Kp2C.d();
        } else {
            kx.b(new M7(26, kx, c1105Kp2C), new IX(c1105Kp2C, i));
        }
        for (Map.Entry entry : ((C0481Ep2) this.R).entrySet()) {
            h(c8555vp2, entry);
            ((C8555vp2) entry.getValue()).a(new RunnableC3524d3(this, c8555vp2, entry, 19));
        }
        return (C0481Ep2) this.R;
    }

    public void B() {
        MX1 mx1 = (MX1) this.P;
        LinkedHashMap linkedHashMap = mx1.c;
        String str = (String) this.Q;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((InterfaceC0035Ai0) this.R);
        }
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        mx1.c.put(str, list);
    }

    @Override // defpackage.InterfaceC4075f60
    public void a(X50 x50) throws Exception {
        VO1 vo1 = (VO1) this.R;
        MediaMuxer mediaMuxer = vo1.y;
        C6397nm c6397nm = (C6397nm) this.Q;
        if (mediaMuxer != null) {
            try {
                vo1.I(x50, c6397nm);
                x50.close();
                return;
            } catch (Throwable th) {
                try {
                    x50.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (vo1.o) {
            x50.close();
            return;
        }
        X50 x51 = vo1.P;
        if (x51 != null) {
            x51.close();
            vo1.P = null;
        }
        if (!x50.e0()) {
            C8360v60 c8360v60 = vo1.B;
            c8360v60.h.execute(new RunnableC5145j60(c8360v60, 3));
            x50.close();
        } else {
            vo1.P = x50;
            if (vo1.m() && vo1.Q.c()) {
                return;
            }
            vo1.A(c6397nm);
        }
    }

    @Override // defpackage.InterfaceC4343g60
    public /* bridge */ /* synthetic */ InterfaceC4343g60 b(Class cls, InterfaceC8554vp1 interfaceC8554vp1) {
        ((HashMap) this.P).put(cls, interfaceC8554vp1);
        ((HashMap) this.Q).remove(cls);
        return this;
    }

    @Override // defpackage.InterfaceC4075f60
    public void c(O2 o2) {
        ((VO1) this.R).C = o2;
    }

    @Override // defpackage.InterfaceC4075f60
    public void d(W50 w50) {
        ((C3229bx) this.P).c(w50);
    }

    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        switch (this.O) {
            case 3:
                ((OK1) this.R).e = null;
                break;
            default:
                Z03.i(true, (InterfaceFutureC7364rO0) this.P, (C3229bx) this.R, AbstractC3162bg3.b());
                break;
        }
    }

    @Override // defpackage.InterfaceC4075f60
    public void f() {
        ((C3229bx) this.P).b(null);
    }

    public void g(List list) {
        ((ArrayList) this.P).add(new H52("menu.browser", 3, R.string.toolsui_browser_menu, null, null, null, null, N12.A0, list, null, null, 0, null, null, 1, 15992));
    }

    public void h(C8555vp2 c8555vp2, Map.Entry entry) {
        final C8555vp2 c8555vp3 = (C8555vp2) entry.getValue();
        final Size size = c8555vp2.g.a;
        final int i = ((C0050Am) entry.getKey()).c;
        final Rect rect = ((C0050Am) entry.getKey()).d;
        final int i2 = ((C0050Am) entry.getKey()).f;
        final boolean z = ((C0050Am) entry.getKey()).g;
        final InterfaceC1657Py interfaceC1657Py = c8555vp2.c ? (InterfaceC1657Py) this.Q : null;
        c8555vp3.getClass();
        AbstractC3672db3.d();
        c8555vp3.b();
        Re3.f("Consumer can only be linked once.", !c8555vp3.k);
        c8555vp3.k = true;
        final C8287up2 c8287up2 = c8555vp3.m;
        Z03.a(Z03.n(c8287up2.c(), new InterfaceC1905Si() { // from class: sp2
            @Override // defpackage.InterfaceC1905Si
            /* JADX INFO: renamed from: apply */
            public final InterfaceFutureC7364rO0 mo2apply(Object obj) {
                C8287up2 c8287up3 = c8287up2;
                Surface surface = (Surface) obj;
                C8555vp2 c8555vp4 = c8555vp3;
                c8555vp4.getClass();
                surface.getClass();
                try {
                    c8287up3.d();
                    C0377Dp2 c0377Dp2 = new C0377Dp2(surface, i, c8555vp4.g.a, size, rect, i2, z, interfaceC1657Py);
                    c0377Dp2.X.P.a(new RunnableC1963Sw1(c8287up3, 10), AbstractC3162bg3.b());
                    c8555vp4.j = c0377Dp2;
                    return Z03.f(c0377Dp2);
                } catch (RX e) {
                    return new C0831Hz0(e, 1);
                }
            }
        }, AbstractC3162bg3.g()), new RF0(this, 13), AbstractC3162bg3.g());
    }

    public Object i() {
        long id = Thread.currentThread().getId();
        if (id == T2.a) {
            return this.R;
        }
        C6779pB2 c6779pB2 = (C6779pB2) ((AtomicReference) this.P).get();
        int iA = c6779pB2.a(id);
        if (iA >= 0) {
            return c6779pB2.c[iA];
        }
        return null;
    }

    public ColorStateList j(int i) {
        int resourceId;
        ColorStateList colorStateListB;
        TypedArray typedArray = (TypedArray) this.Q;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListB = Va3.b((Context) this.P, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListB;
    }

    public Drawable k(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.Q;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : Va3.c((Context) this.P, resourceId);
    }

    public Typeface l(int i, int i2, C7436rf c7436rf) {
        int resourceId = ((TypedArray) this.Q).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.R) == null) {
            this.R = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.R;
        ThreadLocal threadLocal = AbstractC8461vU1.a;
        Context context = (Context) this.P;
        if (context.isRestricted()) {
            return null;
        }
        return AbstractC8461vU1.b(context, resourceId, typedValue, i2, c7436rf, true);
    }

    @Override // defpackage.InterfaceC1108Kq1
    public void m(C8795wi3 c8795wi3) {
        C3920eX1 c3920eX1 = (C3920eX1) this.P;
        String str = (String) this.Q;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.R;
        synchronized (c3920eX1.a) {
            c3920eX1.a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public AbstractC2807aM2 n(C7335rH c7335rH, String str) {
        boolean zIsInstance;
        AbstractC2807aM2 abstractC2807aM2A;
        C4145fM2 c4145fM2 = (C4145fM2) this.P;
        AbstractC2807aM2 abstractC2807aM2 = (AbstractC2807aM2) c4145fM2.a.get(str);
        Map map = C7335rH.b;
        Class clsC = c7335rH.a;
        Integer num = (Integer) map.get(clsC);
        if (num != null) {
            zIsInstance = ZF2.i(num.intValue(), abstractC2807aM2);
        } else {
            if (clsC.isPrimitive()) {
                clsC = AbstractC9053xg3.c(DQ1.a(clsC));
            }
            zIsInstance = clsC.isInstance(abstractC2807aM2);
        }
        InterfaceC3610dM2 interfaceC3610dM2 = (InterfaceC3610dM2) this.Q;
        if (zIsInstance) {
            if (interfaceC3610dM2 instanceof ZX1) {
                ((ZX1) interfaceC3610dM2).e(abstractC2807aM2);
            }
            return abstractC2807aM2;
        }
        C1184Lj1 c1184Lj1 = new C1184Lj1((P63) this.R);
        c1184Lj1.C(C8770wd3.k0, str);
        try {
            try {
                abstractC2807aM2A = interfaceC3610dM2.c(c7335rH, c1184Lj1);
            } catch (AbstractMethodError unused) {
                abstractC2807aM2A = interfaceC3610dM2.b(c7335rH.a(), c1184Lj1);
            }
        } catch (AbstractMethodError unused2) {
            abstractC2807aM2A = interfaceC3610dM2.a(c7335rH.a());
        }
        AbstractC2807aM2 abstractC2807aM3 = (AbstractC2807aM2) c4145fM2.a.put(str, abstractC2807aM2A);
        if (abstractC2807aM3 != null) {
            abstractC2807aM3.b();
        }
        return abstractC2807aM2A;
    }

    public long[] o(String str, List list) {
        GF2 gf2 = (GF2) this.P;
        int[] iArrA = gf2.a(str);
        List listP = iArrA.length <= 64 ? AbstractC0450Ei.P(iArrA) : AbstractC0450Ei.P(iArrA).subList(iArrA.length - 64, iArrA.length);
        if (listP.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(160);
        arrayList.add(0);
        for (C9474zF2 c9474zF2 : AbstractC6552oM.m0(2, list)) {
            int[] iArrA2 = gf2.a(c9474zF2.b);
            List listP2 = iArrA2.length <= 32 ? AbstractC0450Ei.P(iArrA2) : AbstractC0450Ei.P(iArrA2).subList(iArrA2.length - 32, iArrA2.length);
            if (!listP2.isEmpty()) {
                for (int i : (int[]) (c9474zF2.a ? this.Q : this.R)) {
                    arrayList.add(Integer.valueOf(i));
                }
                arrayList.addAll(listP2);
                arrayList.add(2);
            }
        }
        arrayList.add(2);
        arrayList.addAll(listP);
        arrayList.add(2);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            jArr[i2] = ((Number) arrayList.get(i2)).intValue();
        }
        return jArr;
    }

    @Override // defpackage.InterfaceC1906Si0
    public void p(Throwable th) {
        switch (this.O) {
            case 3:
                ((OK1) this.R).e = null;
                List list = (List) this.P;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1449Ny) this.Q).n((AbstractC4839hy) it.next());
                    }
                    list.clear();
                }
                break;
            default:
                boolean z = th instanceof CancellationException;
                C3229bx c3229bx = (C3229bx) this.R;
                if (!z) {
                    c3229bx.b(null);
                } else {
                    Re3.f(null, c3229bx.c(new C0897Ip2(NK.h(new StringBuilder(), (String) this.Q, " cancelled."), th)));
                }
                break;
        }
    }

    public boolean q() {
        C2231Vl1 c2231Vl1;
        return ((InterfaceC2232Vl2) this.P).getValue() != this.R || ((c2231Vl1 = (C2231Vl1) this.Q) != null && c2231Vl1.q());
    }

    public C4820ht0 s(String str, String str2, byte[] bArr, String str3, Map map, String str4) {
        NT1 nt1;
        if (bArr != null) {
            Pattern pattern = C0432Ed1.d;
            C0432Ed1 c0432Ed1B = AbstractC2983b13.b(str3 == null ? "application/octet-stream" : str3);
            int length = bArr.length;
            AbstractC5471kJ2.c(bArr.length, 0, length);
            nt1 = new NT1(c0432Ed1B, length, bArr, 0);
        } else if (str.equals("POST") || str.equals("PUT")) {
            Pattern pattern2 = C0432Ed1.d;
            C0432Ed1 c0432Ed1B2 = AbstractC2983b13.b("application/json");
            long j = 0;
            AbstractC5471kJ2.c(j, j, j);
            nt1 = new NT1(c0432Ed1B2, 0, new byte[0], 0);
        } else {
            nt1 = null;
        }
        KT1 kt1 = new KT1();
        kt1.f(AbstractC5868ln2.v0((String) ((InterfaceC0035Ai0) this.Q).a(), '/') + str2);
        kt1.c.g("Authorization", "Bearer ".concat(str4));
        for (Map.Entry entry : map.entrySet()) {
            kt1.c((String) entry.getKey(), (String) entry.getValue());
        }
        kt1.d(str, nt1);
        GU1 gu1F = ((C4273fq1) this.P).b(kt1.a()).f();
        C2558Yp0 c2558Yp0 = gu1F.T;
        try {
            C6026mO1 c6026mO1 = gu1F.U;
            byte[] bArrD = c6026mO1 != null ? c6026mO1.d() : new byte[0];
            HashMap map2 = new HashMap();
            c2558Yp0.getClass();
            TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
            int size = c2558Yp0.size();
            for (int i = 0; i < size; i++) {
                treeSet.add(c2558Yp0.e(i));
            }
            for (String str5 : Collections.unmodifiableSet(treeSet)) {
                String strD = c2558Yp0.d(str5);
                if (strD == null) {
                    strD = null;
                }
                if (strD != null) {
                    map2.put(str5.toLowerCase(Locale.ROOT), strD);
                }
            }
            C4820ht0 c4820ht0 = new C4820ht0(gu1F.R, bArrD);
            AbstractC8254uh3.a(gu1F, null);
            return c4820ht0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(gu1F, th);
                throw th2;
            }
        }
    }

    public String toString() {
        switch (this.O) {
            case 0:
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.P;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf(uri));
                }
                String str = (String) this.Q;
                if (str != null) {
                    sb.append(" action=");
                    sb.append(str);
                }
                String str2 = (String) this.R;
                if (str2 != null) {
                    sb.append(" mimetype=");
                    sb.append(str2);
                }
                sb.append(" }");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(EnumC3077bN0 enumC3077bN0) {
        RunnableC0198Bx runnableC0198Bx = (RunnableC0198Bx) this.R;
        if (runnableC0198Bx != null) {
            runnableC0198Bx.run();
        }
        RunnableC0198Bx runnableC0198Bx2 = new RunnableC0198Bx((C6825pN0) this.P, enumC3077bN0);
        this.R = runnableC0198Bx2;
        ((Handler) this.Q).postAtFrontOfQueue(runnableC0198Bx2);
    }

    public void v() {
        ((TypedArray) this.Q).recycle();
    }

    public void w() {
        KX kx = (KX) this.P;
        if (!kx.e.getAndSet(true)) {
            kx.b(new Z9(kx, 21), new RunnableC9441z8(1));
        }
        AbstractC3162bg3.g().execute(new RunnableC1963Sw1(this, 11));
    }

    public void x(Object obj) {
        boolean z;
        long id = Thread.currentThread().getId();
        if (id == T2.a) {
            this.R = obj;
            return;
        }
        synchronized (this.Q) {
            C6779pB2 c6779pB2 = (C6779pB2) ((AtomicReference) this.P).get();
            int iA = c6779pB2.a(id);
            if (iA < 0) {
                z = false;
            } else {
                c6779pB2.c[iA] = obj;
                z = true;
            }
            if (z) {
                return;
            }
            ((AtomicReference) this.P).set(c6779pB2.b(id, obj));
        }
    }

    public void z(String str, int i, EnumC8831wr2 enumC8831wr2, N12 n12, List list) {
        ((ArrayList) this.P).add(new H52(str, 4, i, null, null, null, null, n12, list, null, null, 0, null, enumC8831wr2, 0, 24184));
    }

    public /* synthetic */ C2231Vl1(Object obj, Object obj2, Object obj3, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }

    public /* synthetic */ C2231Vl1(Object obj, Object obj2, Object obj3, int i, boolean z) {
        this.O = i;
        this.R = obj;
        this.P = obj2;
        this.Q = obj3;
    }

    public C2231Vl1(InterfaceC6289nN0 interfaceC6289nN0) {
        this.O = 6;
        this.P = new C6825pN0(interfaceC6289nN0);
        this.Q = new Handler();
    }

    public C2231Vl1(Context context, TypedArray typedArray) {
        this.O = 12;
        this.P = context;
        this.Q = typedArray;
    }

    public C2231Vl1(InterfaceC1657Py interfaceC1657Py, KX kx) {
        this.O = 10;
        this.Q = interfaceC1657Py;
        this.P = kx;
    }

    public C2231Vl1(GF2 gf2) {
        this.O = 13;
        this.P = gf2;
        this.Q = gf2.a("maya");
        this.R = gf2.a("user");
    }

    public C2231Vl1(InterfaceC5995mG2 interfaceC5995mG2, C2231Vl1 c2231Vl1) {
        this.O = 14;
        this.P = interfaceC5995mG2;
        this.Q = c2231Vl1;
        this.R = interfaceC5995mG2.getValue();
    }

    public C2231Vl1(int i) {
        this.O = i;
        switch (i) {
            case 8:
                this.P = new AtomicReference(AbstractC6761p73.a);
                this.Q = new Object();
                break;
            case TYPE_SFIXED32_VALUE:
                this.P = new WeakHashMap();
                this.Q = new WeakHashMap();
                this.R = new WeakHashMap();
                break;
            case TYPE_SINT64_VALUE:
                this.P = new HashMap();
                this.Q = new HashMap();
                this.R = TZ2.c;
                break;
            default:
                this.P = new ArrayList();
                this.Q = new HashMap();
                this.R = new HashMap();
                break;
        }
    }

    public C2231Vl1(InterfaceFutureC7364rO0 interfaceFutureC7364rO0, C3229bx c3229bx, String str) {
        this.O = 11;
        this.P = interfaceFutureC7364rO0;
        this.R = c3229bx;
        this.Q = str;
    }
}

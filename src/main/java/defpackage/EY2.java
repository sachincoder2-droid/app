package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class EY2 implements InterfaceC0259Cm0, InterfaceC0363Dm0 {
    public final InterfaceC2509Yd b;
    public final C9307ye c;
    public final RA0 d;
    public final int g;
    public final OY2 h;
    public boolean i;
    public final /* synthetic */ C0467Em0 m;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList j = new ArrayList();
    public VQ k = null;
    public int l = 0;

    public EY2(C0467Em0 c0467Em0, AbstractC9613zm0 abstractC9613zm0) {
        this.m = c0467Em0;
        Looper looper = c0467Em0.m.getLooper();
        C6956pr2 c6956pr2A = abstractC9613zm0.a();
        IN in = new IN((Account) c6956pr2A.P, (C0346Di) c6956pr2A.Q, (String) c6956pr2A.R, (String) c6956pr2A.S);
        C9550zY2 c9550zY2 = (C9550zY2) abstractC9613zm0.c.P;
        Je3.h(c9550zY2);
        InterfaceC2509Yd interfaceC2509YdA = c9550zY2.a(abstractC9613zm0.a, looper, in, abstractC9613zm0.d, this, this);
        String str = abstractC9613zm0.b;
        if (str != null && (interfaceC2509YdA instanceof a)) {
            ((a) interfaceC2509YdA).r = str;
        }
        if (str != null && (interfaceC2509YdA instanceof AbstractServiceConnectionC1511On1)) {
            AbstractC9355yo2.m(interfaceC2509YdA);
            throw null;
        }
        this.b = interfaceC2509YdA;
        this.c = abstractC9613zm0.e;
        this.d = new RA0(21);
        this.g = abstractC9613zm0.f;
        if (!interfaceC2509YdA.l()) {
            this.h = null;
            return;
        }
        Context context = c0467Em0.e;
        HandlerC5267jZ2 handlerC5267jZ2 = c0467Em0.m;
        C6956pr2 c6956pr2A2 = abstractC9613zm0.a();
        this.h = new OY2(context, handlerC5267jZ2, new IN((Account) c6956pr2A2.P, (C0346Di) c6956pr2A2.Q, (String) c6956pr2A2.R, (String) c6956pr2A2.S));
    }

    @Override // defpackage.InterfaceC0259Cm0
    public final void a(int i) {
        Looper looperMyLooper = Looper.myLooper();
        C0467Em0 c0467Em0 = this.m;
        if (looperMyLooper == c0467Em0.m.getLooper()) {
            j(i);
        } else {
            c0467Em0.m.post(new RunnableC4299fx(this, i, 3));
        }
    }

    @Override // defpackage.InterfaceC0363Dm0
    public final void b(VQ vq) {
        p(vq, null);
    }

    @Override // defpackage.InterfaceC0259Cm0
    public final void c() {
        Looper looperMyLooper = Looper.myLooper();
        C0467Em0 c0467Em0 = this.m;
        if (looperMyLooper == c0467Em0.m.getLooper()) {
            i();
        } else {
            c0467Em0.m.post(new RunnableC5804la(this, 16));
        }
    }

    public final C7958tc0 d(C7958tc0[] c7958tc0Arr) {
        if (c7958tc0Arr != null && c7958tc0Arr.length != 0) {
            C7958tc0[] c7958tc0ArrG = this.b.g();
            if (c7958tc0ArrG == null) {
                c7958tc0ArrG = new C7958tc0[0];
            }
            C0242Ci c0242Ci = new C0242Ci(c7958tc0ArrG.length);
            for (C7958tc0 c7958tc0 : c7958tc0ArrG) {
                c0242Ci.put(c7958tc0.O, Long.valueOf(c7958tc0.a()));
            }
            for (C7958tc0 c7958tc1 : c7958tc0Arr) {
                Long l = (Long) c0242Ci.get(c7958tc1.O);
                if (l == null || l.longValue() < c7958tc1.a()) {
                    return c7958tc1;
                }
            }
        }
        return null;
    }

    public final void e(VQ vq) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        AbstractC9355yo2.m(it.next());
        if (I73.c(vq, VQ.S)) {
            this.b.h();
        }
        throw null;
    }

    public final void f(Status status) {
        Je3.d(this.m.m);
        g(status, null, false);
    }

    public final void g(Status status, RuntimeException runtimeException, boolean z) {
        Je3.d(this.m.m);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            KY2 ky2 = (KY2) it.next();
            if (!z || ky2.a == 2) {
                if (status != null) {
                    ky2.c(status);
                } else {
                    ky2.d(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void h() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            KY2 ky2 = (KY2) arrayList.get(i);
            if (!this.b.a()) {
                return;
            }
            if (l(ky2)) {
                linkedList.remove(ky2);
            }
        }
    }

    public final void i() {
        C0467Em0 c0467Em0 = this.m;
        Je3.d(c0467Em0.m);
        this.k = null;
        e(VQ.S);
        if (this.i) {
            HandlerC5267jZ2 handlerC5267jZ2 = c0467Em0.m;
            C9307ye c9307ye = this.c;
            handlerC5267jZ2.removeMessages(11, c9307ye);
            c0467Em0.m.removeMessages(9, c9307ye);
            this.i = false;
        }
        Iterator it = this.f.values().iterator();
        if (it.hasNext()) {
            throw null;
        }
        h();
        k();
    }

    public final void j(int i) {
        C0467Em0 c0467Em0 = this.m;
        Je3.d(c0467Em0.m);
        this.k = null;
        this.i = true;
        String strJ = this.b.j();
        RA0 ra0 = this.d;
        ra0.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strJ != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strJ);
        }
        ra0.u(true, new Status(20, sb.toString(), null, null));
        HandlerC5267jZ2 handlerC5267jZ2 = c0467Em0.m;
        C9307ye c9307ye = this.c;
        handlerC5267jZ2.sendMessageDelayed(Message.obtain(handlerC5267jZ2, 9, c9307ye), 5000L);
        HandlerC5267jZ2 handlerC5267jZ3 = c0467Em0.m;
        handlerC5267jZ3.sendMessageDelayed(Message.obtain(handlerC5267jZ3, 11, c9307ye), 120000L);
        ((SparseIntArray) c0467Em0.g.P).clear();
        Iterator it = this.f.values().iterator();
        if (it.hasNext()) {
            ((NY2) it.next()).getClass();
            throw null;
        }
    }

    public final void k() {
        C0467Em0 c0467Em0 = this.m;
        HandlerC5267jZ2 handlerC5267jZ2 = c0467Em0.m;
        C9307ye c9307ye = this.c;
        handlerC5267jZ2.removeMessages(12, c9307ye);
        HandlerC5267jZ2 handlerC5267jZ3 = c0467Em0.m;
        handlerC5267jZ3.sendMessageDelayed(handlerC5267jZ3.obtainMessage(12, c9307ye), c0467Em0.a);
    }

    public final boolean l(KY2 ky2) {
        if (!(ky2 instanceof KY2)) {
            InterfaceC2509Yd interfaceC2509Yd = this.b;
            ky2.f(this.d, interfaceC2509Yd.l());
            try {
                ky2.e(this);
            } catch (DeadObjectException unused) {
                a(1);
                interfaceC2509Yd.d("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        C7958tc0 c7958tc0D = d(ky2.b(this));
        if (c7958tc0D == null) {
            InterfaceC2509Yd interfaceC2509Yd2 = this.b;
            ky2.f(this.d, interfaceC2509Yd2.l());
            try {
                ky2.e(this);
            } catch (DeadObjectException unused2) {
                a(1);
                interfaceC2509Yd2.d("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        this.b.getClass();
        if (!this.m.n || !ky2.a(this)) {
            ky2.d(new C2791aI2(c7958tc0D));
            return true;
        }
        FY2 fy2 = new FY2(this.c, c7958tc0D);
        int iIndexOf = this.j.indexOf(fy2);
        if (iIndexOf >= 0) {
            FY2 fy3 = (FY2) this.j.get(iIndexOf);
            this.m.m.removeMessages(15, fy3);
            HandlerC5267jZ2 handlerC5267jZ2 = this.m.m;
            handlerC5267jZ2.sendMessageDelayed(Message.obtain(handlerC5267jZ2, 15, fy3), 5000L);
            return false;
        }
        this.j.add(fy2);
        HandlerC5267jZ2 handlerC5267jZ3 = this.m.m;
        handlerC5267jZ3.sendMessageDelayed(Message.obtain(handlerC5267jZ3, 15, fy2), 5000L);
        HandlerC5267jZ2 handlerC5267jZ4 = this.m.m;
        handlerC5267jZ4.sendMessageDelayed(Message.obtain(handlerC5267jZ4, 16, fy2), 120000L);
        VQ vq = new VQ(2, null);
        if (m(vq)) {
            return false;
        }
        this.m.b(vq, this.g);
        return false;
    }

    public final boolean m(VQ vq) {
        synchronized (C0467Em0.q) {
            this.m.getClass();
        }
        return false;
    }

    public final void n() {
        C0467Em0 c0467Em0 = this.m;
        Je3.d(c0467Em0.m);
        InterfaceC2509Yd interfaceC2509Yd = this.b;
        if (interfaceC2509Yd.a() || interfaceC2509Yd.f()) {
            return;
        }
        try {
            YJ1 yj1 = c0467Em0.g;
            Context context = c0467Em0.e;
            yj1.getClass();
            Je3.h(context);
            int iE = interfaceC2509Yd.e();
            SparseIntArray sparseIntArray = (SparseIntArray) yj1.P;
            int iC = sparseIntArray.get(iE, -1);
            if (iC == -1) {
                iC = 0;
                int i = 0;
                while (true) {
                    if (i >= sparseIntArray.size()) {
                        iC = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i);
                    if (iKeyAt > iE && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (iC == -1) {
                    iC = ((C0155Bm0) yj1.Q).c(context, iE);
                }
                sparseIntArray.put(iE, iC);
            }
            if (iC != 0) {
                VQ vq = new VQ(iC, null);
                vq.toString();
                p(vq, null);
                return;
            }
            QJ qj = new QJ(c0467Em0, interfaceC2509Yd, this.c);
            if (interfaceC2509Yd.l()) {
                OY2 oy2 = this.h;
                Je3.h(oy2);
                C8754wa2 c8754wa2 = oy2.g;
                if (c8754wa2 != null) {
                    c8754wa2.k();
                }
                Integer numValueOf = Integer.valueOf(System.identityHashCode(oy2));
                IN in = oy2.f;
                in.g = numValueOf;
                Handler handler = oy2.c;
                oy2.g = (C8754wa2) oy2.d.a(oy2.b, handler.getLooper(), in, (C9022xa2) in.f, oy2, oy2);
                oy2.h = qj;
                Set set = oy2.e;
                if (set == null || set.isEmpty()) {
                    handler.post(new RunnableC5804la(oy2, 18));
                } else {
                    oy2.g.w();
                }
            }
            try {
                interfaceC2509Yd.i(qj);
            } catch (SecurityException e) {
                p(new VQ(10), e);
            }
        } catch (IllegalStateException e2) {
            p(new VQ(10), e2);
        }
    }

    public final void o(KY2 ky2) {
        Je3.d(this.m.m);
        boolean zA = this.b.a();
        LinkedList linkedList = this.a;
        if (zA) {
            if (l(ky2)) {
                k();
                return;
            } else {
                linkedList.add(ky2);
                return;
            }
        }
        linkedList.add(ky2);
        VQ vq = this.k;
        if (vq == null || vq.P == 0 || vq.Q == null) {
            n();
        } else {
            p(vq, null);
        }
    }

    public final void p(VQ vq, RuntimeException runtimeException) {
        C8754wa2 c8754wa2;
        Je3.d(this.m.m);
        OY2 oy2 = this.h;
        if (oy2 != null && (c8754wa2 = oy2.g) != null) {
            c8754wa2.k();
        }
        Je3.d(this.m.m);
        this.k = null;
        ((SparseIntArray) this.m.g.P).clear();
        e(vq);
        if ((this.b instanceof C4465gZ2) && vq.P != 24) {
            C0467Em0 c0467Em0 = this.m;
            c0467Em0.b = true;
            HandlerC5267jZ2 handlerC5267jZ2 = c0467Em0.m;
            handlerC5267jZ2.sendMessageDelayed(handlerC5267jZ2.obtainMessage(19), 300000L);
        }
        if (vq.P == 4) {
            f(C0467Em0.p);
            return;
        }
        if (this.a.isEmpty()) {
            this.k = vq;
            return;
        }
        if (runtimeException != null) {
            Je3.d(this.m.m);
            g(null, runtimeException, false);
            return;
        }
        if (!this.m.n) {
            f(C0467Em0.c(this.c, vq));
            return;
        }
        g(C0467Em0.c(this.c, vq), null, true);
        if (this.a.isEmpty() || m(vq) || this.m.b(vq, this.g)) {
            return;
        }
        if (vq.P == 18) {
            this.i = true;
        }
        if (!this.i) {
            f(C0467Em0.c(this.c, vq));
            return;
        }
        C0467Em0 c0467Em1 = this.m;
        C9307ye c9307ye = this.c;
        HandlerC5267jZ2 handlerC5267jZ3 = c0467Em1.m;
        handlerC5267jZ3.sendMessageDelayed(Message.obtain(handlerC5267jZ3, 9, c9307ye), 5000L);
    }

    public final void q(VQ vq) {
        Je3.d(this.m.m);
        InterfaceC2509Yd interfaceC2509Yd = this.b;
        interfaceC2509Yd.d("onSignInFailed for " + interfaceC2509Yd.getClass().getName() + " with " + String.valueOf(vq));
        p(vq, null);
    }

    public final void r() {
        Je3.d(this.m.m);
        Status status = C0467Em0.o;
        f(status);
        this.d.u(false, status);
        for (BO0 bo0 : (BO0[]) this.f.keySet().toArray(new BO0[0])) {
            o(new C2859aZ2(bo0, new C2272Vv2()));
        }
        e(new VQ(4));
        InterfaceC2509Yd interfaceC2509Yd = this.b;
        if (interfaceC2509Yd.a()) {
            interfaceC2509Yd.b(new C1563Pa1(this, 19));
        }
    }
}

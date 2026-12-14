package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ok1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6659ok1 implements InterfaceC0168Bp1 {
    public int O;
    public boolean P;
    public Object Q;
    public Object R;
    public Object S;
    public final Object T;

    public C6659ok1(Object obj) {
        this.Q = new Object();
        this.O = 0;
        this.P = false;
        this.S = new HashMap();
        this.T = new CopyOnWriteArraySet();
        this.R = new AtomicReference(obj);
    }

    @Override // defpackage.InterfaceC0168Bp1
    public InterfaceFutureC7364rO0 a() {
        Object obj = ((AtomicReference) this.R).get();
        if (!(obj instanceof AbstractC8004tm)) {
            return Z03.f(obj);
        }
        ((AbstractC8004tm) obj).getClass();
        return new C0831Hz0(null, 1);
    }

    @Override // defpackage.InterfaceC0168Bp1
    public void b(Executor executor, InterfaceC0064Ap1 interfaceC0064Ap1) {
        RunnableC4794hm2 runnableC4794hm2;
        synchronized (this.Q) {
            RunnableC4794hm2 runnableC4794hm3 = (RunnableC4794hm2) ((HashMap) this.S).remove(interfaceC0064Ap1);
            if (runnableC4794hm3 != null) {
                runnableC4794hm3.Q.set(false);
                ((CopyOnWriteArraySet) this.T).remove(runnableC4794hm3);
            }
            runnableC4794hm2 = new RunnableC4794hm2((AtomicReference) this.R, executor, interfaceC0064Ap1);
            ((HashMap) this.S).put(interfaceC0064Ap1, runnableC4794hm2);
            ((CopyOnWriteArraySet) this.T).add(runnableC4794hm2);
        }
        runnableC4794hm2.a(0);
    }

    public boolean c(int i, int i2) {
        C8266uk1 c8266uk1 = (C8266uk1) this.R;
        int i3 = this.O;
        InterfaceC2631Zh1 interfaceC2631Zh1 = (InterfaceC2631Zh1) c8266uk1.O[i + i3];
        InterfaceC2631Zh1 interfaceC2631Zh2 = (InterfaceC2631Zh1) ((C8266uk1) this.S).O[i3 + i2];
        C9618zn1 c9618zn1 = AbstractC0056An1.a;
        return AbstractC2894ag3.b(interfaceC2631Zh1, interfaceC2631Zh2) || AbstractC8909x83.a(interfaceC2631Zh1, interfaceC2631Zh2);
    }

    public void d(C8272um c8272um) {
        Iterator it;
        int i;
        synchronized (this.Q) {
            try {
                if (Objects.equals(((AtomicReference) this.R).getAndSet(c8272um), c8272um)) {
                    return;
                }
                int i2 = this.O + 1;
                this.O = i2;
                if (this.P) {
                    return;
                }
                this.P = true;
                Iterator it2 = ((CopyOnWriteArraySet) this.T).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ((RunnableC4794hm2) it2.next()).a(i2);
                    } else {
                        synchronized (this.Q) {
                            try {
                                if (this.O == i2) {
                                    this.P = false;
                                    return;
                                } else {
                                    it = ((CopyOnWriteArraySet) this.T).iterator();
                                    i = this.O;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        it2 = it;
                        i2 = i;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.InterfaceC0168Bp1
    public void g(InterfaceC0064Ap1 interfaceC0064Ap1) {
        synchronized (this.Q) {
            RunnableC4794hm2 runnableC4794hm2 = (RunnableC4794hm2) ((HashMap) this.S).remove(interfaceC0064Ap1);
            if (runnableC4794hm2 != null) {
                runnableC4794hm2.Q.set(false);
                ((CopyOnWriteArraySet) this.T).remove(runnableC4794hm2);
            }
        }
    }

    public C6659ok1(C8711wQ c8711wQ, AbstractC2902ai1 abstractC2902ai1, int i, C8266uk1 c8266uk1, C8266uk1 c8266uk2, boolean z) {
        this.T = c8711wQ;
        this.Q = abstractC2902ai1;
        this.O = i;
        this.R = c8266uk1;
        this.S = c8266uk2;
        this.P = z;
    }
}

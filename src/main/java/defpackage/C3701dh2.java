package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: dh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3701dh2 {
    public final InterfaceC0139Bi0 a;
    public boolean c;
    public O2 g;
    public boolean h;
    public C3433ch2 i;
    public final AtomicReference b = new AtomicReference(null);
    public final C9009xX1 d = new C9009xX1(this, 7);
    public final C2316Wg2 e = new C2316Wg2(this, 1);
    public final C8266uk1 f = new C8266uk1(new C3433ch2[16]);
    public long j = -1;

    public C3701dh2(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = interfaceC0139Bi0;
    }

    public static final boolean a(C3701dh2 c3701dh2) {
        boolean z;
        Set set;
        synchronized (c3701dh2.f) {
            z = c3701dh2.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = c3701dh2.b;
            Object obj = atomicReference.get();
            Set set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        AbstractC5255jW2.d("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                while (true) {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set2 = set;
                    } else if (atomicReference.get() != obj) {
                    }
                }
            }
            if (set2 == null) {
                return z2;
            }
            synchronized (c3701dh2.f) {
                C8266uk1 c8266uk1 = c3701dh2.f;
                int i = c8266uk1.Q;
                if (i > 0) {
                    Object[] objArr = c8266uk1.O;
                    int i2 = 0;
                    do {
                        z2 = ((C3433ch2) objArr[i2]).b(set2) || z2;
                        i2++;
                    } while (i2 < i);
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f) {
            C8266uk1 c8266uk1 = this.f;
            int i = c8266uk1.Q;
            if (i > 0) {
                Object[] objArr = c8266uk1.O;
                int i2 = 0;
                do {
                    C3433ch2 c3433ch2 = (C3433ch2) objArr[i2];
                    ((C4249fk1) c3433ch2.e.P).a();
                    c3433ch2.f.a();
                    ((C4249fk1) c3433ch2.k.P).a();
                    c3433ch2.l.clear();
                    i2++;
                } while (i2 < i);
            }
        }
    }

    public final void c(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        Object obj2;
        C3433ch2 c3433ch2;
        synchronized (this.f) {
            C8266uk1 c8266uk1 = this.f;
            int i = c8266uk1.Q;
            if (i <= 0) {
                obj2 = null;
                break;
            }
            Object[] objArr = c8266uk1.O;
            int i2 = 0;
            while (true) {
                obj2 = objArr[i2];
                if (((C3433ch2) obj2).a == interfaceC0139Bi0) {
                    break;
                }
                i2++;
                if (i2 >= i) {
                    obj2 = null;
                    break;
                }
            }
            c3433ch2 = (C3433ch2) obj2;
            if (c3433ch2 == null) {
                ZF2.d(1, interfaceC0139Bi0);
                c3433ch2 = new C3433ch2(interfaceC0139Bi0);
                c8266uk1.c(c3433ch2);
            }
        }
        boolean z = this.h;
        C3433ch2 c3433ch3 = this.i;
        long j = this.j;
        if (j != -1 && j != AbstractC8373v83.f()) {
            StringBuilder sbA = AbstractC2868ab2.a(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            sbA.append(AbstractC8373v83.f());
            sbA.append(", name=");
            sbA.append(Thread.currentThread().getName());
            sbA.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            Se3.d(sbA.toString());
            throw null;
        }
        try {
            this.h = false;
            this.i = c3433ch2;
            this.j = AbstractC8373v83.f();
            c3433ch2.a(obj, this.e, interfaceC0035Ai0);
        } finally {
            this.i = c3433ch3;
            this.h = z;
            this.j = j;
        }
    }

    public final void d() {
        C9009xX1 c9009xX1 = this.d;
        C2231Vl1 c2231Vl1 = AbstractC0757Hg2.a;
        AbstractC0757Hg2.f(C0653Gg2.R);
        synchronized (AbstractC0757Hg2.b) {
            AbstractC0757Hg2.g = AbstractC6552oM.d0(c9009xX1, AbstractC0757Hg2.g);
        }
        this.g = new O2(c9009xX1, 28);
    }
}

package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: mL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6014mL1 {
    public static final C6014mL1 e = new C6014mL1();
    public C4031ex b;
    public C1038Jz d;
    public final Object a = new Object();
    public final C8890x5 c = new C8890x5(10);

    public static RunnableC6784pD b(Context context) {
        C4031ex c4031exI;
        context.getClass();
        C6014mL1 c6014mL1 = e;
        synchronized (c6014mL1.a) {
            try {
                c4031exI = c6014mL1.b;
                if (c4031exI == null) {
                    c4031exI = Kf3.i(new C1445Nx(7, c6014mL1, new C1038Jz(context)));
                    c6014mL1.b = c4031exI;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        NK1 nk1 = new NK1(context, 1);
        return Z03.n(c4031exI, new C6666om0(nk1, 21), AbstractC3162bg3.b());
    }

    public final C3879eN0 a(InterfaceC6289nN0 interfaceC6289nN0, C7520rz c7520rz, NI2... ni2Arr) {
        int i;
        C3879eN0 c3879eN0;
        Collection<C3879eN0> collectionUnmodifiableCollection;
        boolean zContains;
        C1038Jz c1038Jz = this.d;
        if (c1038Jz == null) {
            i = 0;
        } else {
            IN in = c1038Jz.f;
            if (in == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            i = ((C0734Hb) in.b).a;
        }
        if (i == 2) {
            throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
        }
        c(1);
        List listEmptyList = Collections.emptyList();
        AbstractC3672db3.d();
        LinkedHashSet linkedHashSet = new LinkedHashSet(c7520rz.a);
        for (NI2 ni2 : ni2Arr) {
            C7520rz c7520rz2 = (C7520rz) ni2.f.d(QI2.I, null);
            if (c7520rz2 != null) {
                Iterator it = c7520rz2.a.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add((C4947iM0) it.next());
                }
            }
        }
        C7520rz c7520rz3 = new C7520rz();
        c7520rz3.a = linkedHashSet;
        LinkedHashSet linkedHashSetB = c7520rz3.b(this.d.a.m());
        if (linkedHashSetB.isEmpty()) {
            throw new IllegalArgumentException("Provided camera selector unable to resolve a camera for the given use case");
        }
        C0414Dz c0414Dz = new C0414Dz(linkedHashSetB);
        C8890x5 c8890x5 = this.c;
        synchronized (c8890x5.b) {
            c3879eN0 = (C3879eN0) ((HashMap) c8890x5.c).get(new C2229Vl(interfaceC6289nN0, c0414Dz));
        }
        C8890x5 c8890x6 = this.c;
        synchronized (c8890x6.b) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(((HashMap) c8890x6.c).values());
        }
        for (NI2 ni3 : ni2Arr) {
            for (C3879eN0 c3879eN1 : collectionUnmodifiableCollection) {
                synchronized (c3879eN1.O) {
                    zContains = ((ArrayList) c3879eN1.Q.w()).contains(ni3);
                }
                if (zContains && c3879eN1 != c3879eN0) {
                    throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", ni3));
                }
            }
        }
        if (c3879eN0 == null) {
            C8890x5 c8890x7 = this.c;
            C1038Jz c1038Jz2 = this.d;
            IN in2 = c1038Jz2.f;
            if (in2 == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            C0734Hb c0734Hb = (C0734Hb) in2.b;
            NY ny = c1038Jz2.g;
            if (ny == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            C4035ey c4035ey = c1038Jz2.h;
            if (c4035ey == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            C0622Fz c0622Fz = new C0622Fz(linkedHashSetB, c0734Hb, ny, c4035ey);
            synchronized (c8890x7.b) {
                try {
                    Re3.b("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", ((HashMap) c8890x7.c).get(new C2229Vl(interfaceC6289nN0, c0622Fz.R)) == null);
                    if (interfaceC6289nN0.f().d == EnumC3344cN0.O) {
                        throw new IllegalArgumentException("Trying to create LifecycleCamera with destroyed lifecycle.");
                    }
                    c3879eN0 = new C3879eN0(interfaceC6289nN0, c0622Fz);
                    if (((ArrayList) c0622Fz.w()).isEmpty()) {
                        c3879eN0.r();
                    }
                    c8890x7.F(c3879eN0);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Iterator it2 = c7520rz.a.iterator();
        while (it2.hasNext()) {
            ((C4947iM0) it2.next()).getClass();
        }
        c3879eN0.c(null);
        if (ni2Arr.length != 0) {
            C8890x5 c8890x8 = this.c;
            List listAsList = Arrays.asList(ni2Arr);
            IN in3 = this.d.f;
            if (in3 == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            c8890x8.l(c3879eN0, listEmptyList, listAsList, (C0734Hb) in3.b);
        }
        return c3879eN0;
    }

    public final void c(int i) {
        C1038Jz c1038Jz = this.d;
        if (c1038Jz == null) {
            return;
        }
        IN in = c1038Jz.f;
        if (in == null) {
            throw new IllegalStateException("CameraX not initialized yet.");
        }
        C0734Hb c0734Hb = (C0734Hb) in.b;
        if (i != c0734Hb.a) {
            for (C8324uz c8324uz : (ArrayList) c0734Hb.b) {
                int i2 = c0734Hb.a;
                synchronized (c8324uz.b) {
                    boolean z = true;
                    c8324uz.c = i == 2 ? 2 : 1;
                    boolean z2 = i2 != 2 && i == 2;
                    if (i2 != 2 || i == 2) {
                        z = false;
                    }
                    if (z2 || z) {
                        c8324uz.b();
                    }
                }
            }
        }
        if (c0734Hb.a == 2 && i != 2) {
            ((ArrayList) c0734Hb.d).clear();
        }
        c0734Hb.a = i;
    }

    public final void d(NI2... ni2Arr) {
        int i;
        AbstractC3672db3.d();
        C1038Jz c1038Jz = this.d;
        if (c1038Jz == null) {
            i = 0;
        } else {
            IN in = c1038Jz.f;
            if (in == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            i = ((C0734Hb) in.b).a;
        }
        if (i == 2) {
            throw new UnsupportedOperationException("unbind usecase is not supported in concurrent camera mode, call unbindAll() first");
        }
        C8890x5 c8890x5 = this.c;
        List listAsList = Arrays.asList(ni2Arr);
        synchronized (c8890x5.b) {
            try {
                Iterator it = ((HashMap) c8890x5.c).keySet().iterator();
                while (it.hasNext()) {
                    C3879eN0 c3879eN0 = (C3879eN0) ((HashMap) c8890x5.c).get((C2229Vl) it.next());
                    boolean z = !c3879eN0.q().isEmpty();
                    synchronized (c3879eN0.O) {
                        ArrayList arrayList = new ArrayList(listAsList);
                        arrayList.retainAll(c3879eN0.Q.w());
                        c3879eN0.Q.y(arrayList);
                    }
                    if (z && c3879eN0.q().isEmpty()) {
                        c8890x5.I(c3879eN0.p());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        AbstractC3672db3.d();
        c(0);
        C8890x5 c8890x5 = this.c;
        synchronized (c8890x5.b) {
            Iterator it = ((HashMap) c8890x5.c).keySet().iterator();
            while (it.hasNext()) {
                C3879eN0 c3879eN0 = (C3879eN0) ((HashMap) c8890x5.c).get((C2229Vl) it.next());
                synchronized (c3879eN0.O) {
                    C0622Fz c0622Fz = c3879eN0.Q;
                    c0622Fz.y((ArrayList) c0622Fz.w());
                }
                c8890x5.I(c3879eN0.p());
            }
        }
    }
}

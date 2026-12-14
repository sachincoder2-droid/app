package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: Gy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0724Gy1 implements InterfaceC0534Fd {
    public final ArrayList O;

    public C0724Gy1(int i) {
        this.O = new ArrayList(i);
    }

    public void a(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z = obj instanceof Object[];
        ArrayList arrayList = this.O;
        if (z) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            if (!(obj instanceof Iterator)) {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
    }

    public void b() {
        this.O.add(C1140Ky1.c);
    }

    public void c(float f, float f2, float f3, float f4, float f5, float f6) {
        this.O.add(new C1243Ly1(f, f2, f3, f4, f5, f6));
    }

    public void d(float f, float f2, float f3, float f4, float f5, float f6) {
        this.O.add(new C2075Ty1(f, f2, f3, f4, f5, f6));
    }

    public void e(float f) {
        this.O.add(new C1347My1(f));
    }

    public void f(float f) {
        this.O.add(new C2179Uy1(f));
    }

    public void g(float f, float f2) {
        this.O.add(new C1451Ny1(f, f2));
    }

    @Override // defpackage.InterfaceC0534Fd
    public InterfaceC7165qe0 get(int i) {
        return (C7700se0) this.O.get(i);
    }

    public void h(float f, float f2) {
        this.O.add(new C2283Vy1(f, f2));
    }

    public void i(float f, float f2) {
        this.O.add(new C1555Oy1(f, f2));
    }

    public void j(float f, float f2, float f3, float f4) {
        this.O.add(new C1763Qy1(f, f2, f3, f4));
    }

    public void k(float f, float f2, float f3, float f4) {
        this.O.add(new C2595Yy1(f, f2, f3, f4));
    }

    public void l(float f) {
        this.O.add(new C3238bz1(f));
    }

    public void m(float f) {
        this.O.add(new C2971az1(f));
    }

    public C0724Gy1() {
        this.O = new ArrayList(32);
    }

    public C0724Gy1(float f, float f2, AbstractC0430Ed abstractC0430Ed) {
        ZB0 zb0O = AbstractC9316yf3.o(0, abstractC0430Ed.b());
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        Iterator it = zb0O.iterator();
        while (((YB0) it).Q) {
            arrayList.add(new C7700se0(f, f2, abstractC0430Ed.a(((TB0) it).a())));
        }
        this.O = arrayList;
    }
}

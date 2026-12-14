package defpackage;

import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: nA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6236nA {
    public final HashSet a;
    public C2911ak1 b;
    public int c;
    public final Range d;
    public final ArrayList e;
    public boolean f;
    public final C6927pk1 g;
    public InterfaceC5909ly h;

    public C6236nA() {
        this.a = new HashSet();
        this.b = C2911ak1.g();
        this.c = -1;
        this.d = C8540vm.e;
        this.e = new ArrayList();
        this.f = false;
        this.g = C6927pk1.a();
    }

    public final void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b((AbstractC4839hy) it.next());
        }
    }

    public final void b(AbstractC4839hy abstractC4839hy) {
        ArrayList arrayList = this.e;
        if (arrayList.contains(abstractC4839hy)) {
            return;
        }
        arrayList.add(abstractC4839hy);
    }

    public final void c(LQ lq) {
        Object objH;
        for (C0358Dl c0358Dl : lq.f()) {
            C2911ak1 c2911ak1 = this.b;
            c2911ak1.getClass();
            try {
                objH = c2911ak1.h(c0358Dl);
            } catch (IllegalArgumentException unused) {
                objH = null;
            }
            Object objH2 = lq.h(c0358Dl);
            if (objH instanceof C1138Ky) {
                C1138Ky c1138Ky = (C1138Ky) objH2;
                c1138Ky.getClass();
                ((C1138Ky) objH).a.addAll(Collections.unmodifiableList(new ArrayList(c1138Ky.a)));
            } else {
                if (objH2 instanceof C1138Ky) {
                    C1138Ky c1138Ky2 = (C1138Ky) objH2;
                    c1138Ky2.getClass();
                    C1138Ky c1138KyA = C1138Ky.a();
                    c1138KyA.a.addAll(Collections.unmodifiableList(new ArrayList(c1138Ky2.a)));
                    objH2 = c1138KyA;
                }
                this.b.n(c0358Dl, lq.b(c0358Dl), objH2);
            }
        }
    }

    public final C6504oA d() {
        ArrayList arrayList = new ArrayList(this.a);
        C7239qv1 c7239qv1E = C7239qv1.e(this.b);
        int i = this.c;
        ArrayList arrayList2 = new ArrayList(this.e);
        boolean z = this.f;
        C2464Xr2 c2464Xr2 = C2464Xr2.b;
        ArrayMap arrayMap = new ArrayMap();
        C6927pk1 c6927pk1 = this.g;
        for (String str : c6927pk1.a.keySet()) {
            arrayMap.put(str, c6927pk1.a.get(str));
        }
        return new C6504oA(arrayList, c7239qv1E, i, this.d, arrayList2, z, new C2464Xr2(arrayMap), this.h);
    }

    public C6236nA(C6504oA c6504oA) {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        this.b = C2911ak1.g();
        this.c = -1;
        this.d = C8540vm.e;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = false;
        this.g = C6927pk1.a();
        hashSet.addAll(c6504oA.a);
        this.b = C2911ak1.i(c6504oA.b);
        this.c = c6504oA.c;
        this.d = c6504oA.d;
        arrayList.addAll(c6504oA.e);
        this.f = c6504oA.f;
        ArrayMap arrayMap = new ArrayMap();
        C2464Xr2 c2464Xr2 = c6504oA.g;
        for (String str : c2464Xr2.a.keySet()) {
            arrayMap.put(str, c2464Xr2.a.get(str));
        }
        this.g = new C6927pk1(arrayMap);
    }
}

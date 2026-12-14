package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: mj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6120mj2 {
    public final List a;
    public final long b;
    public int c;
    public float d = Float.NaN;
    public float e = Float.NaN;

    public C6120mj2(long j, ArrayList arrayList) {
        this.a = arrayList;
        this.b = j;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039 A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #0 {all -> 0x0046, blocks: (B:7:0x0032, B:10:0x0039), top: B:62:0x0032 }] */
    public static C6950pq0 a(C6120mj2 c6120mj2, boolean z, boolean z2) {
        float fMax;
        C6682oq0 c6682oq0;
        c6120mj2.getClass();
        long jNanoTime = System.nanoTime() + 150000000;
        ArrayList arrayList = new ArrayList();
        c6120mj2.c = 0;
        for (Future future : c6120mj2.a) {
            long jNanoTime2 = jNanoTime - System.nanoTime();
            C7485rq0 c7485rq0 = null;
            if (jNanoTime2 <= 0) {
                try {
                    if (future.isDone()) {
                        c7485rq0 = (C7485rq0) future.get(Math.max(0L, jNanoTime2), TimeUnit.NANOSECONDS);
                    }
                } catch (Throwable unused) {
                }
            } else {
                c7485rq0 = (C7485rq0) future.get(Math.max(0L, jNanoTime2), TimeUnit.NANOSECONDS);
            }
            if (c7485rq0 == null && !future.isDone()) {
                c6120mj2.c++;
            }
            if (c7485rq0 != null) {
                arrayList.add(c7485rq0);
            }
        }
        float fMax2 = Float.NaN;
        if (arrayList.isEmpty()) {
            fMax = Float.NaN;
        } else {
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            fMax = ((C7485rq0) it.next()).b;
            while (it.hasNext()) {
                fMax = Math.max(fMax, ((C7485rq0) it.next()).b);
            }
        }
        c6120mj2.d = fMax;
        if (!arrayList.isEmpty() && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (!Float.isNaN(((C7485rq0) it2.next()).f)) {
                    Iterator it3 = arrayList.iterator();
                    if (!it3.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    C7485rq0 c7485rq1 = (C7485rq0) it3.next();
                    fMax2 = Float.isNaN(c7485rq1.f) ? 0.0f : c7485rq1.f;
                    while (it3.hasNext()) {
                        C7485rq0 c7485rq2 = (C7485rq0) it3.next();
                        fMax2 = Math.max(fMax2, Float.isNaN(c7485rq2.f) ? 0.0f : c7485rq2.f);
                    }
                    break;
                }
            }
        }
        c6120mj2.e = fMax2;
        InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC7753sq0.a;
        C6388nj2 c6388nj2 = C6388nj2.a;
        C6269nI0 c6269nI0 = C6388nj2.g;
        if (c6269nI0 == null || (c6682oq0 = c6269nI0.g) == null) {
            c6682oq0 = AbstractC7753sq0.b;
        }
        return AbstractC7753sq0.a(arrayList, z, z2, c6682oq0);
    }
}

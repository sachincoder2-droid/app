package defpackage;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class V20 {
    public int a;
    public long b;
    public Object c;
    public Object d;
    public final Object e;

    public V20(C2688Zv2 c2688Zv2, TimeUnit timeUnit) {
        this.a = 5;
        this.b = timeUnit.toNanos(5L);
        this.c = c2688Zv2.f();
        this.d = new C2154Us0(this, NK.h(new StringBuilder(), AbstractC5471kJ2.g, " ConnectionPool"));
        this.e = new ConcurrentLinkedQueue();
    }

    public boolean a(X2 x2, C4420gO1 c4420gO1, ArrayList arrayList, boolean z) {
        Iterator it = ((ConcurrentLinkedQueue) this.e).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            C5490kO1 c5490kO1 = (C5490kO1) it.next();
            synchronized (c5490kO1) {
                if (z) {
                    if (!(c5490kO1.g != null)) {
                        continue;
                    }
                }
                if (c5490kO1.h(x2, arrayList)) {
                    c4420gO1.b(c5490kO1);
                    return true;
                }
            }
        }
    }

    public int b(C5490kO1 c5490kO1, long j) {
        byte[] bArr = AbstractC5471kJ2.a;
        ArrayList arrayList = c5490kO1.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + c5490kO1.b.a.i + " was leaked. Did you forget to close a response body?";
                ZE1 ze1 = ZE1.a;
                ZE1.a.j(((C3884eO1) reference).a, str);
                arrayList.remove(i);
                c5490kO1.j = true;
                if (arrayList.isEmpty()) {
                    c5490kO1.q = j - this.b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public V20() {
        this.b = 0L;
        this.a = 0;
        this.e = new C4898iA();
    }
}

package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: Rz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC1869Rz implements Runnable {
    public final RA0 O = new RA0(1);

    public static void a(C5791lW2 c5791lW2, String str) {
        FW2 fw2B;
        WorkDatabase workDatabase = c5791lW2.j;
        C9274yW2 c9274yW2U = workDatabase.u();
        NY nyF = workDatabase.f();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            int iL = c9274yW2U.l(str2);
            if (iL != 3 && iL != 4) {
                WorkDatabase workDatabase2 = (WorkDatabase) c9274yW2U.a;
                workDatabase2.b();
                C6688or2 c6688or2 = (C6688or2) c9274yW2U.e;
                C9323yh0 c9323yh0A = c6688or2.a();
                if (str2 == null) {
                    c9323yh0A.A(1);
                } else {
                    c9323yh0A.q(1, str2);
                }
                workDatabase2.c();
                try {
                    c9323yh0A.d();
                    workDatabase2.p();
                    workDatabase2.k();
                    c6688or2.e(c9323yh0A);
                } catch (Throwable th) {
                    workDatabase2.k();
                    c6688or2.e(c9323yh0A);
                    throw th;
                }
            }
            linkedList.addAll(nyF.y(str2));
        }
        C8693wL1 c8693wL1 = c5791lW2.m;
        synchronized (c8693wL1.k) {
            Ki3.w().getClass();
            c8693wL1.i.add(str);
            fw2B = c8693wL1.b(str);
        }
        C8693wL1.d(fw2B, 1);
        Iterator it = c5791lW2.l.iterator();
        while (it.hasNext()) {
            ((BZ1) it.next()).a(str);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        RA0 ra0 = this.O;
        try {
            b();
            ra0.q(RA0.R);
        } catch (Throwable th) {
            ra0.q(new C1539Ou1(th));
        }
    }
}

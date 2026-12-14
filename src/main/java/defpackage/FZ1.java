package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class FZ1 {
    public static final /* synthetic */ int a = 0;

    static {
        Ki3.U("Schedulers");
    }

    public static void a(C9274yW2 c9274yW2, C7781sx0 c7781sx0, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            c7781sx0.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c9274yW2.q(jCurrentTimeMillis, ((C9006xW2) it.next()).a);
            }
        }
    }

    public static void b(QQ qq, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        C9274yW2 c9274yW2U = workDatabase.u();
        workDatabase.c();
        try {
            ArrayList arrayListH = c9274yW2U.h();
            a(c9274yW2U, qq.c, arrayListH);
            ArrayList arrayListG = c9274yW2U.g(qq.i);
            a(c9274yW2U, qq.c, arrayListG);
            arrayListG.addAll(arrayListH);
            ArrayList arrayListE = c9274yW2U.e();
            workDatabase.p();
            workDatabase.k();
            if (arrayListG.size() > 0) {
                C9006xW2[] c9006xW2Arr = (C9006xW2[]) arrayListG.toArray(new C9006xW2[arrayListG.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    BZ1 bz1 = (BZ1) it.next();
                    if (bz1.e()) {
                        bz1.c(c9006xW2Arr);
                    }
                }
            }
            if (arrayListE.size() > 0) {
                C9006xW2[] c9006xW2Arr2 = (C9006xW2[]) arrayListE.toArray(new C9006xW2[arrayListE.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    BZ1 bz2 = (BZ1) it2.next();
                    if (!bz2.e()) {
                        bz2.c(c9006xW2Arr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.k();
            throw th;
        }
    }
}

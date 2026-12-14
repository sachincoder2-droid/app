package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class L63 {
    public static final Object a = new Object();

    public static final void a(WorkDatabase workDatabase, QQ qq, VV2 vv2) {
        int i;
        ArrayList arrayListK = AbstractC6820pM.k(vv2);
        int i2 = 0;
        while (!arrayListK.isEmpty()) {
            if (arrayListK.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            List list = ((VV2) arrayListK.remove(AbstractC6820pM.f(arrayListK))).f;
            if (list.isEmpty()) {
                i = 0;
            } else {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if ((!((AbstractC8202uW2) it.next()).b.j.h.isEmpty()) && (i = i + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
            i2 += i;
        }
        if (i2 == 0) {
            return;
        }
        C9274yW2 c9274yW2U = workDatabase.u();
        c9274yW2U.getClass();
        DW1 dw1G = DW1.g(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase workDatabase2 = (WorkDatabase) c9274yW2U.a;
        workDatabase2.b();
        Cursor cursorN = workDatabase2.n(dw1G, null);
        try {
            int i3 = cursorN.moveToFirst() ? cursorN.getInt(0) : 0;
            cursorN.close();
            dw1G.m();
            int i4 = i3 + i2;
            int i5 = qq.h;
            if (i4 > i5) {
                throw new IllegalArgumentException(AbstractC3708dj.l(AbstractC1329Mu.k(i5, i3, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: "), i2, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
            }
        } catch (Throwable th) {
            cursorN.close();
            dw1G.m();
            throw th;
        }
    }

    public static AbstractC2439Xl1 b(C2647Zl1 c2647Zl1) {
        Iterator it = Z42.h(c2647Zl1.j(c2647Zl1.Y, true), C0880Il1.V).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return (AbstractC2439Xl1) next;
    }

    public static final void c() {
        throw new UnsupportedOperationException();
    }
}

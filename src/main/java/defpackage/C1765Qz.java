package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* JADX INFO: renamed from: Qz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1765Qz extends AbstractRunnableC1869Rz {
    public final /* synthetic */ C5791lW2 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;

    public C1765Qz(C5791lW2 c5791lW2, String str, boolean z) {
        this.P = c5791lW2;
        this.Q = str;
        this.R = z;
    }

    @Override // defpackage.AbstractRunnableC1869Rz
    public final void b() {
        C5791lW2 c5791lW2 = this.P;
        WorkDatabase workDatabase = c5791lW2.j;
        workDatabase.c();
        try {
            Iterator it = workDatabase.u().n(this.Q).iterator();
            while (it.hasNext()) {
                AbstractRunnableC1869Rz.a(c5791lW2, (String) it.next());
            }
            workDatabase.p();
            workDatabase.k();
            if (this.R) {
                FZ1.b(c5791lW2.i, c5791lW2.j, c5791lW2.l);
            }
        } catch (Throwable th) {
            workDatabase.k();
            throw th;
        }
    }
}

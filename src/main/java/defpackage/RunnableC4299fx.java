package defpackage;

import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: fx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC4299fx implements Runnable {
    public final /* synthetic */ int O;
    public final int P;
    public final Object Q;

    public /* synthetic */ RunnableC4299fx(Object obj, int i, int i2) {
        this.O = i2;
        this.Q = obj;
        this.P = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                Cg3 cg3 = (Cg3) ((C1563Pa1) this.Q).P;
                if (cg3 != null) {
                    cg3.e(this.P);
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) this.Q;
                int size = arrayList.size();
                int i = 0;
                if (this.P == 1) {
                    while (i < size) {
                        ((AbstractC6212n50) arrayList.get(i)).b();
                        i++;
                    }
                } else {
                    while (i < size) {
                        ((AbstractC6212n50) arrayList.get(i)).a();
                        i++;
                    }
                }
                break;
            case 2:
                ((SystemForegroundService) this.Q).S.cancel(this.P);
                break;
            default:
                ((EY2) this.Q).j(this.P);
                break;
        }
    }

    public RunnableC4299fx(List list, int i, Throwable th) {
        this.O = 1;
        Re3.e(list, "initCallbacks cannot be null");
        this.Q = new ArrayList(list);
        this.P = i;
    }
}

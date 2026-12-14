package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class N23 extends PhantomReference {
    public final Set a;
    public final Runnable b;

    public /* synthetic */ N23(C3323cI c3323cI, ReferenceQueue referenceQueue, Set set, RunnableC7819t50 runnableC7819t50) {
        super(c3323cI, referenceQueue);
        this.a = set;
        this.b = runnableC7819t50;
    }
}

package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class B70 implements InterfaceC6408no2, QM1 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public B70(Executor executor) {
        this.c = executor;
    }

    public final void a(C2485Xx c2485Xx) {
        Executor executor = this.c;
        synchronized (this) {
            try {
                executor.getClass();
                if (!this.a.containsKey(AbstractC4986iW.class)) {
                    this.a.put(AbstractC4986iW.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.a.get(AbstractC4986iW.class)).put(c2485Xx, executor);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: ej, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3975ej extends AbstractC1327Mt1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(AbstractC3975ej.class, Object.class, "_consensus$volatile");
    private volatile /* synthetic */ Object _consensus$volatile = AbstractC9264yU0.b;

    @Override // defpackage.AbstractC1327Mt1
    public final Object a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        C2659Zo1 c2659Zo1 = AbstractC9264yU0.b;
        if (obj2 == c2659Zo1) {
            C2659Zo1 c2659Zo1C = c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == c2659Zo1) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c2659Zo1, c2659Zo1C)) {
                    if (atomicReferenceFieldUpdater.get(this) != c2659Zo1) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                    }
                }
                obj2 = c2659Zo1C;
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract C2659Zo1 c(Object obj);
}

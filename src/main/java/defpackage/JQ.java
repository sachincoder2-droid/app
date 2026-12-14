package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class JQ {
    public static final /* synthetic */ AtomicReferenceFieldUpdater O = AtomicReferenceFieldUpdater.newUpdater(JQ.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater P = AtomicReferenceFieldUpdater.newUpdater(JQ.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public JQ(JQ jq) {
        this._prev$volatile = jq;
    }

    public final void a() {
        P.set(this, null);
    }

    public final JQ c() {
        Object obj = O.get(this);
        if (obj == AbstractC8746wY2.a) {
            return null;
        }
        return (JQ) obj;
    }

    public abstract boolean d();

    public final void e() {
        JQ jqC;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
            JQ jq = (JQ) atomicReferenceFieldUpdater.get(this);
            while (jq != null && jq.d()) {
                jq = (JQ) atomicReferenceFieldUpdater.get(jq);
            }
            JQ jqC2 = c();
            while (jqC2.d() && (jqC = jqC2.c()) != null) {
                jqC2 = jqC;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(jqC2);
                JQ jq2 = ((JQ) obj) == null ? null : jq;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(jqC2, obj, jq2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(jqC2) != obj) {
                    }
                }
            }
            if (jq != null) {
                O.set(jq, jqC2);
            }
            if (!jqC2.d() || jqC2.c() == null) {
                if (jq == null || !jq.d()) {
                    return;
                }
            }
        }
    }
}

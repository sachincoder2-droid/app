package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: fa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4201fa2 {
    public Object a;
    public Object b;
    public final Object c;

    public AbstractC4201fa2(WorkDatabase workDatabase) {
        this.a = workDatabase;
        this.b = new AtomicBoolean(false);
        this.c = new C3208br2(new C4956iO1(this, 11));
    }

    public C9323yh0 a() {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.a();
        if (((AtomicBoolean) this.b).compareAndSet(false, true)) {
            return (C9323yh0) ((C3208br2) this.c).getValue();
        }
        String strD = d();
        workDatabase.a();
        workDatabase.b();
        return workDatabase.h().m0().g(strD);
    }

    public AbstractC8202uW2 b() {
        AbstractC8202uW2 abstractC8202uW2C = c();
        C5504kS c5504kS = ((C9006xW2) this.b).j;
        boolean z = (c5504kS.h.isEmpty() ^ true) || c5504kS.d || c5504kS.b || c5504kS.c;
        C9006xW2 c9006xW2 = (C9006xW2) this.b;
        if (c9006xW2.q) {
            if (!(!z)) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints".toString());
            }
            if (c9006xW2.g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed".toString());
            }
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        this.a = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        C9006xW2 c9006xW3 = (C9006xW2) this.b;
        this.b = new C9006xW2(string, c9006xW3.b, c9006xW3.c, c9006xW3.d, new C4182fW(c9006xW3.e), new C4182fW(c9006xW3.f), c9006xW3.g, c9006xW3.h, c9006xW3.i, new C5504kS(c9006xW3.j), c9006xW3.k, c9006xW3.l, c9006xW3.m, c9006xW3.n, c9006xW3.o, c9006xW3.p, c9006xW3.q, c9006xW3.r, c9006xW3.s, c9006xW3.u, c9006xW3.v, c9006xW3.w, 524288);
        return abstractC8202uW2C;
    }

    public abstract AbstractC8202uW2 c();

    public abstract String d();

    public void e(C9323yh0 c9323yh0) {
        if (c9323yh0 == ((C9323yh0) ((C3208br2) this.c).getValue())) {
            ((AtomicBoolean) this.b).set(false);
        }
    }

    public AbstractC4201fa2(Class cls) {
        this.a = UUID.randomUUID();
        this.b = new C9006xW2(((UUID) this.a).toString(), 0, cls.getName(), (String) null, (C4182fW) null, (C4182fW) null, 0L, 0L, 0L, (C5504kS) null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, 8388602);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(PU0.f(1));
        AbstractC0450Ei.O(strArr, linkedHashSet);
        this.c = linkedHashSet;
    }
}

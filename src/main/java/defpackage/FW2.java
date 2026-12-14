package defpackage;

import android.content.Context;
import android.database.Cursor;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class FW2 implements Runnable {
    public static final /* synthetic */ int f0 = 0;
    public final Context O;
    public final String P;
    public final C9006xW2 Q;
    public AbstractC8704wO0 R;
    public final C6595oW2 S;
    public final QQ U;
    public final C7781sx0 V;
    public final InterfaceC2626Zg0 W;
    public final WorkDatabase X;
    public final C9274yW2 Y;
    public final NY Z;
    public final List a0;
    public String b0;
    public AbstractC8436vO0 T = new C7632sO0();
    public final C52 c0 = new C52();
    public final C52 d0 = new C52();
    public volatile int e0 = -256;

    static {
        Ki3.U("WorkerWrapper");
    }

    public FW2(IN in) {
        this.O = (Context) in.a;
        this.S = (C6595oW2) in.c;
        this.W = (InterfaceC2626Zg0) in.b;
        C9006xW2 c9006xW2 = (C9006xW2) in.f;
        this.Q = c9006xW2;
        this.P = c9006xW2.a;
        this.R = null;
        QQ qq = (QQ) in.d;
        this.U = qq;
        this.V = qq.c;
        WorkDatabase workDatabase = (WorkDatabase) in.e;
        this.X = workDatabase;
        this.Y = workDatabase.u();
        this.Z = workDatabase.f();
        this.a0 = (List) in.g;
    }

    public final void a(AbstractC8436vO0 abstractC8436vO0) {
        boolean z = abstractC8436vO0 instanceof C8168uO0;
        C9006xW2 c9006xW2 = this.Q;
        if (!z) {
            if (abstractC8436vO0 instanceof C7900tO0) {
                Ki3.w().getClass();
                c();
                return;
            }
            Ki3.w().getClass();
            if (c9006xW2.c()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        Ki3.w().getClass();
        if (c9006xW2.c()) {
            d();
            return;
        }
        NY ny = this.Z;
        String str = this.P;
        C9274yW2 c9274yW2 = this.Y;
        WorkDatabase workDatabase = this.X;
        workDatabase.c();
        try {
            c9274yW2.y(3, str);
            c9274yW2.x(str, ((C8168uO0) this.T).a);
            this.V.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str2 : ny.y(str)) {
                if (c9274yW2.l(str2) == 5 && ny.D(str2)) {
                    Ki3.w().getClass();
                    c9274yW2.y(1, str2);
                    c9274yW2.w(jCurrentTimeMillis, str2);
                }
            }
            workDatabase.p();
        } finally {
            workDatabase.k();
            e(false);
        }
    }

    public final void b() {
        if (h()) {
            return;
        }
        this.X.c();
        try {
            int iL = this.Y.l(this.P);
            this.X.t().i(this.P);
            if (iL == 0) {
                e(false);
            } else if (iL == 2) {
                a(this.T);
            } else if (!AbstractC8442vP2.a(iL)) {
                this.e0 = -512;
                c();
            }
            this.X.p();
        } finally {
            this.X.k();
        }
    }

    public final void c() {
        String str = this.P;
        C9274yW2 c9274yW2 = this.Y;
        WorkDatabase workDatabase = this.X;
        workDatabase.c();
        try {
            c9274yW2.y(1, str);
            this.V.getClass();
            c9274yW2.w(System.currentTimeMillis(), str);
            c9274yW2.t(this.Q.v, str);
            c9274yW2.q(-1L, str);
            workDatabase.p();
        } finally {
            workDatabase.k();
            e(true);
        }
    }

    public final void d() {
        String str = this.P;
        C9274yW2 c9274yW2 = this.Y;
        WorkDatabase workDatabase = this.X;
        workDatabase.c();
        try {
            this.V.getClass();
            c9274yW2.w(System.currentTimeMillis(), str);
            WorkDatabase workDatabase2 = (WorkDatabase) c9274yW2.a;
            c9274yW2.y(1, str);
            workDatabase2.b();
            C6688or2 c6688or2 = (C6688or2) c9274yW2.j;
            C9323yh0 c9323yh0A = c6688or2.a();
            if (str == null) {
                c9323yh0A.A(1);
            } else {
                c9323yh0A.q(1, str);
            }
            workDatabase2.c();
            try {
                c9323yh0A.d();
                workDatabase2.p();
                workDatabase2.k();
                c6688or2.e(c9323yh0A);
                c9274yW2.t(this.Q.v, str);
                workDatabase2.b();
                C6688or2 c6688or3 = (C6688or2) c9274yW2.f;
                C9323yh0 c9323yh0A2 = c6688or3.a();
                if (str == null) {
                    c9323yh0A2.A(1);
                } else {
                    c9323yh0A2.q(1, str);
                }
                workDatabase2.c();
                try {
                    c9323yh0A2.d();
                    workDatabase2.p();
                    workDatabase2.k();
                    c6688or3.e(c9323yh0A2);
                    c9274yW2.q(-1L, str);
                    workDatabase.p();
                    workDatabase.k();
                    e(false);
                } catch (Throwable th) {
                    workDatabase2.k();
                    c6688or3.e(c9323yh0A2);
                    throw th;
                }
            } catch (Throwable th2) {
                workDatabase2.k();
                c6688or2.e(c9323yh0A);
                throw th2;
            }
        } catch (Throwable th3) {
            workDatabase.k();
            e(false);
            throw th3;
        }
    }

    public final void e(boolean z) {
        this.X.c();
        try {
            C9274yW2 c9274yW2U = this.X.u();
            c9274yW2U.getClass();
            DW1 dw1G = DW1.g(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            WorkDatabase workDatabase = (WorkDatabase) c9274yW2U.a;
            workDatabase.b();
            Cursor cursorN = workDatabase.n(dw1G, null);
            try {
                boolean z2 = cursorN.moveToFirst() && cursorN.getInt(0) != 0;
                cursorN.close();
                dw1G.m();
                if (!z2) {
                    AbstractC1655Px1.a(this.O, RescheduleReceiver.class, false);
                }
                if (z) {
                    this.Y.y(1, this.P);
                    this.Y.z(this.e0, this.P);
                    this.Y.q(-1L, this.P);
                }
                this.X.p();
                this.X.k();
                this.c0.j(Boolean.valueOf(z));
            } catch (Throwable th) {
                cursorN.close();
                dw1G.m();
                throw th;
            }
        } catch (Throwable th2) {
            this.X.k();
            throw th2;
        }
    }

    public final void f() {
        if (this.Y.l(this.P) == 2) {
            Ki3.w().getClass();
            e(true);
        } else {
            Ki3.w().getClass();
            e(false);
        }
    }

    public final void g() {
        String str = this.P;
        WorkDatabase workDatabase = this.X;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean zIsEmpty = linkedList.isEmpty();
                C9274yW2 c9274yW2 = this.Y;
                if (zIsEmpty) {
                    C4182fW c4182fW = ((C7632sO0) this.T).a;
                    c9274yW2.t(this.Q.v, str);
                    c9274yW2.x(str, c4182fW);
                    workDatabase.p();
                    return;
                }
                String str2 = (String) linkedList.remove();
                if (c9274yW2.l(str2) != 6) {
                    c9274yW2.y(4, str2);
                }
                linkedList.addAll(this.Z.y(str2));
            }
        } finally {
            workDatabase.k();
            e(false);
        }
    }

    public final boolean h() {
        if (this.e0 == -256) {
            return false;
        }
        Ki3.w().getClass();
        int iL = this.Y.l(this.P);
        if (iL == 0) {
            e(false);
        } else {
            e(!AbstractC8442vP2.a(iL));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b A[Catch: all -> 0x0065, TryCatch #1 {all -> 0x0065, blocks: (B:14:0x004f, B:16:0x0053, B:20:0x0068, B:22:0x006e, B:24:0x0072, B:32:0x009a, B:29:0x007b, B:31:0x008c), top: B:101:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c A[Catch: all -> 0x0065, TryCatch #1 {all -> 0x0065, blocks: (B:14:0x004f, B:16:0x0053, B:20:0x0068, B:22:0x006e, B:24:0x0072, B:32:0x009a, B:29:0x007b, B:31:0x008c), top: B:101:0x004f }] */
    @Override // java.lang.Runnable
    public final void run() {
        OA0 oa0;
        boolean z = false;
        StringBuilder sb = new StringBuilder("Work [ id=");
        String str = this.P;
        sb.append(str);
        sb.append(", tags={ ");
        List<String> list = this.a0;
        boolean z2 = true;
        boolean z3 = true;
        for (String str2 : list) {
            if (z3) {
                z3 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str2);
        }
        sb.append(" } ]");
        this.b0 = sb.toString();
        C9006xW2 c9006xW2 = this.Q;
        if (h()) {
            return;
        }
        WorkDatabase workDatabase = this.X;
        workDatabase.c();
        try {
            if (c9006xW2.b == 1) {
                if (c9006xW2.c()) {
                    this.V.getClass();
                    if (System.currentTimeMillis() < c9006xW2.a()) {
                        Ki3.w().getClass();
                        e(true);
                        workDatabase.p();
                    }
                } else if (c9006xW2.b == 1 && c9006xW2.k > 0) {
                    this.V.getClass();
                    if (System.currentTimeMillis() < c9006xW2.a()) {
                        Ki3.w().getClass();
                        e(true);
                        workDatabase.p();
                    }
                }
                workDatabase.p();
                workDatabase.k();
                boolean zC = c9006xW2.c();
                C4182fW c4182fWA = c9006xW2.e;
                C9274yW2 c9274yW2 = this.Y;
                QQ qq = this.U;
                if (!zC) {
                    Ki3 ki3 = qq.e;
                    String str3 = c9006xW2.d;
                    ki3.getClass();
                    int i = PA0.a;
                    try {
                        oa0 = (OA0) Class.forName(str3).getDeclaredConstructor(null).newInstance(null);
                    } catch (Exception unused) {
                        Ki3.w().getClass();
                        oa0 = null;
                    }
                    if (oa0 == null) {
                        Ki3.w().getClass();
                        g();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(c4182fWA);
                    c9274yW2.getClass();
                    DW1 dw1G = DW1.g(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                    if (str == null) {
                        dw1G.A(1);
                    } else {
                        dw1G.q(1, str);
                    }
                    WorkDatabase workDatabase2 = (WorkDatabase) c9274yW2.a;
                    workDatabase2.b();
                    Cursor cursorN = workDatabase2.n(dw1G, null);
                    try {
                        ArrayList arrayList2 = new ArrayList(cursorN.getCount());
                        while (cursorN.moveToNext()) {
                            arrayList2.add(C4182fW.a(cursorN.isNull(0) ? null : cursorN.getBlob(0)));
                        }
                        cursorN.close();
                        dw1G.m();
                        arrayList.addAll(arrayList2);
                        c4182fWA = oa0.a(arrayList);
                    } catch (Throwable th) {
                        cursorN.close();
                        dw1G.m();
                        throw th;
                    }
                }
                UUID uuidFromString = UUID.fromString(str);
                ExecutorService executorService = qq.a;
                InterfaceC2626Zg0 interfaceC2626Zg0 = this.W;
                C6595oW2 c6595oW2 = this.S;
                C3115bW2 c3115bW2 = new C3115bW2(workDatabase, interfaceC2626Zg0, c6595oW2);
                WorkerParameters workerParameters = new WorkerParameters();
                workerParameters.a = uuidFromString;
                workerParameters.b = c4182fWA;
                new HashSet(list);
                workerParameters.c = executorService;
                workerParameters.d = c6595oW2;
                EW2 ew2 = qq.d;
                workerParameters.e = ew2;
                if (this.R == null) {
                    Context context = this.O;
                    String str4 = c9006xW2.c;
                    ew2.getClass();
                    this.R = EW2.a(context, str4, workerParameters);
                }
                AbstractC8704wO0 abstractC8704wO0 = this.R;
                if (abstractC8704wO0 == null) {
                    Ki3.w().getClass();
                    g();
                    return;
                }
                if (abstractC8704wO0.R) {
                    Ki3.w().getClass();
                    g();
                    return;
                }
                abstractC8704wO0.R = true;
                workDatabase.c();
                try {
                    if (c9274yW2.l(str) == 1) {
                        c9274yW2.y(2, str);
                        WorkDatabase workDatabase3 = (WorkDatabase) c9274yW2.a;
                        workDatabase3.b();
                        C6688or2 c6688or2 = (C6688or2) c9274yW2.i;
                        C9323yh0 c9323yh0A = c6688or2.a();
                        if (str == null) {
                            c9323yh0A.A(1);
                        } else {
                            c9323yh0A.q(1, str);
                        }
                        workDatabase3.c();
                        try {
                            c9323yh0A.d();
                            workDatabase3.p();
                            workDatabase3.k();
                            c6688or2.e(c9323yh0A);
                            c9274yW2.z(-256, str);
                        } catch (Throwable th2) {
                            workDatabase3.k();
                            c6688or2.e(c9323yh0A);
                            throw th2;
                        }
                    } else {
                        z2 = false;
                    }
                    workDatabase.p();
                    workDatabase.k();
                    if (!z2) {
                        f();
                        return;
                    }
                    if (h()) {
                        return;
                    }
                    ZV2 zv2 = new ZV2(this.O, this.Q, this.R, c3115bW2, this.S);
                    c6595oW2.d.execute(zv2);
                    C52 c52 = zv2.O;
                    PO1 po1 = new PO1(17, this, c52);
                    ExecutorC3510d00 executorC3510d00 = new ExecutorC3510d00(3);
                    C52 c53 = this.d0;
                    c53.a(po1, executorC3510d00);
                    c52.a(new RunnableC2218Vi0(this, c52, z, 15), c6595oW2.d);
                    c53.a(new RunnableC5804la(this, this.b0), c6595oW2.a);
                    return;
                } catch (Throwable th3) {
                    workDatabase.k();
                    throw th3;
                }
            }
            f();
            workDatabase.p();
            Ki3.w().getClass();
            workDatabase.k();
        } catch (Throwable th4) {
            workDatabase.k();
            throw th4;
        }
    }
}

package defpackage;

import android.os.Trace;
import java.util.List;

/* JADX INFO: renamed from: mK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6010mK1 implements InterfaceC3065bK0 {
    public final int a;
    public final long b;
    public final C6278nK1 c;
    public InterfaceC3998eo2 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public C6385nj h;
    public boolean i;
    public final /* synthetic */ C2231Vl1 j;

    public C6010mK1(C2231Vl1 c2231Vl1, int i, long j, C6278nK1 c6278nK1) {
        this.j = c2231Vl1;
        this.a = i;
        this.b = j;
        this.c = c6278nK1;
    }

    @Override // defpackage.InterfaceC3065bK0
    public final void a() {
        this.i = true;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0120 A[Catch: all -> 0x0112, TryCatch #0 {all -> 0x0112, blocks: (B:57:0x00dc, B:59:0x00e4, B:61:0x00ea, B:65:0x00f6, B:67:0x0102, B:69:0x010f, B:68:0x0105, B:72:0x0114, B:73:0x0118, B:75:0x0120, B:79:0x0130, B:80:0x0136), top: B:120:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0130 A[Catch: all -> 0x0112, LOOP:1: B:73:0x0118->B:79:0x0130, LOOP_END, TryCatch #0 {all -> 0x0112, blocks: (B:57:0x00dc, B:59:0x00e4, B:61:0x00ea, B:65:0x00f6, B:67:0x0102, B:69:0x010f, B:68:0x0105, B:72:0x0114, B:73:0x0118, B:75:0x0120, B:79:0x0130, B:80:0x0136), top: B:120:0x00dc }] */
    public final boolean b(C4873i5 c4873i5) {
        List list;
        List list2;
        if (!c()) {
            return false;
        }
        Object objD = ((SJ0) ((RJ0) this.j.P).b.a()).d(this.a);
        boolean z = this.d != null;
        C6278nK1 c6278nK1 = this.c;
        if (!z) {
            long jC = (objD == null || ((C2639Zj1) c6278nK1.Q).b(objD) < 0) ? c6278nK1.O : ((C2639Zj1) c6278nK1.Q).c(objD);
            long jH = c4873i5.h();
            if ((!this.i || jH <= 0) && jC >= jH) {
                return true;
            }
            long jNanoTime = System.nanoTime();
            Trace.beginSection("compose:lazy:prefetch:compose");
            try {
                d();
                Trace.endSection();
                long jNanoTime2 = System.nanoTime() - jNanoTime;
                if (objD != null) {
                    C2639Zj1 c2639Zj1 = (C2639Zj1) c6278nK1.Q;
                    int iB = c2639Zj1.b(objD);
                    ((C2639Zj1) c6278nK1.Q).e(C6278nK1.a(c6278nK1, jNanoTime2, iB >= 0 ? c2639Zj1.c[iB] : 0L), objD);
                }
                c6278nK1.O = C6278nK1.a(c6278nK1, jNanoTime2, c6278nK1.O);
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!this.i) {
            if (!this.g) {
                if (c4873i5.h() <= 0) {
                    return true;
                }
                Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                try {
                    this.h = f();
                    this.g = true;
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            C6385nj c6385nj = this.h;
            if (c6385nj != null) {
                List[] listArr = (List[]) c6385nj.R;
                int i = c6385nj.O;
                List list3 = (List) c6385nj.Q;
                if (i < list3.size()) {
                    if (!(!((C6010mK1) c6385nj.S).f)) {
                        throw new IllegalStateException("Should not execute nested prefetch on canceled request".toString());
                    }
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (c6385nj.O < list3.size()) {
                        try {
                            if (listArr[c6385nj.O] != null) {
                                list = listArr[c6385nj.O];
                                while (c6385nj.P < list.size()) {
                                    if (((C6010mK1) list.get(c6385nj.P)).b(c4873i5)) {
                                        c6385nj.P++;
                                    }
                                }
                                c6385nj.P = 0;
                                c6385nj.O++;
                            } else if (c4873i5.h() > 0) {
                                int i2 = c6385nj.O;
                                C3332cK0 c3332cK0 = (C3332cK0) list3.get(i2);
                                InterfaceC0139Bi0 interfaceC0139Bi0 = c3332cK0.a;
                                if (interfaceC0139Bi0 == null) {
                                    list2 = Q50.O;
                                } else {
                                    C2797aK0 c2797aK0 = new C2797aK0(c3332cK0);
                                    interfaceC0139Bi0.k(c2797aK0);
                                    list2 = c2797aK0.a;
                                }
                                listArr[i2] = list2;
                                list = listArr[c6385nj.O];
                                while (c6385nj.P < list.size()) {
                                    if (((C6010mK1) list.get(c6385nj.P)).b(c4873i5)) {
                                        c6385nj.P++;
                                    }
                                }
                                c6385nj.P = 0;
                                c6385nj.O++;
                            }
                            Trace.endSection();
                            return true;
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                    Trace.endSection();
                }
            }
        }
        if (!this.e) {
            long j = this.b;
            int i3 = (int) (3 & j);
            int i4 = (((i3 & 2) >> 1) * 3) + ((i3 & 1) << 1);
            if ((((int) (j >> 33)) & ((1 << (i4 + 13)) - 1)) - 1 != 0) {
                if ((((1 << (18 - i4)) - 1) & ((int) (j >> (i4 + 46)))) - 1 != 0) {
                    long jC2 = (objD == null || ((C2639Zj1) c6278nK1.R).b(objD) < 0) ? c6278nK1.P : ((C2639Zj1) c6278nK1.R).c(objD);
                    long jH2 = c4873i5.h();
                    if ((!this.i || jH2 <= 0) && jC2 >= jH2) {
                        return true;
                    }
                    long jNanoTime3 = System.nanoTime();
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        e(j);
                        Trace.endSection();
                        long jNanoTime4 = System.nanoTime() - jNanoTime3;
                        if (objD != null) {
                            C2639Zj1 c2639Zj2 = (C2639Zj1) c6278nK1.R;
                            int iB2 = c2639Zj2.b(objD);
                            ((C2639Zj1) c6278nK1.R).e(C6278nK1.a(c6278nK1, jNanoTime4, iB2 >= 0 ? c2639Zj2.c[iB2] : 0L), objD);
                        }
                        c6278nK1.P = C6278nK1.a(c6278nK1, jNanoTime4, c6278nK1.P);
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
            }
        }
        return false;
    }

    public final boolean c() {
        if (!this.f) {
            int iA = ((SJ0) ((RJ0) this.j.P).b.a()).a();
            int i = this.a;
            if (i >= 0 && i < iA) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC3065bK0
    public final void cancel() {
        if (this.f) {
            return;
        }
        this.f = true;
        InterfaceC3998eo2 interfaceC3998eo2 = this.d;
        if (interfaceC3998eo2 != null) {
            interfaceC3998eo2.a();
        }
        this.d = null;
    }

    public final void d() {
        if (!c()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()".toString());
        }
        if (this.d != null) {
            throw new IllegalArgumentException("Request was already composed!".toString());
        }
        C2231Vl1 c2231Vl1 = this.j;
        SJ0 sj0 = (SJ0) ((RJ0) c2231Vl1.P).b.a();
        int i = this.a;
        Object key = sj0.getKey(i);
        this.d = ((C4534go2) c2231Vl1.Q).a().g(key, ((RJ0) c2231Vl1.P).a(i, key, sj0.d(i)));
    }

    public final void e(long j) {
        if (!(!this.f)) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()".toString());
        }
        if (!(!this.e)) {
            throw new IllegalArgumentException("Request was already measured!".toString());
        }
        this.e = true;
        InterfaceC3998eo2 interfaceC3998eo2 = this.d;
        if (interfaceC3998eo2 == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()".toString());
        }
        int iB = interfaceC3998eo2.b();
        for (int i = 0; i < iB; i++) {
            interfaceC3998eo2.d(i, j);
        }
    }

    public final C6385nj f() {
        InterfaceC3998eo2 interfaceC3998eo2 = this.d;
        if (interfaceC3998eo2 == null) {
            throw new IllegalArgumentException("Should precompose before resolving nested prefetch states".toString());
        }
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        interfaceC3998eo2.c(new C0524Fa1(c5766lQ1, 4));
        List list = (List) c5766lQ1.O;
        if (list == null) {
            return null;
        }
        C6385nj c6385nj = new C6385nj();
        c6385nj.S = this;
        c6385nj.Q = list;
        c6385nj.R = new List[list.size()];
        if (!list.isEmpty()) {
            return c6385nj;
        }
        throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.a);
        sb.append(", constraints = ");
        sb.append((Object) C5772lS.l(this.b));
        sb.append(", isComposed = ");
        sb.append(this.d != null);
        sb.append(", isMeasured = ");
        sb.append(this.e);
        sb.append(", isCanceled = ");
        return PU1.e(sb, this.f, " }");
    }
}

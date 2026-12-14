package defpackage;

import java.io.File;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: oU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6587oU2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public T10 S;
    public long T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C7658sU2 W;
    public final /* synthetic */ T10 X;
    public final /* synthetic */ Y10 Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6587oU2(C7658sU2 c7658sU2, T10 t10, Y10 y10, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c7658sU2;
        this.X = t10;
        this.Y = y10;
        this.Z = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6587oU2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6587oU2 c6587oU2 = new C6587oU2(this.W, this.X, this.Y, this.Z, interfaceC4174fU);
        c6587oU2.V = obj;
        return c6587oU2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cf A[Catch: all -> 0x00dc, TRY_LEAVE, TryCatch #4 {all -> 0x00dc, blocks: (B:7:0x0013, B:38:0x00c7, B:40:0x00cf, B:34:0x00b5), top: B:78:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa A[Catch: all -> 0x0108, TryCatch #2 {all -> 0x0108, blocks: (B:43:0x00ee, B:45:0x00fa, B:46:0x00fc, B:48:0x0100, B:51:0x010a), top: B:74:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0100 A[Catch: all -> 0x0108, TryCatch #2 {all -> 0x0108, blocks: (B:43:0x00ee, B:45:0x00fa, B:46:0x00fc, B:48:0x0100, B:51:0x010a), top: B:74:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v18, types: [hN, jE0] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v3, types: [S10] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        T10 t10;
        C3520d20 c3520d20;
        Y10 y10;
        long j;
        U10 u10;
        long jCurrentTimeMillis;
        XU xu = XU.O;
        ?? q10 = this.U;
        try {
            try {
                if (q10 != 0) {
                    if (q10 == 1) {
                        jCurrentTimeMillis = this.T;
                        Gg3.i(obj);
                    } else {
                        if (q10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        t10 = this.S;
                        S10 s10 = (S10) this.V;
                        Gg3.i(obj);
                        q10 = s10;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        K42.o(K42.a, t10.a, ((R10) q10).a, true, 4);
                    }
                    C7658sU2 c7658sU2 = this.W;
                    C3520d20 c3520d21 = C7658sU2.o;
                    c7658sU2.getClass();
                    c3520d20 = C7658sU2.o;
                    y10 = this.Y;
                    j = C4133fJ2.b.get();
                    synchronized (c3520d20) {
                        try {
                            u10 = (U10) c3520d20.d.get(y10.a);
                            if ((u10 != null ? u10.b : null) == y10.c) {
                                c3520d20.d.remove(y10.a);
                            }
                            c3520d20.e.put(y10.a, new P10(y10.b, q10, ((Number) c3520d20.a.a()).longValue(), j));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ((C4682hN) y10.c).j0(q10);
                    return UG2.a;
                }
                Gg3.i(obj);
                WU wu = (WU) this.V;
                jCurrentTimeMillis = System.currentTimeMillis();
                LS1 ls1 = this.W.g;
                T10 t11 = this.X;
                String str = t11.a;
                String str2 = t11.b;
                String str3 = t11.c;
                String str4 = t11.d;
                String str5 = t11.e;
                this.V = wu;
                this.T = jCurrentTimeMillis;
                this.U = 1;
                obj = ls1.k(str, str2, str3, str4, str5, this);
                if (obj == xu) {
                    return xu;
                }
                C5764lQ c5764lQ = (C5764lQ) obj;
                q10 = c5764lQ != null ? new R10(c5764lQ.b) : new Q10();
            } catch (CancellationException e) {
                C7658sU2 c7658sU3 = this.W;
                C3520d20 c3520d22 = C7658sU2.o;
                c7658sU3.getClass();
                C3520d20 c3520d23 = C7658sU2.o;
                Y10 y11 = this.Y;
                synchronized (c3520d23) {
                    U10 u11 = (U10) c3520d23.d.get(y11.a);
                    if ((u11 != null ? u11.b : null) == y11.c) {
                        c3520d23.d.remove(y11.a);
                    }
                    ((C4682hN) y11.c).v0(new O10());
                    throw e;
                }
            } catch (Exception e2) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("WHATSAPP draft threw ".concat(e2.getClass().getSimpleName()));
                q10 = new Q10();
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > 30000) {
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c("WHATSAPP draft late ms=" + jCurrentTimeMillis2 + " written=" + (q10 instanceof R10));
            }
            if (q10 instanceof R10) {
                C7658sU2 c7658sU4 = this.W;
                T10 t12 = this.X;
                boolean z = this.Z;
                String str6 = t12.a;
                this.V = q10;
                this.S = t12;
                this.U = 2;
                C3520d20 c3520d24 = C7658sU2.o;
                obj = c7658sU4.p(this, str6, z);
                if (obj == xu) {
                    return xu;
                }
                t10 = t12;
                q10 = q10;
                if (((Boolean) obj).booleanValue()) {
                    K42.o(K42.a, t10.a, ((R10) q10).a, true, 4);
                }
            }
        } catch (Throwable unused) {
        }
        C7658sU2 c7658sU5 = this.W;
        C3520d20 c3520d25 = C7658sU2.o;
        c7658sU5.getClass();
        c3520d20 = C7658sU2.o;
        y10 = this.Y;
        j = C4133fJ2.b.get();
        synchronized (c3520d20) {
            u10 = (U10) c3520d20.d.get(y10.a);
            if ((u10 != null ? u10.b : null) == y10.c) {
                c3520d20.d.remove(y10.a);
            }
            c3520d20.e.put(y10.a, new P10(y10.b, q10, ((Number) c3520d20.a.a()).longValue(), j));
            ((C4682hN) y10.c).j0(q10);
            return UG2.a;
        }
    }
}

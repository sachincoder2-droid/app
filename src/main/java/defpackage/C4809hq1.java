package defpackage;

import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: hq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4809hq1 implements InterfaceC7607sI {
    public final AbstractC1362Nc0 a;
    public final C0516Ey1 b;
    public final H53 c;
    public final C6666om0 d;

    public C4809hq1(QE0 qe0, C0516Ey1 c0516Ey1) {
        H53 h53 = H53.W;
        this.a = qe0;
        this.b = c0516Ey1;
        this.c = h53;
        this.d = new C6666om0(7);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0086 A[Catch: FileNotFoundException -> 0x0087, TRY_ENTER, TRY_LEAVE, TryCatch #3 {FileNotFoundException -> 0x0087, blocks: (B:44:0x0086, B:20:0x0046), top: B:60:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(C4809hq1 c4809hq1, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4541gq1 c4541gq1;
        C4809hq1 c4809hq2;
        C3349cO1 c3349cO1;
        if (interfaceC4174fU instanceof C4541gq1) {
            c4541gq1 = (C4541gq1) interfaceC4174fU;
            int i = c4541gq1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4541gq1.V = i - Integer.MIN_VALUE;
            } else {
                c4541gq1 = new C4541gq1(c4809hq1, interfaceC4174fU);
            }
        } else {
            c4541gq1 = new C4541gq1(c4809hq1, interfaceC4174fU);
        }
        Object objR = c4541gq1.T;
        XU xu = XU.O;
        int i2 = c4541gq1.V;
        Throwable th = null;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3349cO1 = c4541gq1.S;
            c4809hq2 = c4541gq1.R;
            try {
                Gg3.i(objR);
                if (c3349cO1 != null) {
                    try {
                        c3349cO1.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                c4809hq1 = c4809hq2;
            } catch (Throwable th3) {
                th = th3;
                if (c3349cO1 != null) {
                    try {
                        c3349cO1.close();
                    } catch (Throwable th4) {
                        try {
                            AbstractC4887i73.a(th, th4);
                        } catch (FileNotFoundException e) {
                            e = e;
                            if (!c4809hq2.a.d(c4809hq2.b)) {
                                throw e;
                            }
                            c4809hq2.c.getClass();
                            return new C3179bk1(true);
                        }
                    }
                }
                c4809hq1 = c4809hq2;
                th = th;
                objR = null;
            }
            if (th == null) {
                return objR;
            }
            throw th;
        }
        Gg3.i(objR);
        if (!(!((AtomicBoolean) c4809hq1.d.P).get())) {
            throw new IllegalStateException("This scope has already been closed.".toString());
        }
        try {
            C3349cO1 c3349cO2 = new C3349cO1(c4809hq1.a.h(c4809hq1.b));
            try {
                H53 h53 = c4809hq1.c;
                c4541gq1.R = c4809hq1;
                c4541gq1.S = c3349cO2;
                c4541gq1.V = 1;
                objR = h53.r(c3349cO2);
                if (objR == xu) {
                    return xu;
                }
                c4809hq2 = c4809hq1;
                c3349cO1 = c3349cO2;
                if (c3349cO1 != null) {
                    c3349cO1.close();
                }
                c4809hq1 = c4809hq2;
                if (th == null) {
                    return objR;
                }
                throw th;
            } catch (Throwable th5) {
                th = th5;
                c4809hq2 = c4809hq1;
                c3349cO1 = c3349cO2;
                if (c3349cO1 != null) {
                    c3349cO1.close();
                }
                c4809hq1 = c4809hq2;
                th = th;
                objR = null;
            }
        } catch (FileNotFoundException e2) {
            c4809hq2 = c4809hq1;
            e = e2;
            if (!c4809hq2.a.d(c4809hq2.b)) {
                throw e;
            }
            c4809hq2.c.getClass();
            return new C3179bk1(true);
        }
    }

    @Override // defpackage.InterfaceC7607sI
    public final void close() {
        ((AtomicBoolean) this.d.P).set(true);
    }
}

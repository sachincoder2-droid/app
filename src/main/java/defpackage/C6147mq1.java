package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: mq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6147mq1 implements InterfaceC7607sI {
    public final AbstractC1362Nc0 a;
    public final C0516Ey1 b;
    public final C1252Ma2 c;
    public final InterfaceC0035Ai0 d;
    public final C6666om0 e = new C6666om0(7);
    public final C0772Hk1 f = AbstractC9162y53.a();

    public C6147mq1(QE0 qe0, C0516Ey1 c0516Ey1, C1252Ma2 c1252Ma2, C5076iq1 c5076iq1) {
        this.a = qe0;
        this.b = c0516Ey1;
        this.c = c1252Ma2;
        this.d = c5076iq1;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081 A[Catch: all -> 0x0082, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0082, blocks: (B:33:0x0081, B:42:0x0092, B:41:0x008f, B:38:0x008a), top: B:51:0x0020, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [mq1] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kq1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [mq1] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [mq1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [Dm2] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final Object a(C0365Dm2 c0365Dm2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        ?? c5611kq1;
        C4809hq1 c4809hq1;
        Throwable th;
        ?? r0;
        ?? r9;
        if (interfaceC4174fU instanceof C5611kq1) {
            C5611kq1 c5611kq2 = (C5611kq1) interfaceC4174fU;
            int i = c5611kq2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5611kq2.W = i - Integer.MIN_VALUE;
                c5611kq1 = c5611kq2;
            } else {
                c5611kq1 = new C5611kq1(this, interfaceC4174fU);
            }
        } else {
            c5611kq1 = new C5611kq1(this, interfaceC4174fU);
        }
        Object obj = c5611kq1.U;
        XU xu = XU.O;
        int i2 = c5611kq1.W;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0365Dm2 = c5611kq1.T;
                c4809hq1 = c5611kq1.S;
                c5611kq1 = c5611kq1.R;
                try {
                    Gg3.i(obj);
                    r0 = c5611kq1;
                    r9 = c0365Dm2;
                    try {
                        c4809hq1.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r9 != 0) {
                        r0.f.f(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        c4809hq1.close();
                    } catch (Throwable th4) {
                        AbstractC4887i73.a(th, th4);
                    }
                    throw th;
                }
            }
            Gg3.i(obj);
            if (!(!((AtomicBoolean) this.e.P).get())) {
                throw new IllegalStateException("StorageConnection has already been disposed.".toString());
            }
            boolean zE = this.f.e(null);
            try {
                C4809hq1 c4809hq2 = new C4809hq1((QE0) this.a, this.b);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zE);
                    c5611kq1.R = this;
                    c5611kq1.S = c4809hq2;
                    c5611kq1.T = zE;
                    c5611kq1.W = 1;
                    Object objI = c0365Dm2.i(c4809hq2, boolValueOf, c5611kq1);
                    if (objI == xu) {
                        return xu;
                    }
                    r0 = this;
                    c4809hq1 = c4809hq2;
                    obj = objI;
                    r9 = zE;
                    c4809hq1.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r9 != 0) {
                        r0.f.f(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    c5611kq1 = this;
                    c4809hq1 = c4809hq2;
                    th = th5;
                    c0365Dm2 = zE;
                    c4809hq1.close();
                    throw th;
                }
            } catch (Throwable th6) {
                c5611kq1 = this;
                th = th6;
                c0365Dm2 = zE;
                if (c0365Dm2 != 0) {
                    c5611kq1.f.f(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f4 A[Catch: all -> 0x0104, IOException -> 0x0107, TRY_ENTER, TryCatch #9 {IOException -> 0x0107, all -> 0x0104, blocks: (B:49:0x00f4, B:51:0x00fc, B:59:0x0114, B:66:0x0123, B:65:0x0120), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc A[Catch: all -> 0x0104, IOException -> 0x0107, TRY_LEAVE, TryCatch #9 {IOException -> 0x0107, all -> 0x0104, blocks: (B:49:0x00f4, B:51:0x00fc, B:59:0x0114, B:66:0x0123, B:65:0x0120), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0114 A[Catch: all -> 0x0104, IOException -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x0107, all -> 0x0104, blocks: (B:49:0x00f4, B:51:0x00fc, B:59:0x0114, B:66:0x0123, B:65:0x0120), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object b(OW ow, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C5879lq1 c5879lq1;
        C6147mq1 c6147mq1;
        C0516Ey1 c0516Ey1E;
        C0516Ey1 c0516Ey1C;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0555Fi0 interfaceC0555Fi0;
        AbstractC1362Nc0 abstractC1362Nc0;
        C6683oq1 c6683oq1;
        Throwable th;
        InterfaceC7607sI interfaceC7607sI;
        C0516Ey1 c0516Ey1;
        C6147mq1 c6147mq2;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof C5879lq1) {
            c5879lq1 = (C5879lq1) interfaceC4174fU;
            int i = c5879lq1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5879lq1.X = i - Integer.MIN_VALUE;
            } else {
                c5879lq1 = new C5879lq1(this, interfaceC4174fU);
            }
        } else {
            c5879lq1 = new C5879lq1(this, interfaceC4174fU);
        }
        Object obj = c5879lq1.V;
        XU xu = XU.O;
        ?? r2 = c5879lq1.X;
        try {
            try {
                try {
                    try {
                        if (r2 == 0) {
                            Gg3.i(obj);
                            if (!(!((AtomicBoolean) this.e.P).get())) {
                                throw new IllegalStateException("StorageConnection has already been disposed.".toString());
                            }
                            c0516Ey1C = this.b.c();
                            if (c0516Ey1C == null) {
                                throw new IllegalStateException("must have a parent path".toString());
                            }
                            AbstractC1362Nc0 abstractC1362Nc1 = this.a;
                            abstractC1362Nc1.getClass();
                            C8791wi c8791wi = new C8791wi();
                            for (C0516Ey1 c0516Ey1C2 = c0516Ey1C; c0516Ey1C2 != null && !abstractC1362Nc1.d(c0516Ey1C2); c0516Ey1C2 = c0516Ey1C2.c()) {
                                c8791wi.f(c0516Ey1C2);
                            }
                            Iterator<E> it = c8791wi.iterator();
                            while (it.hasNext()) {
                                abstractC1362Nc1.b((C0516Ey1) it.next());
                            }
                            c5879lq1.R = this;
                            c5879lq1.S = ow;
                            c5879lq1.T = c0516Ey1C;
                            C0772Hk1 c0772Hk1 = this.f;
                            c5879lq1.U = c0772Hk1;
                            c5879lq1.X = 1;
                            if (c0772Hk1.d(c5879lq1, null) == xu) {
                                return xu;
                            }
                            c6147mq1 = this;
                            interfaceC0555Fi0 = ow;
                            interfaceC0460Ek1 = c0772Hk1;
                        } else {
                            if (r2 != 1) {
                                if (r2 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC7607sI = (InterfaceC7607sI) c5879lq1.U;
                                C0516Ey1 c0516Ey2 = c5879lq1.T;
                                InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) c5879lq1.S;
                                C6147mq1 c6147mq3 = c5879lq1.R;
                                try {
                                    Gg3.i(obj);
                                    c6147mq2 = c6147mq3;
                                    c0516Ey1 = c0516Ey2;
                                    interfaceC0460Ek2 = interfaceC0460Ek3;
                                    try {
                                        interfaceC7607sI.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (c6147mq2.a.d(c0516Ey1)) {
                                        c6147mq2.a.a(c0516Ey1, c6147mq2.b);
                                    }
                                    ((C0772Hk1) interfaceC0460Ek2).f(null);
                                    return UG2.a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        interfaceC7607sI.close();
                                    } catch (Throwable th4) {
                                        AbstractC4887i73.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            InterfaceC0460Ek1 interfaceC0460Ek4 = (InterfaceC0460Ek1) c5879lq1.U;
                            c0516Ey1C = c5879lq1.T;
                            InterfaceC0555Fi0 interfaceC0555Fi1 = (InterfaceC0555Fi0) c5879lq1.S;
                            C6147mq1 c6147mq4 = c5879lq1.R;
                            Gg3.i(obj);
                            interfaceC0460Ek1 = interfaceC0460Ek4;
                            interfaceC0555Fi0 = interfaceC0555Fi1;
                            c6147mq1 = c6147mq4;
                        }
                        c5879lq1.R = c6147mq1;
                        c5879lq1.S = interfaceC0460Ek1;
                        c5879lq1.T = c0516Ey1E;
                        c5879lq1.U = c6683oq1;
                        c5879lq1.X = 2;
                        if (interfaceC0555Fi0.j(c6683oq1, c5879lq1) == xu) {
                            return xu;
                        }
                        c0516Ey1 = c0516Ey1E;
                        interfaceC7607sI = c6683oq1;
                        c6147mq2 = c6147mq1;
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        interfaceC7607sI.close();
                        th = null;
                        if (th == null) {
                            throw th;
                        }
                        if (c6147mq2.a.d(c0516Ey1)) {
                            c6147mq2.a.a(c0516Ey1, c6147mq2.b);
                        }
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return UG2.a;
                    } catch (Throwable th5) {
                        th = th5;
                        interfaceC7607sI = c6683oq1;
                        interfaceC7607sI.close();
                        throw th;
                    }
                    abstractC1362Nc0.c(c0516Ey1E);
                    c6683oq1 = new C6683oq1((QE0) abstractC1362Nc0, c0516Ey1E);
                } catch (IOException e) {
                    e = e;
                    if (c6147mq1.a.d(c0516Ey1E)) {
                        try {
                            c6147mq1.a.c(c0516Ey1E);
                        } catch (IOException unused) {
                        }
                    }
                    throw e;
                }
                StringBuilder sb = new StringBuilder();
                C0516Ey1 c0516Ey3 = c6147mq1.b;
                abstractC1362Nc0 = c6147mq1.a;
                sb.append(c0516Ey3.b());
                sb.append(".tmp");
                c0516Ey1E = c0516Ey1C.e(sb.toString());
            } catch (IOException e2) {
                e = e2;
                c6147mq1 = c5879lq1;
                c0516Ey1E = xu;
            } catch (Throwable th6) {
                th = th6;
                obj = r2;
                ((C0772Hk1) obj).f(null);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            ((C0772Hk1) obj).f(null);
            throw th;
        }
    }

    @Override // defpackage.InterfaceC7607sI
    public final void close() {
        ((AtomicBoolean) this.e.P).set(true);
        this.d.a();
    }
}

package defpackage;

/* JADX INFO: renamed from: vm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8541vm0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public AO1 S;
    public C1533Ot T;
    public int U;
    public final /* synthetic */ InterfaceC8659wD V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8541vm0(C2053Tt c2053Tt, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c2053Tt;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8541vm0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8541vm0((C2053Tt) this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003b A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0033, B:19:0x003b, B:20:0x0049, B:28:0x0060, B:14:0x0026, B:30:0x0063, B:31:0x0067, B:32:0x0068, B:13:0x0021, B:21:0x004a, B:23:0x0056), top: B:46:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0056 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #2 {, blocks: (B:21:0x004a, B:23:0x0056), top: B:48:0x004a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0033, B:19:0x003b, B:20:0x0049, B:28:0x0060, B:14:0x0026, B:30:0x0063, B:31:0x0067, B:32:0x0068, B:13:0x0021, B:21:0x004a, B:23:0x0056), top: B:46:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0030 -> B:17:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            XU r0 = defpackage.XU.O
            int r1 = r7.U
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            Ot r1 = r7.T
            AO1 r4 = r7.S
            defpackage.Gg3.i(r8)     // Catch: java.lang.Throwable -> L12
            goto L33
        L12:
            r8 = move-exception
            goto L6f
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            defpackage.Gg3.i(r8)
            wD r4 = r7.V
            Ot r8 = r4.iterator()     // Catch: java.lang.Throwable -> L12
            r1 = r8
        L26:
            r7.S = r4     // Catch: java.lang.Throwable -> L12
            r7.T = r1     // Catch: java.lang.Throwable -> L12
            r7.U = r3     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = r1.b(r7)     // Catch: java.lang.Throwable -> L12
            if (r8 != r0) goto L33
            return r0
        L33:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L12
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L12
            if (r8 == 0) goto L69
            java.lang.Object r8 = r1.c()     // Catch: java.lang.Throwable -> L12
            UG2 r8 = (defpackage.UG2) r8     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicBoolean r8 = defpackage.AbstractC8809wm0.b     // Catch: java.lang.Throwable -> L12
            r5 = 0
            r8.set(r5)     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = defpackage.AbstractC0757Hg2.b     // Catch: java.lang.Throwable -> L12
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicReference r6 = defpackage.AbstractC0757Hg2.i     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L5e
            um0 r6 = (defpackage.C8273um0) r6     // Catch: java.lang.Throwable -> L5e
            jk1 r6 = r6.h     // Catch: java.lang.Throwable -> L5e
            if (r6 == 0) goto L60
            boolean r6 = r6.h()     // Catch: java.lang.Throwable -> L5e
            if (r6 != r3) goto L60
            r5 = r3
            goto L60
        L5e:
            r0 = move-exception
            goto L67
        L60:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            if (r5 == 0) goto L26
            defpackage.AbstractC0757Hg2.a()     // Catch: java.lang.Throwable -> L12
            goto L26
        L67:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            throw r0     // Catch: java.lang.Throwable -> L12
        L69:
            r4.g(r2)
            UG2 r8 = defpackage.UG2.a
            return r8
        L6f:
            throw r8     // Catch: java.lang.Throwable -> L70
        L70:
            r0 = move-exception
            boolean r1 = r8 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L78
            r2 = r8
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L78:
            if (r2 != 0) goto L84
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Channel was consumed, consumer had failed"
            r2.<init>(r1)
            r2.initCause(r8)
        L84:
            r4.g(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8541vm0.u(java.lang.Object):java.lang.Object");
    }
}

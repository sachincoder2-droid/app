package defpackage;

/* JADX INFO: renamed from: vv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8577vv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C1533Ot S;
    public int T;
    public final /* synthetic */ C1750Qv0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8577vv0(C1750Qv0 c1750Qv0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c1750Qv0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8577vv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8577vv0(this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0051 -> B:17:0x0033). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0054 -> B:17:0x0033). Please report as a decompilation issue!!! */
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
            int r1 = r7.T
            r2 = 2
            r3 = 1
            Qv0 r4 = r7.U
            if (r1 == 0) goto L26
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            Ot r1 = r7.S
            defpackage.Gg3.i(r8)     // Catch: java.lang.Throwable -> L14 java.util.concurrent.CancellationException -> L16
            goto L33
        L14:
            r8 = move-exception
            goto L54
        L16:
            r8 = move-exception
            goto L68
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L20:
            Ot r1 = r7.S
            defpackage.Gg3.i(r8)
            goto L3e
        L26:
            defpackage.Gg3.i(r8)
            Tt r8 = r4.B
            r8.getClass()
            Ot r1 = new Ot
            r1.<init>(r8)
        L33:
            r7.S = r1
            r7.T = r3
            java.lang.Object r8 = r1.b(r7)
            if (r8 != r0) goto L3e
            return r0
        L3e:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L69
            r1.c()
            r7.S = r1     // Catch: java.lang.Throwable -> L14 java.util.concurrent.CancellationException -> L16
            r7.T = r2     // Catch: java.lang.Throwable -> L14 java.util.concurrent.CancellationException -> L16
            java.lang.Object r8 = defpackage.C1750Qv0.a(r4, r7)     // Catch: java.lang.Throwable -> L14 java.util.concurrent.CancellationException -> L16
            if (r8 != r0) goto L33
            return r0
        L54:
            Bi0 r5 = r4.d
            java.lang.Class r8 = r8.getClass()
            java.lang.String r8 = r8.getSimpleName()
            java.lang.String r6 = "MEMSEARCH index error "
            java.lang.String r8 = r6.concat(r8)
            r5.k(r8)
            goto L33
        L68:
            throw r8
        L69:
            UG2 r8 = defpackage.UG2.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8577vv0.u(java.lang.Object):java.lang.Object");
    }
}

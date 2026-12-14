package defpackage;

/* JADX INFO: renamed from: ta0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7948ta0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ VQ0 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7948ta0(VQ0 vq0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = vq0;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7948ta0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7948ta0(this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0031 -> B:15:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r7) {
        /*
            r6 = this;
            XU r0 = defpackage.XU.O
            int r1 = r6.S
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            defpackage.Gg3.i(r7)
            goto L34
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L15:
            defpackage.Gg3.i(r7)
            mk1 r7 = r6.U
            int r1 = defpackage.AbstractC0419Ea0.b
            java.lang.Object r7 = r7.getValue()
            vK1 r7 = (defpackage.EnumC8421vK1) r7
            vK1 r1 = defpackage.EnumC8421vK1.P
            if (r7 == r1) goto L29
            UG2 r7 = defpackage.UG2.a
            return r7
        L29:
            r6.S = r2
            r3 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r7 = defpackage.R03.b(r3, r6)
            if (r7 != r0) goto L34
            return r0
        L34:
            VQ0 r7 = r6.T
            java.lang.Object r1 = r7.a
            monitor-enter(r1)
            Qw1 r3 = r7.b     // Catch: java.lang.Throwable -> L47
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L47
            r3.b(r4)     // Catch: java.lang.Throwable -> L47
            r7.a()     // Catch: java.lang.Throwable -> L47
            monitor-exit(r1)
            goto L29
        L47:
            r7 = move-exception
            monitor-exit(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7948ta0.u(java.lang.Object):java.lang.Object");
    }
}

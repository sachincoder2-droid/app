package defpackage;

/* JADX INFO: renamed from: Nr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1422Nr0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1526Or0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1422Nr0(C1526Or0 c1526Or0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1526Or0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1422Nr0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1422Nr0(this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:12:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            XU r0 = defpackage.XU.O
            int r1 = r7.S
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            defpackage.Gg3.i(r8)
            goto L24
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            defpackage.Gg3.i(r8)
        L18:
            r7.S = r2
            r3 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r8 = defpackage.R03.b(r3, r7)
            if (r8 != r0) goto L24
            return r0
        L24:
            long r3 = android.os.SystemClock.elapsedRealtime()
            Or0 r8 = r7.T
            long r5 = r8.k
            long r3 = r3 - r5
            r5 = 300000(0x493e0, double:1.482197E-318)
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 <= 0) goto L18
            Or0 r8 = r7.T
            java.util.concurrent.ConcurrentHashMap r8 = r8.n
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L18
            Or0 r8 = r7.T
            dU r0 = r8.b
            Mr0 r1 = new Mr0
            r2 = 0
            r1.<init>(r8, r2)
            r8 = 3
            r3 = 0
            defpackage.AbstractC5030if3.f(r0, r2, r3, r1, r8)
            UG2 r8 = defpackage.UG2.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1422Nr0.u(java.lang.Object):java.lang.Object");
    }
}

package defpackage;

/* JADX INFO: renamed from: tq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8020tq extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C8824wq U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8020tq(C8824wq c8824wq, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c8824wq;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8020tq) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8020tq c8020tq = new C8020tq(this.U, interfaceC4174fU);
        c8020tq.T = obj;
        return c8020tq;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x0039 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0021 A[PHI: r1
  0x0021: PHI (r1v2 WU) = (r1v1 WU), (r1v3 WU) binds: [B:8:0x0019, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0037 -> B:16:0x003a). Please report as a decompilation issue!!! */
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
            int r1 = r7.S
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r7.T
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r8)
            goto L3a
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L19:
            defpackage.Gg3.i(r8)
            java.lang.Object r8 = r7.T
            WU r8 = (defpackage.WU) r8
            r1 = r8
        L21:
            boolean r8 = defpackage.AbstractC8746wY2.j(r1)
            if (r8 == 0) goto L4f
            wq r8 = r7.U
            boolean r8 = r8.f
            if (r8 != 0) goto L4f
            r7.T = r1
            r7.S = r2
            r3 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r8 = defpackage.R03.b(r3, r7)
            if (r8 != r0) goto L3a
            return r0
        L3a:
            long r3 = android.os.SystemClock.elapsedRealtime()
            wq r8 = r7.U
            long r5 = r8.g
            long r3 = r3 - r5
            r5 = 60000(0xea60, double:2.9644E-319)
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 <= 0) goto L21
            wq r8 = r7.U
            r8.c()
        L4f:
            UG2 r8 = defpackage.UG2.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8020tq.u(java.lang.Object):java.lang.Object");
    }
}

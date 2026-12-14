package defpackage;

/* JADX INFO: renamed from: sx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7783sx2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7783sx2(boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = z;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7783sx2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7783sx2(this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:15:0x0032 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0046 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0047 -> B:20:0x0048). Please report as a decompilation issue!!! */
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
            r2 = 0
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r4) goto L13
            mk1 r1 = r7.S
            defpackage.Gg3.i(r8)
            goto L48
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            defpackage.Gg3.i(r8)
            goto L33
        L1f:
            defpackage.Gg3.i(r8)
        L22:
            boolean r8 = r7.U
            if (r8 == 0) goto L50
            r7.S = r2
            r7.T = r3
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = defpackage.R03.b(r5, r7)
            if (r8 != r0) goto L33
            return r0
        L33:
            AX r8 = defpackage.AbstractC5651l00.a
            rx2 r1 = new rx2
            r1.<init>(r4, r2)
            mk1 r5 = r7.V
            r7.S = r5
            r7.T = r4
            java.lang.Object r8 = defpackage.AbstractC5030if3.h(r8, r1, r7)
            if (r8 != r0) goto L47
            return r0
        L47:
            r1 = r5
        L48:
            ly1 r8 = (defpackage.C5911ly1) r8
            mw2 r5 = defpackage.AbstractC8051tx2.a
            r1.setValue(r8)
            goto L22
        L50:
            UG2 r8 = defpackage.UG2.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7783sx2.u(java.lang.Object):java.lang.Object");
    }
}

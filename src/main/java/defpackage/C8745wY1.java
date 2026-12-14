package defpackage;

/* JADX INFO: renamed from: wY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8745wY1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8745wY1(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8745wY1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8745wY1(this.T, (InterfaceC6123mk1) this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0036 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0034 -> B:14:0x0037). Please report as a decompilation issue!!! */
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
            mk1 r2 = r6.T
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            defpackage.Gg3.i(r7)
            goto L37
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            defpackage.Gg3.i(r7)
            r7 = 0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r2.setValue(r7)
        L22:
            Vl2 r7 = r6.U
            mk1 r7 = (defpackage.InterfaceC6123mk1) r7
            boolean r7 = defpackage.AbstractC5307jh3.m(r7)
            if (r7 == 0) goto L4a
            r6.S = r3
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = defpackage.R03.b(r4, r6)
            if (r7 != r0) goto L37
            return r0
        L37:
            java.lang.Object r7 = r2.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            int r7 = r7 + r3
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r2.setValue(r7)
            goto L22
        L4a:
            UG2 r7 = defpackage.UG2.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8745wY1.u(java.lang.Object):java.lang.Object");
    }
}

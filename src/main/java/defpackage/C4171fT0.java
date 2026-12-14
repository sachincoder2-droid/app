package defpackage;

/* JADX INFO: renamed from: fT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4171fT0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C4171fT0) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4171fT0 c4171fT0 = new C4171fT0(2, interfaceC4174fU);
        c4171fT0.T = obj;
        return c4171fT0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r6) {
        /*
            r5 = this;
            XU r0 = defpackage.XU.O
            int r1 = r5.S
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r5.T
            yL1 r1 = (defpackage.C9229yL1) r1
            defpackage.Gg3.i(r6)
            goto L2e
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            defpackage.Gg3.i(r6)
            java.lang.Object r6 = r5.T
            yL1 r6 = (defpackage.C9229yL1) r6
            r1 = r6
        L21:
            r5.T = r1
            r5.S = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = defpackage.R03.b(r3, r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r3)
            r1.setValue(r6)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4171fT0.u(java.lang.Object):java.lang.Object");
    }
}

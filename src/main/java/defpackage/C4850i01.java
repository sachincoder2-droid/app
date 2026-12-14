package defpackage;

/* JADX INFO: renamed from: i01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4850i01 extends MU1 implements InterfaceC0555Fi0 {
    public int Q;
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C4850i01) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4850i01 c4850i01 = new C4850i01(interfaceC4174fU);
        c4850i01.R = obj;
        return c4850i01;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x003c A[LOOP:0: B:13:0x0036->B:15:0x003c, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r5) {
        /*
            r4 = this;
            XU r0 = defpackage.XU.O
            int r1 = r4.Q
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.R
            bq2 r1 = (defpackage.C3204bq2) r1
            defpackage.Gg3.i(r5)
            goto L2e
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L19:
            defpackage.Gg3.i(r5)
            java.lang.Object r5 = r4.R
            bq2 r5 = (defpackage.C3204bq2) r5
            r1 = r5
        L21:
            tJ1 r5 = defpackage.EnumC7881tJ1.O
            r4.R = r1
            r4.Q = r2
            java.lang.Object r5 = r1.b(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            sJ1 r5 = (defpackage.C7613sJ1) r5
            java.util.List r5 = r5.a
            java.util.Iterator r5 = r5.iterator()
        L36:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L21
            java.lang.Object r3 = r5.next()
            zJ1 r3 = (defpackage.C9489zJ1) r3
            r3.a()
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4850i01.u(java.lang.Object):java.lang.Object");
    }
}

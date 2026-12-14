package defpackage;

/* JADX INFO: renamed from: s01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7527s01 extends MU1 implements InterfaceC0555Fi0 {
    public int Q;
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C7527s01) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7527s01 c7527s01 = new C7527s01(interfaceC4174fU);
        c7527s01.R = obj;
        return c7527s01;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0048
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r6) {
        /*
            r5 = this;
            XU r0 = defpackage.XU.O
            int r1 = r5.Q
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r5.R
            bq2 r1 = (defpackage.C3204bq2) r1
            defpackage.Gg3.i(r6)
            goto L2e
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            defpackage.Gg3.i(r6)
            java.lang.Object r6 = r5.R
            bq2 r6 = (defpackage.C3204bq2) r6
            r1 = r6
        L21:
            tJ1 r6 = defpackage.EnumC7881tJ1.P
            r5.R = r1
            r5.Q = r2
            java.lang.Object r6 = r1.b(r6, r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            sJ1 r6 = (defpackage.C7613sJ1) r6
            java.util.List r6 = r6.a
            java.util.Iterator r6 = r6.iterator()
        L36:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L21
            java.lang.Object r3 = r6.next()
            zJ1 r3 = (defpackage.C9489zJ1) r3
            boolean r4 = r3.b()
            if (r4 != 0) goto L36
            r3.a()
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7527s01.u(java.lang.Object):java.lang.Object");
    }
}

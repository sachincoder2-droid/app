package defpackage;

/* JADX INFO: renamed from: cA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3293cA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5434kA1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3293cA1(C5434kA1 c5434kA1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5434kA1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C3293cA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3293cA1(this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064 A[LOOP:1: B:23:0x005e->B:25:0x0064, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0037 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:12:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x003d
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
            kA1 r8 = r7.T
            Yl2 r1 = r8.i
            java.lang.Object r1 = r1.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
        L37:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r1.next()
            r5 = r4
            KA1 r5 = (defpackage.KA1) r5
            int r5 = r5.h
            r6 = 6
            if (r5 != r6) goto L37
            r3.add(r4)
            goto L37
        L4d:
            boolean r1 = r3.isEmpty()
            r1 = r1 ^ r2
            if (r1 == 0) goto L18
            boolean r1 = r8.j()
            if (r1 != 0) goto L18
            java.util.Iterator r1 = r3.iterator()
        L5e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L18
            java.lang.Object r3 = r1.next()
            KA1 r3 = (defpackage.KA1) r3
            java.lang.String r3 = r3.a
            r8.s(r3)
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3293cA1.u(java.lang.Object):java.lang.Object");
    }
}

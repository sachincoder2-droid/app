package defpackage;

/* JADX INFO: renamed from: p91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6769p91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C0853Ie2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6769p91(C0853Ie2 c0853Ie2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C6769p91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6769p91 c6769p91 = new C6769p91(this.U, interfaceC4174fU);
        c6769p91.T = obj;
        return c6769p91;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #0 {all -> 0x0049, blocks: (B:14:0x002e, B:17:0x0044, B:10:0x0020), top: B:24:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0053 -> B:13:0x002c). Please report as a decompilation issue!!! */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r7.T
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r8)
            goto L2c
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            java.lang.Object r1 = r7.T
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r8)     // Catch: java.lang.Throwable -> L49
            goto L49
        L24:
            defpackage.Gg3.i(r8)
            java.lang.Object r8 = r7.T
            WU r8 = (defpackage.WU) r8
            r1 = r8
        L2c:
            Ie2 r8 = r7.U
            r7.T = r1     // Catch: java.lang.Throwable -> L49
            r7.S = r3     // Catch: java.lang.Throwable -> L49
            r8.getClass()     // Catch: java.lang.Throwable -> L49
            uX r4 = defpackage.AbstractC5651l00.b     // Catch: java.lang.Throwable -> L49
            re2 r5 = new re2     // Catch: java.lang.Throwable -> L49
            r6 = 0
            r5.<init>(r8, r6)     // Catch: java.lang.Throwable -> L49
            java.lang.Object r8 = defpackage.AbstractC5030if3.h(r4, r5, r7)     // Catch: java.lang.Throwable -> L49
            if (r8 != r0) goto L44
            goto L46
        L44:
            UG2 r8 = defpackage.UG2.a     // Catch: java.lang.Throwable -> L49
        L46:
            if (r8 != r0) goto L49
            return r0
        L49:
            r7.T = r1
            r7.S = r2
            r4 = 20000(0x4e20, double:9.8813E-320)
            java.lang.Object r8 = defpackage.R03.b(r4, r7)
            if (r8 != r0) goto L2c
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6769p91.u(java.lang.Object):java.lang.Object");
    }
}

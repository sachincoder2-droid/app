package defpackage;

/* JADX INFO: renamed from: Ea2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0421Ea2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0555Fi0 S;
    public int T;
    public final /* synthetic */ C6956pr2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0421Ea2(C6956pr2 c6956pr2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c6956pr2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0421Ea2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0421Ea2(this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0059 -> B:18:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r7) {
        /*
            r6 = this;
            XU r0 = defpackage.XU.O
            int r1 = r6.T
            r2 = 2
            r3 = 1
            pr2 r4 = r6.U
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            defpackage.Gg3.i(r7)
            goto L5c
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            Fi0 r1 = r6.S
            defpackage.Gg3.i(r7)
            goto L50
        L20:
            defpackage.Gg3.i(r7)
            java.lang.Object r7 = r4.S
            LS1 r7 = (defpackage.LS1) r7
            java.lang.Object r7 = r7.O
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.get()
            if (r7 <= 0) goto L6d
        L31:
            java.lang.Object r7 = r4.P
            WU r7 = (defpackage.WU) r7
            PU r7 = r7.i()
            defpackage.AbstractC7981tg3.g(r7)
            java.lang.Object r7 = r4.Q
            r1 = r7
            Fi0 r1 = (defpackage.InterfaceC0555Fi0) r1
            r6.S = r1
            r6.T = r3
            java.lang.Object r7 = r4.R
            Tt r7 = (defpackage.C2053Tt) r7
            java.lang.Object r7 = r7.n(r6)
            if (r7 != r0) goto L50
            return r0
        L50:
            r5 = 0
            r6.S = r5
            r6.T = r2
            java.lang.Object r7 = r1.j(r7, r6)
            if (r7 != r0) goto L5c
            return r0
        L5c:
            java.lang.Object r7 = r4.S
            LS1 r7 = (defpackage.LS1) r7
            java.lang.Object r7 = r7.O
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.decrementAndGet()
            if (r7 != 0) goto L31
            UG2 r7 = defpackage.UG2.a
            return r7
        L6d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0421Ea2.u(java.lang.Object):java.lang.Object");
    }
}

package defpackage;

/* JADX INFO: renamed from: Is2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0909Is2 extends MU1 implements InterfaceC0555Fi0 {
    public long Q;
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C9489zJ1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0909Is2(C9489zJ1 c9489zJ1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = c9489zJ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0909Is2) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0909Is2 c0909Is2 = new C0909Is2(this.T, interfaceC4174fU);
        c0909Is2.S = obj;
        return c0909Is2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0049 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003e -> B:12:0x0041). Please report as a decompilation issue!!! */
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
            int r1 = r7.R
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.Q
            java.lang.Object r1 = r7.S
            bq2 r1 = (defpackage.C3204bq2) r1
            defpackage.Gg3.i(r8)
            goto L41
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            defpackage.Gg3.i(r8)
            java.lang.Object r8 = r7.S
            bq2 r8 = (defpackage.C3204bq2) r8
            zJ1 r1 = r7.T
            long r3 = r1.b
            JL2 r1 = r8.g()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L32:
            r7.S = r1
            r7.Q = r3
            r7.R = r2
            r8 = 0
            r5 = 3
            java.lang.Object r8 = defpackage.AbstractC4286ft2.c(r1, r8, r7, r5)
            if (r8 != r0) goto L41
            return r0
        L41:
            zJ1 r8 = (defpackage.C9489zJ1) r8
            long r5 = r8.b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L32
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0909Is2.u(java.lang.Object):java.lang.Object");
    }
}

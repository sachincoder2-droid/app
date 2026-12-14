package defpackage;

/* JADX INFO: renamed from: jU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5245jU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5513kU0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5245jU0(C5513kU0 c5513kU0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5513kU0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C5245jU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5245jU0(this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:15:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0030 -> B:11:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003a -> B:21:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0032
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
            r2 = 2
            r3 = 1
            kU0 r4 = r5.T
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            defpackage.Gg3.i(r6)
            goto L3d
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            defpackage.Gg3.i(r6)
            goto L2e
        L1e:
            defpackage.Gg3.i(r6)
        L21:
            Tt r6 = r4.s0
            if (r6 == 0) goto L2e
            r5.S = r3
            java.lang.Object r6 = r6.n(r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            eF1 r6 = r4.n0
            if (r6 == 0) goto L21
            dU0 r6 = defpackage.C3640dU0.R
            r5.S = r2
            java.lang.Object r6 = defpackage.X53.f(r6, r5)
            if (r6 != r0) goto L3d
            return r0
        L3d:
            eF1 r6 = r4.n0
            if (r6 == 0) goto L21
            gF1 r6 = (defpackage.C4384gF1) r6
            r6.d()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5245jU0.u(java.lang.Object):java.lang.Object");
    }
}

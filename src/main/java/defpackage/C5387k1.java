package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5387k1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ C8322uy1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5387k1(Context context, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
        this.V = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C5387k1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5387k1(this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:12:0x0023). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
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
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            defpackage.Gg3.i(r6)
            goto L23
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            defpackage.Gg3.i(r6)
        L18:
            r5.S = r2
            r3 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r6 = defpackage.R03.b(r3, r5)
            if (r6 != r0) goto L23
            return r0
        L23:
            e r6 = defpackage.C3775e.a
            android.content.Context r6 = r5.T
            p r6 = defpackage.C3775e.l(r6)
            mk1 r1 = r5.U
            java.lang.Object r1 = r1.getValue()
            p r1 = (defpackage.EnumC6721p) r1
            if (r6 == r1) goto L18
            uy1 r6 = r5.V
            defpackage.AbstractC6494o8.o(r2, r6)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5387k1.u(java.lang.Object):java.lang.Object");
    }
}

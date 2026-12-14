package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Ng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1377Ng extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C8590vy1 S;
    public int T;
    public final /* synthetic */ C8590vy1 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1377Ng(C8590vy1 c8590vy1, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c8590vy1;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1377Ng) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1377Ng(this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004f -> B:20:0x0050). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r11) {
        /*
            r10 = this;
            XU r0 = defpackage.XU.O
            int r1 = r10.T
            r2 = 0
            vy1 r3 = r10.U
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L21
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L15
            vy1 r1 = r10.S
            defpackage.Gg3.i(r11)
            goto L50
        L15:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1d:
            defpackage.Gg3.i(r11)
            goto L3b
        L21:
            defpackage.Gg3.i(r11)
        L24:
            long r6 = r3.h()
            r8 = 0
            int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r11 <= 0) goto L5a
            r10.S = r2
            r10.T = r5
            r6 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r11 = defpackage.R03.b(r6, r10)
            if (r11 != r0) goto L3b
            return r0
        L3b:
            uX r11 = defpackage.AbstractC5651l00.b
            Mg r1 = new Mg
            android.content.Context r6 = r10.V
            r1.<init>(r6, r2)
            r10.S = r3
            r10.T = r4
            java.lang.Object r11 = defpackage.AbstractC5030if3.h(r11, r1, r10)
            if (r11 != r0) goto L4f
            return r0
        L4f:
            r1 = r3
        L50:
            java.lang.Number r11 = (java.lang.Number) r11
            long r6 = r11.longValue()
            r1.i(r6)
            goto L24
        L5a:
            UG2 r11 = defpackage.UG2.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1377Ng.u(java.lang.Object):java.lang.Object");
    }
}

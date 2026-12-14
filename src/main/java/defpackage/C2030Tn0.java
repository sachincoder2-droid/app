package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Tn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2030Tn0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public long[] T;
    public int U;
    public int V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ Context Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2030Tn0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2030Tn0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2030Tn0 c2030Tn0 = new C2030Tn0(this.Y, interfaceC4174fU);
        c2030Tn0.X = obj;
        return c2030Tn0;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0161  */
    /* JADX WARN: Code duplicated, block: B:80:0x0167  */
    /* JADX WARN: Code duplicated, block: B:82:0x0179 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0194 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x01a7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0192 -> B:86:0x0195). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2030Tn0.u(java.lang.Object):java.lang.Object");
    }
}

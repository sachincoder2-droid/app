package defpackage;

/* JADX INFO: renamed from: wO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8706wO2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long[] S;
    public int T;
    public int U;
    public int V;
    public long W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ AO2 Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ SD0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8706wO2(AO2 ao2, int i, C2020Tk2 c2020Tk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Z = ao2;
        this.a0 = i;
        this.b0 = c2020Tk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8706wO2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8706wO2 c8706wO2 = new C8706wO2(this.Z, this.a0, (C2020Tk2) this.b0, interfaceC4174fU);
        c8706wO2.Y = obj;
        return c8706wO2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0060  */
    /* JADX WARN: Code duplicated, block: B:16:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    /* JADX WARN: Code duplicated, block: B:20:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0077 -> B:18:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8706wO2.u(java.lang.Object):java.lang.Object");
    }
}

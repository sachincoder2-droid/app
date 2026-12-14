package defpackage;

/* JADX INFO: renamed from: Ze2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2620Ze2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public PN1 S;
    public long T;
    public int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Integer W;
    public final /* synthetic */ C8590vy1 X;
    public final /* synthetic */ C8322uy1 Y;
    public final /* synthetic */ C8054ty1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2620Ze2(long j, Integer num, C8590vy1 c8590vy1, C8322uy1 c8322uy1, C8054ty1 c8054ty1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = j;
        this.W = num;
        this.X = c8590vy1;
        this.Y = c8322uy1;
        this.Z = c8054ty1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2620Ze2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2620Ze2(this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:19:0x008c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x008a -> B:20:0x008d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2620Ze2.u(java.lang.Object):java.lang.Object");
    }
}

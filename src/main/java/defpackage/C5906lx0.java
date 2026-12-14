package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: lx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5906lx0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public List S;
    public Iterator T;
    public C0615Fx0 U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ String X;
    public final /* synthetic */ C6174mx0 Y;
    public final /* synthetic */ C2296Wb2 Z;
    public final /* synthetic */ int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5906lx0(String str, C6174mx0 c6174mx0, C2296Wb2 c2296Wb2, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = str;
        this.Y = c6174mx0;
        this.Z = c2296Wb2;
        this.a0 = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5906lx0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5906lx0 c5906lx0 = new C5906lx0(this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
        c5906lx0.W = obj;
        return c5906lx0;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e A[LOOP:0: B:17:0x0052->B:21:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a1 -> B:26:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5906lx0.u(java.lang.Object):java.lang.Object");
    }
}

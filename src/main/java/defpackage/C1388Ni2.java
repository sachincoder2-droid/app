package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Ni2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1388Ni2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public Iterator T;
    public int U;
    public int V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C1908Si2 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ List b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1388Ni2(InterfaceC4174fU interfaceC4174fU, C1908Si2 c1908Si2, String str, List list, boolean z) {
        super(2, interfaceC4174fU);
        this.Y = c1908Si2;
        this.Z = str;
        this.a0 = z;
        this.b0 = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1388Ni2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        boolean z = this.a0;
        C1388Ni2 c1388Ni2 = new C1388Ni2(interfaceC4174fU, this.Y, this.Z, this.b0, z);
        c1388Ni2.X = obj;
        return c1388Ni2;
    }

    /* JADX WARN: Code duplicated, block: B:191:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9 A[Catch: Exception -> 0x0109, TryCatch #6 {Exception -> 0x0109, blocks: (B:34:0x00e3, B:36:0x00e9, B:38:0x00f6, B:37:0x00f2), top: B:191:0x00e3 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2 A[Catch: Exception -> 0x0109, TryCatch #6 {Exception -> 0x0109, blocks: (B:34:0x00e3, B:36:0x00e9, B:38:0x00f6, B:37:0x00f2), top: B:191:0x00e3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x010e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ab  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x034c -> B:90:0x01e6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x019d -> B:80:0x01a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1388Ni2.u(java.lang.Object):java.lang.Object");
    }
}

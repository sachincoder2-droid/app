package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Ur1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2151Ur1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C2147Uq1 S;
    public List T;
    public C2563Yq1 U;
    public String V;
    public Iterator W;
    public int X;
    public int Y;
    public int Z;
    public final /* synthetic */ C3211bs1 a0;
    public final /* synthetic */ List b0;
    public final /* synthetic */ int c0 = 20;
    public final /* synthetic */ InterfaceC0035Ai0 d0;
    public final /* synthetic */ long e0;
    public final /* synthetic */ InterfaceC0035Ai0 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2151Ur1(C3211bs1 c3211bs1, ArrayList arrayList, C3557d92 c3557d92, long j, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.a0 = c3211bs1;
        this.b0 = arrayList;
        this.d0 = c3557d92;
        this.e0 = j;
        this.f0 = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2151Ur1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2151Ur1(this.a0, (ArrayList) this.b0, (C3557d92) this.d0, this.e0, this.f0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01be  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0204  */
    /* JADX WARN: Code duplicated, block: B:89:0x0207  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01ea -> B:77:0x01ed). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2151Ur1.u(java.lang.Object):java.lang.Object");
    }
}
